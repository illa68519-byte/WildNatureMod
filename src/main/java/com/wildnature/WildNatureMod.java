package com.wildnature;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

import java.util.HashMap;
import java.util.Map;

public class WildNatureMod implements ModInitializer {
    public static final String MOD_ID = "wildnature";
    public static final Map<String, EntityType<WildAnimalEntity>> ANIMALS = new HashMap<>();

    @Override
    public void onInitialize() {
        registerAnimal("deer", 16.0, 0.32, 0.8f, 1.3f, false);
        registerAnimal("bear", 30.0, 0.28, 1.3f, 1.4f, false);
        registerAnimal("duck", 6.0, 0.25, 0.5f, 0.6f, false);
        registerAnimal("rooster", 6.0, 0.27, 0.5f, 0.7f, false);
        registerAnimal("hen", 5.0, 0.25, 0.4f, 0.6f, false);
        registerAnimal("pigeon", 4.0, 0.28, 0.4f, 0.5f, false);
        registerAnimal("crow", 5.0, 0.30, 0.4f, 0.5f, false);
        registerAnimal("capybara", 20.0, 0.22, 0.9f, 0.9f, true);
        registerAnimal("magpie", 5.0, 0.30, 0.4f, 0.5f, false);
        registerAnimal("goose", 10.0, 0.28, 0.6f, 0.8f, false);
        registerAnimal("domestic_cat", 12.0, 0.30, 0.6f, 0.7f, false);
        registerAnimal("domestic_dog", 20.0, 0.32, 0.6f, 0.85f, false);
        registerAnimal("hedgehog", 8.0, 0.22, 0.45f, 0.4f, false);
        registerAnimal("hare", 6.0, 0.38, 0.5f, 0.6f, false);
    }

    private void registerAnimal(String name, double hp, double speed, float w, float h, boolean isCapybara) {
        Identifier id = Identifier.of(MOD_ID, name);
        RegistryKey<EntityType<?>> entityKey = RegistryKey.of(RegistryKeys.ENTITY_TYPE, id);

        EntityType<WildAnimalEntity> type = Registry.register(
            Registries.ENTITY_TYPE,
            entityKey,
            EntityType.Builder.<WildAnimalEntity>create((t, world) -> new WildAnimalEntity(t, world, isCapybara), SpawnGroup.CREATURE)
                .dimensions(w, h)
                .build(entityKey)
        );
        ANIMALS.put(name, type);

        DefaultAttributeContainer.Builder attrs = MobEntity.createMobAttributes()
            .add(EntityAttributes.MAX_HEALTH, hp)
            .add(EntityAttributes.MOVEMENT_SPEED, speed);
        FabricDefaultAttributeRegistry.register(type, attrs);

        Identifier eggId = Identifier.of(MOD_ID, name + "_spawn_egg");
        RegistryKey<Item> eggKey = RegistryKey.of(RegistryKeys.ITEM, eggId);
        Item egg = Registry.register(
            Registries.ITEM,
            eggKey,
            new SpawnEggItem(new Item.Settings().registryKey(eggKey).spawnEgg(type))
        );

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS).register(entries -> entries.add(egg));
    }

    public static class WildAnimalEntity extends PathAwareEntity {
        private final boolean isCapybara;

        public WildAnimalEntity(EntityType<? extends PathAwareEntity> type, World world, boolean isCapybara) {
            super(type, world);
            this.isCapybara = isCapybara;
        }

        @Override
        protected void initGoals() {
            this.goalSelector.add(0, new SwimGoal(this));
            this.goalSelector.add(1, new EscapeDangerGoal(this, 1.35));
            this.goalSelector.add(2, new WanderAroundFarGoal(this, 1.0));
            this.goalSelector.add(3, new LookAtEntityGoal(this, PlayerEntity.class, 6.0f));
            this.goalSelector.add(4, new LookAroundGoal(this));
        }

        @Override
        public void tick() {
            super.tick();
            if (this.isCapybara && !this.getEntityWorld().isClient() && this.age % 60 == 0) {
                for (PlayerEntity player : this.getEntityWorld().getPlayers()) {
                    if (player.squaredDistanceTo(this) <= 36.0) {
                        player.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 80, 0, true, false));
                    }
                }
            }
        }
    }
}
