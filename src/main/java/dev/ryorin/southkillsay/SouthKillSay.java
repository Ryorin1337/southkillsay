package dev.ryorin.southkillsay;

import net.fabricmc.api.ModInitializer;
import dev.ryorin.southkillsay.utils.fileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SouthKillSay implements ModInitializer {
    public static final String MOD_ID = "southkillsay";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final KillSayManager MANAGER = new KillSayManager();

    @Override
    public void onInitialize() {
        LOGGER.info("SouthKillSay Initialized!");
        try {
            fileUtils.releaseKillSay();
        } catch (Exception e) {
            e.printStackTrace();
        }
        fileUtils.loadConfig();
        MANAGER.applyConfig();
        MANAGER.reloadMessages();
        KeyHandler.register();
    }
}
