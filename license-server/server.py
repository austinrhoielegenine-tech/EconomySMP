#!/usr/bin/env python3
import os, json, secrets, string, base64, hmac, ipaddress
from http.server import BaseHTTPRequestHandler, HTTPServer
from socketserver import ThreadingMixIn

DATA_DIR = os.environ.get("DATA_DIR", ".")
DATA_FILE = os.path.join(DATA_DIR, "licenses.json")
ADMIN_USER = os.environ.get("ADMIN_USER", "admin")
ADMIN_PASSWORD = os.environ.get("ADMIN_PASSWORD", "")
PORT = int(os.environ.get("SERVER_PORT", os.environ.get("PORT", "3000")))
if len(ADMIN_PASSWORD) < 16:
    raise SystemExit("ADMIN_PASSWORD must be set to at least 16 characters")

def load_data():
    try:
        with open(DATA_FILE, "r", encoding="utf-8") as f: return json.load(f)
    except (OSError, json.JSONDecodeError): return {}

def save_data(data):
    os.makedirs(DATA_DIR, exist_ok=True)
    tmp = DATA_FILE + ".tmp"
    with open(tmp, "w", encoding="utf-8") as f: json.dump(data, f, indent=2)
    os.replace(tmp, DATA_FILE)

def request_ip(handler):
    if os.environ.get("TRUST_PROXY") == "1":
        forwarded = handler.headers.get("X-Forwarded-For", "").split(",")[0].strip()
        if forwarded: return forwarded
    return handler.client_address[0]

def auth(handler):
    header = handler.headers.get("Authorization", "")
    if not header.startswith("Basic "): return False
    try:
        user, pw = base64.b64decode(header[6:]).decode().split(":", 1)
        return hmac.compare_digest(user, ADMIN_USER) and hmac.compare_digest(pw, ADMIN_PASSWORD)
    except Exception: return False

class Handler(BaseHTTPRequestHandler):
    def send_json(self, status, obj):
        body = json.dumps(obj).encode()
        self.send_response(status); self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(body))); self.end_headers(); self.wfile.write(body)
    def read_json(self):
        try: return json.loads(self.rfile.read(int(self.headers.get("Content-Length", "0"))))
        except Exception: return {}
    def admin_required(self):
        if not auth(self):
            self.send_response(401); self.send_header("WWW-Authenticate", 'Basic realm="License Admin"')
            self.end_headers(); return False
        return True
    def do_GET(self):
        if self.path == "/health": return self.send_json(200, {"ok": True})
        if self.path != "/" : return self.send_json(404, {"error":"not found"})
        if not self.admin_required(): return
        data = load_data()
        rows = "".join('<tr><td>'+k+'</td><td>'+str(v.get("label",""))+'</td><td>'+str(v.get("ip",""))+'</td><td>'+("Active" if v.get("active",True) else "Revoked")+'</td><td><form method="post" action="/toggle"><input type="hidden" name="key" value="'+k+'"><button>Toggle</button></form><form method="post" action="/delete"><input type="hidden" name="key" value="'+k+'"><button>Delete</button></form></td></tr>' for k,v in data.items())
        html = """<!doctype html><meta name="viewport" content="width=device-width"><title>EconomySMPCore Licenses</title><h1>EconomySMPCore License Admin</h1><form method="post" action="/create"><input name="label" placeholder="License label"><input name="ip" placeholder="Allowed server IP"><button>Create license</button></form><table border="1" cellpadding="8"><tr><th>Key</th><th>Label</th><th>IP</th><th>Status</th><th>Actions</th></tr>"""+rows+"""</table>"""
        body=html.encode(); self.send_response(200); self.send_header("Content-Type","text/html; charset=utf-8"); self.send_header("Content-Length",str(len(body))); self.end_headers(); self.wfile.write(body)
    def do_POST(self):
        if self.path == "/api/license/validate":
            obj=self.read_json(); key=str(obj.get("license_key","")).upper()
            if obj.get("product") != "EconomySMPCore" or len(key)!=12:
                return self.send_json(200,{"valid":False})
            data=load_data(); lic=data.get(key)
            valid=bool(lic and lic.get("active",True) and lic.get("ip")==request_ip(self))
            return self.send_json(200,{"valid":valid})
        if not self.admin_required(): return
        length=int(self.headers.get("Content-Length","0"))
        raw=self.rfile.read(length).decode("utf-8","replace")
        from urllib.parse import parse_qs
        form=parse_qs(raw); key=form.get("key",[""])[0]
        data=load_data()
        if self.path == "/create":
            alphabet=string.ascii_uppercase+string.digits
            key="".join(secrets.choice(alphabet) for _ in range(12))
            data[key]={"label":form.get("label",[""])[0][:100],"ip":form.get("ip",[""])[0].strip(),"active":True}
        elif self.path == "/toggle" and key in data:
            data[key]["active"]=not data[key].get("active",True)
        elif self.path == "/delete" and key in data: del data[key]
        else: return self.send_json(400,{"error":"invalid action"})
        save_data(data); self.send_response(303); self.send_header("Location","/"); self.end_headers()
    def log_message(self, fmt, *args): print(fmt % args)

class Threaded(ThreadingMixIn, HTTPServer): daemon_threads=True
if __name__ == "__main__":
    Threaded(("0.0.0.0", PORT), Handler).serve_forever()
