package com.llamenade.mobrelics.entity;

import com.llamenade.mobrelics.MobRelics;

import com.llamenade.mobrelics.entity.custom.EvokerPlatypusEntity;

import com.llamenade.mobrelics.entity.custom.FlamemanEntity;
import com.llamenade.mobrelics.entity.projectiles.Big_Bubble_Projectile;
import com.llamenade.mobrelics.entity.projectiles.Bubble_Projectile;
import com.llamenade.mobrelics.entity.projectiles.Pink_Big_Bubble_Projectile;
import com.llamenade.mobrelics.entity.projectiles.Pink_Bubble_Projectile;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MobRelics.MODID);

    public static final RegistryObject<EntityType<EvokerPlatypusEntity>> EVOKERPLATYPUS =
            ENTITY_TYPES.register("evokerplatypus", ()-> EntityType.Builder.of(EvokerPlatypusEntity::new, MobCategory.CREATURE)
                    .sized(2.5f,2.5f).build("evokerplatypus"));

    public static final RegistryObject<EntityType<FlamemanEntity>> FLAMEMAN =
            ENTITY_TYPES.register("flame", ()-> EntityType.Builder.of(FlamemanEntity::new, MobCategory.MONSTER)
                    .sized(1.5f,2.3f).fireImmune().build("flame"));



    public static final RegistryObject<EntityType<Bubble_Projectile>> BUBBLE_PROJECTILE = ENTITY_TYPES.register("bubble_projectile",
            () -> EntityType.Builder.<Bubble_Projectile>of(Bubble_Projectile::new, MobCategory.MISC)
            .sized(0.5F, 0.5F)
            .fireImmune()
            .clientTrackingRange(4)
            .updateInterval(10)
            .build(MobRelics.MODID + ":bubble_projectile"));

    public static final RegistryObject<EntityType<Pink_Bubble_Projectile>> PINK_BUBBLE_PROJECTILE = ENTITY_TYPES.register("pink_bubble_projectile",
            () -> EntityType.Builder.<Pink_Bubble_Projectile>of(Pink_Bubble_Projectile::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .fireImmune()
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(MobRelics.MODID + ":pink_bubble_projectile"));

    public static final RegistryObject<EntityType<Big_Bubble_Projectile>> BIG_BUBBLE_PROJECTILE = ENTITY_TYPES.register("big_bubble_projectile",
            () -> EntityType.Builder.<Big_Bubble_Projectile>of(Big_Bubble_Projectile::new, MobCategory.MISC)
                    .sized(2.5F, 0.15F)
                    .fireImmune()
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(MobRelics.MODID + ":big_bubble_projectile"));

    public static final RegistryObject<EntityType<Pink_Big_Bubble_Projectile>> PINK_BIG_BUBBLE_PROJECTILE = ENTITY_TYPES.register("pink_big_bubble_projectile",
            () -> EntityType.Builder.<Pink_Big_Bubble_Projectile>of(Pink_Big_Bubble_Projectile::new, MobCategory.MISC)
                    .sized(2.5F, 0.15F)
                    .fireImmune()
                    .clientTrackingRange(4)
                    .updateInterval(10)
                    .build(MobRelics.MODID + ":pink_big_bubble_projectile"));


    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
