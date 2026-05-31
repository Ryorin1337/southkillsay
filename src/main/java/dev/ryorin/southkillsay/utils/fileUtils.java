package dev.ryorin.southkillsay.utils;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class fileUtils {
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("southkillsay.json");
    private static final Gson GSON = new Gson();

    public static boolean Enable = true;
    public static boolean UsePacketSay = false;

    public static void releaseKillSay() throws Exception {
        Path dir = FabricLoader.getInstance().getGameDir().resolve("Southside-nextgen");
        Path file = dir.resolve("killsay.txt");

        if (Files.exists(file)) {
            return;
        }

        Files.createDirectories(dir);
        try (InputStream is = fileUtils.class.getResourceAsStream("/assets/southkillsay/killsay.txt")) {
            if (is == null) {
                throw new Exception("KillSay resource not found");
            }
            Files.copy(is, file, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    public static void loadConfig() {
        try {
            if (!Files.exists(CONFIG_PATH)) {
                saveConfig();
                return;
            }

            JsonObject json = GSON.fromJson(Files.newBufferedReader(CONFIG_PATH), JsonObject.class);
            Enable = getBoolean(json, "Enable", Enable);
            UsePacketSay = getBoolean(json, "UsePacketSay", UsePacketSay);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void saveConfig() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            JsonObject json = new JsonObject();
            json.addProperty("Enable", Enable);
            json.addProperty("UsePacketSay", UsePacketSay);
            Files.writeString(CONFIG_PATH, GSON.toJson(json));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static boolean getBoolean(JsonObject json, String key, boolean defaultValue) {
        if (json == null || !json.has(key) || json.get(key).isJsonNull()) {
            return defaultValue;
        }
        return json.get(key).getAsBoolean();
    }
}
