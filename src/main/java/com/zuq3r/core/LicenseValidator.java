package com.zuq3r.core;

import org.bukkit.configuration.file.FileConfiguration;
import org.json.JSONObject;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

final class LicenseValidator {
    private LicenseValidator() {}

    static boolean validate(CuyPlugin plugin) {
        FileConfiguration cfg = plugin.getConfig();
        // license.yml is separate from config.yml
        var licenseCfg = plugin.getConfig();
        plugin.reloadConfig();
        String key = plugin.getConfig().getString("LICENSE-KEY", "").trim();
        String endpoint = plugin.getConfig().getString("LICENSE-API", "").trim();

        // These settings are read from license.yml below.
        try {
            java.io.File licenseFile = new java.io.File(plugin.getDataFolder(), "license.yml");
            org.bukkit.configuration.file.YamlConfiguration lc =
                    org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(licenseFile);
            key = lc.getString("LICENSE-KEY", "").trim();
            endpoint = lc.getString("LICENSE-API", "").trim();
        } catch (Exception ignored) { return false; }

        if (!key.matches("[A-Z0-9]{12}") || endpoint.isEmpty() ||
                endpoint.contains("CHANGE-ME")) return false;

        HttpURLConnection connection = null;
        try {
            connection = (HttpURLConnection) new URL(endpoint).openConnection();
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
                String response = new String(input.readAllBytes(), StandardCharsets.UTF_8);
                return new JSONObject(response).optBoolean("valid", false);
            }
        } catch (Exception ex) {
            plugin.getLogger().warning("License server check failed: " + ex.getClass().getSimpleName());
            return false;
        } finally {
            if (connection != null) connection.disconnect();
        }
    }
}
