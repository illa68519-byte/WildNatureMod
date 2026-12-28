package com.wildnature;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.client.render.entity.state.*;
import net.minecraft.util.Identifier;

public class WildNatureClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        registerBird("duck", "textures/entity/chicken/temperate_chicken.png", 0.4f);
        registerBird("rooster", "textures/entity/chicken/warm_chicken.png", 0.45f);
        registerBird("hen", "textures/entity/chicken/temperate_chicken.png", 0.4f);
        registerBird("pigeon", "textures/entity/chicken/cold_chicken.png", 0.3f);
        registerBird("crow", "textures/entity/chicken/cold_chicken.png", 0.35f);
        registerBird("magpie", "textures/entity/chicken/cold_chicken.png", 0.35f);
        registerBird("goose", "textures/entity/chicken/temperate_chicken.png", 0.55f);

        registerPig("capybara", "textures/entity/pig/warm_pig.png", 0.75f);
        registerPig("hedgehog", "textures/entity/pig/cold_pig.png", 0.4f);
        registerPig("hare", "textures/entity/pig/temperate_pig.png", 0.45f);

        registerCow("deer", "textures/entity/cow/warm_cow.png", 0.8f);
        registerCow("bear", "textures/entity/bear/polarbear.png", 1.1f);
        registerCow("domestic_cat", "textures/entity/cat/tabby.png", 0.5f);
        registerCow("domestic_dog", "textures/entity/wolf/wolf.png", 0.6f);
    }

    private void registerBird(String name, String tex, float shadow) {
        Identifier id = Identifier.ofVanilla(tex);
        EntityRendererRegistry.register(WildNatureMod.ANIMALS.get(name), ctx ->
            new MobEntityRenderer<WildNatureMod.WildAnimalEntity, ChickenEntityRenderState, ChickenEntityModel>(
                ctx, new ChickenEntityModel(ctx.getPart(EntityModelLayers.CHICKEN)), shadow) {
                @Override public ChickenEntityRenderState createRenderState() { return new ChickenEntityRenderState(); }
                @Override public Identifier getTexture(ChickenEntityRenderState state) { return id; }
            }
        );
    }

    private void registerPig(String name, String tex, float shadow) {
        Identifier id = Identifier.ofVanilla(tex);
        EntityRendererRegistry.register(WildNatureMod.ANIMALS.get(name), ctx ->
            new MobEntityRenderer<WildNatureMod.WildAnimalEntity, PigEntityRenderState, PigEntityModel>(
                ctx, new PigEntityModel(ctx.getPart(EntityModelLayers.PIG)), shadow) {
                @Override public PigEntityRenderState createRenderState() { return new PigEntityRenderState(); }
                @Override public Identifier getTexture(PigEntityRenderState state) { return id; }
            }
        );
    }

    private void registerCow(String name, String tex, float shadow) {
        Identifier id = Identifier.ofVanilla(tex);
        EntityRendererRegistry.register(WildNatureMod.ANIMALS.get(name), ctx ->
            new MobEntityRenderer<WildNatureMod.WildAnimalEntity, LivingEntityRenderState, CowEntityModel>(
                ctx, new CowEntityModel(ctx.getPart(EntityModelLayers.COW)), shadow) {
                @Override public LivingEntityRenderState createRenderState() { return new LivingEntityRenderState(); }
                @Override public Identifier getTexture(LivingEntityRenderState state) { return id; }
            }
        );
    }
}
