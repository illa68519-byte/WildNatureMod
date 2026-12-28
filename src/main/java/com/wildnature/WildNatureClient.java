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
        registerBird("duck", 0.4f);
        registerBird("rooster", 0.45f);
        registerBird("hen", 0.4f);
        registerBird("pigeon", 0.3f);
        registerBird("crow", 0.35f);
        registerBird("magpie", 0.35f);
        registerBird("goose", 0.55f);

        registerPig("capybara", 0.75f);
        registerPig("hedgehog", 0.4f);
        registerRabbit("hare", 0.45f);

        registerCow("deer", 0.8f);
        registerBear("bear", 1.1f);
        registerCat("domestic_cat", 0.5f);
        registerWolf("domestic_dog", 0.6f);
    }

    private Identifier tex(String name) {
        return Identifier.of("wildnature", "textures/entity/" + name + ".png");
    }

    private void registerBird(String name, float shadow) {
        Identifier id = tex(name);
        EntityRendererRegistry.register(WildNatureMod.ANIMALS.get(name), ctx ->
            new MobEntityRenderer<WildNatureMod.WildAnimalEntity, ChickenEntityRenderState, ChickenEntityModel>(
                ctx, new ChickenEntityModel(ctx.getPart(EntityModelLayers.CHICKEN)), shadow) {
                @Override public ChickenEntityRenderState createRenderState() { return new ChickenEntityRenderState(); }
                @Override public Identifier getTexture(ChickenEntityRenderState state) { return id; }
            }
        );
    }

    private void registerPig(String name, float shadow) {
        Identifier id = tex(name);
        EntityRendererRegistry.register(WildNatureMod.ANIMALS.get(name), ctx ->
            new MobEntityRenderer<WildNatureMod.WildAnimalEntity, PigEntityRenderState, PigEntityModel>(
                ctx, new PigEntityModel(ctx.getPart(EntityModelLayers.PIG)), shadow) {
                @Override public PigEntityRenderState createRenderState() { return new PigEntityRenderState(); }
                @Override public Identifier getTexture(PigEntityRenderState state) { return id; }
            }
        );
    }

    private void registerRabbit(String name, float shadow) {
        Identifier id = tex(name);
        EntityRendererRegistry.register(WildNatureMod.ANIMALS.get(name), ctx ->
            new MobEntityRenderer<WildNatureMod.WildAnimalEntity, RabbitEntityRenderState, RabbitEntityModel>(
                ctx, new RabbitEntityModel(ctx.getPart(EntityModelLayers.RABBIT)), shadow) {
                @Override public RabbitEntityRenderState createRenderState() { return new RabbitEntityRenderState(); }
                @Override public Identifier getTexture(RabbitEntityRenderState state) { return id; }
            }
        );
    }

    private void registerCow(String name, float shadow) {
        Identifier id = tex(name);
        EntityRendererRegistry.register(WildNatureMod.ANIMALS.get(name), ctx ->
            new MobEntityRenderer<WildNatureMod.WildAnimalEntity, LivingEntityRenderState, CowEntityModel>(
                ctx, new CowEntityModel(ctx.getPart(EntityModelLayers.COW)), shadow) {
                @Override public LivingEntityRenderState createRenderState() { return new LivingEntityRenderState(); }
                @Override public Identifier getTexture(LivingEntityRenderState state) { return id; }
            }
        );
    }

    private void registerBear(String name, float shadow) {
        Identifier id = tex(name);
        EntityRendererRegistry.register(WildNatureMod.ANIMALS.get(name), ctx ->
            new MobEntityRenderer<WildNatureMod.WildAnimalEntity, PolarBearEntityRenderState, PolarBearEntityModel>(
                ctx, new PolarBearEntityModel(ctx.getPart(EntityModelLayers.POLAR_BEAR)), shadow) {
                @Override public PolarBearEntityRenderState createRenderState() { return new PolarBearEntityRenderState(); }
                @Override public Identifier getTexture(PolarBearEntityRenderState state) { return id; }
            }
        );
    }

    private void registerCat(String name, float shadow) {
        Identifier id = tex(name);
        EntityRendererRegistry.register(WildNatureMod.ANIMALS.get(name), ctx ->
            new MobEntityRenderer<WildNatureMod.WildAnimalEntity, CatEntityRenderState, CatEntityModel>(
                ctx, new CatEntityModel(ctx.getPart(EntityModelLayers.CAT)), shadow) {
                @Override public CatEntityRenderState createRenderState() { return new CatEntityRenderState(); }
                @Override public Identifier getTexture(CatEntityRenderState state) { return id; }
            }
        );
    }

    private void registerWolf(String name, float shadow) {
        Identifier id = tex(name);
        EntityRendererRegistry.register(WildNatureMod.ANIMALS.get(name), ctx ->
            new MobEntityRenderer<WildNatureMod.WildAnimalEntity, WolfEntityRenderState, WolfEntityModel>(
                ctx, new WolfEntityModel(ctx.getPart(EntityModelLayers.WOLF)), shadow) {
                @Override public WolfEntityRenderState createRenderState() { return new WolfEntityRenderState(); }
                @Override public Identifier getTexture(WolfEntityRenderState state) { return id; }
            }
        );
    }
}
