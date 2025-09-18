package net.snowsign.snowverter;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Snowverter implements ModInitializer {
    public static Logger LOGGER = LoggerFactory.getLogger("snowverter");
    @Override
    public void onInitialize() {
        Snowverter.LOGGER.info("Loaded");
    }
}
