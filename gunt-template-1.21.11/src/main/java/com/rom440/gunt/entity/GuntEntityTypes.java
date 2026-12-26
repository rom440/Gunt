package com.rom440.gunt.entity;

import com.rom440.gunt.Gunt;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

/**
 * Registers Gunt as the entity ID "gunt:gunt".
 * This makes the vanilla /summon command able to create the test entity.
 */
public final class GuntEntityTypes {
    public static final EntityType<GuntEntity> GUNT = register(
            "gunt",
            EntityType.Builder.<GuntEntity>of(GuntEntity::new, MobCategory.MONSTER)
                    .sized(1.5F, 6.0F)
                    .clientTrackingRange(10)
                    .updateInterval(2)
    );

    private GuntEntityTypes() {
    }

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, Gunt.id(name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void registerModEntities() {
        Gunt.LOGGER.info("Registering Gunt entity types");
    }

    public static void registerAttributes() {
        FabricDefaultAttributeRegistry.register(GUNT, GuntEntity.createAttributes());
    }
}
