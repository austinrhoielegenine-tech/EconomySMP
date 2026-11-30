# License backend
Deploy this folder as a Node.js 18+ app. Start command: npm start.
Set ADMIN_PASSWORD to a strong password of 16+ characters. ADMIN_USER optional (default admin). PORT normally supplied by hosting. DATA_DIR should point to persistent storage. Set TRUST_PROXY=1 only when host proxy provides X-Forwarded-For.
Open root URL and authenticate using HTTP Basic credentials.
POST /api/license/validate with JSON {"license_key":"ABCDEFGHIJKL","product":"EconomySMPCore"} returns {"valid":true} only when active key and connecting IP match.
