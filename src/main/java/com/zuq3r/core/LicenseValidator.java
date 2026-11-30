package com.zuq3r.core;

import org.bukkit.configuration.file.YamlConfiguration;
import org.json.JSONObject;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

final class LicenseValidator {
    private LicenseValidator() {}

    // License endpoint is compiled into the Core.
    private static final String LICENSE_ENDPOINT = "https://7v8u1693hy.apps.bot-hosting.cloud/api/license/validate";

    static boolean validate(CuyPlugin plugin) {
        try {
            YamlConfiguration cfg = YamlConfiguration.loadConfiguration(
                    new java.io.File(plugin.getDataFolder(), "license.yml"));
            String key = cfg.getString("LICENSE-KEY", "").trim().toUpperCase().replace("-", "");
            if (!key.matches("[A-Z0-9]{12}")) return false;

            HttpURLConnection connection = (HttpURLConnection) new URL(LICENSE_ENDPOINT).openConnection();
            try {
                connection.setRequestMethod("POST");
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(7000);
                connection.setDoOutput(true);
                connection.setRequestProperty("Content-Type", "application/json");
                byte[] payload = new JSONObject().put("license_key", key)
                        .put("product", "EconomySMPCore")
                        .toString().getBytes(StandardCharsets.UTF_8);
                try (OutputStream os = connection.getOutputStream()) { os.write(payload); }
                int code = connection.getResponseCode();
                if (code != 200) {
                    plugin.getLogger().severe("License server rejected the key (HTTP " + code + ").");
                    try (var err = connection.getErrorStream()) {
                        if (err != null) plugin.getLogger().severe("License API: " + new String(err.readAllBytes(), StandardCharsets.UTF_8));
                    }
                    return false;
                }
                try (var input = connection.getInputStream()) {
                    return new JSONObject(new String(input.readAllBytes(), StandardCharsets.UTF_8))
                            .optBoolean("valid", false);
                }
            } finally {
                connection.disconnect();
            }
        } catch (Exception ex) {
            plugin.getLogger().warning("License server check failed: " + ex.getClass().getSimpleName());
            return false;
        }
    }
}
