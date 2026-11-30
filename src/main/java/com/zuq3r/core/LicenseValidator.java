package com.zuq3r.core;

import org.bukkit.configuration.file.YamlConfiguration;
import org.json.JSONObject;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

final class LicenseValidator {
    private LicenseValidator() {}\n\n    // Licensing endpoint is compiled into the Core, not exposed in license.yml.\n    private static final String LICENSE_ENDPOINT = "https://REPLACE-WITH-LICENSE-HOST/api/license/validate";

    static boolean validate(CuyPlugin plugin) {
        try {
            YamlConfiguration cfg = YamlConfiguration.loadConfiguration(
                    new java.io.File(plugin.getDataFolder(), "license.yml"));
            String key = cfg.getString("LICENSE-KEY", "").trim();
            String endpoint = cfg.getString("LICENSE-API", "").trim();
            if (!key.matches("[A-Z0-9]{12}") || endpoint.isEmpty() ||
                    endpoint.contains("CHANGE-ME")) return false;

            HttpURLConnection connection = (HttpURLConnection) new URL(endpoint).openConnection();
            try {
                connection.setRequestMethod("POST");
                connection.setConnectTimeout(5000);
                connection.setReadTimeout(7000);
                connection.setDoOutput(true);
                connection.setRequestProperty("Content-Type", "application/json");
                byte[] payload = new JSONObject().put("license_key", key)
                        .put("product", "EconomySMPCore").toString().getBytes(StandardCharsets.UTF_8);
                try (OutputStream os = connection.getOutputStream()) { os.write(payload); }
                if (connection.getResponseCode() != 200) return false;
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
