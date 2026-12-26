package com.rom440.gunt;

import com.rom440.gunt.entity.GuntEntityTypes;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Gunt implements ModInitializer {
    public static final String MOD_ID = "gunt";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        GuntEntityTypes.registerModEntities();
        GuntEntityTypes.registerAttributes();
        LOGGER.info("Gunt initialized. Temporary test entity: gunt:gunt");
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
