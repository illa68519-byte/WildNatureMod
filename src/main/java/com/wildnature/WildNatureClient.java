package com.wildnature;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.*;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.util.Identifier;

public class WildNatureClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        registerChickenLike("duck", "textures/entity/chicken.png", 0.4f);
        registerChickenLike("rooster", "textures/entity/chicken.png", 0.45f);
        registerChickenLike("hen", "textures/entity/chicken.png", 0.4f);
        registerChickenLike("pigeon", "textures/entity/chicken.png", 0.3f);
        registerChickenLike("crow", "textures/entity/chicken.png", 0.35f);
        registerChickenLike("magpie", "textures/entity/chicken.png", 0.35f);
        registerChickenLike("goose", "textures/entity/chicken.png", 0.55f);

        registerPigLike("capybara", "textures/entity/pig/pig.png", 0.75f);
        registerPigLike("hedgehog", "textures/entity/pig/pig.png", 0.4f);
        registerPigLike("hare", "textures/entity/pig/pig.png", 0.45f);

        registerCowLike("deer", "textures/entity/cow/cow.png", 0.8f);
        registerCowLike("bear", "textures/entity/bear/polarbear.png", 1.1f);
        registerCowLike("domestic_cat", "textures/entity/cat/tabby.png", 0.5f);
        registerCowLike("domestic_dog", "textures/entity/wolf/wolf.png", 0.6f);
    }

    private void registerChickenLike(String name, String tex, float shadow) {
        EntityRendererRegistry.register(WildNatureMod.ANIMALS.get(name), ctx ->
            new SimpleAnimalRenderer<>(ctx, new ChickenEntityModel(ctx.getPart(EntityModelLayers.CHICKEN)), shadow, Identifier.ofVanilla(tex))
        );
    }

    private void registerPigLike(String name, String tex, float shadow) {
        EntityRendererRegistry.register(WildNatureMod.ANIMALS.get(name), ctx ->
            new SimpleAnimalRenderer<>(ctx, new PigEntityModel(ctx.getPart(EntityModelLayers.PIG)), shadow, Identifier.ofVanilla(tex))
        );
    }

    private void registerCowLike(String name, String tex, float shadow) {
        EntityRendererRegistry.register(WildNatureMod.ANIMALS.get(name), ctx ->
            new SimpleAnimalRenderer<>(ctx, new CowEntityModel(ctx.getPart(EntityModelLayers.COW)), shadow, Identifier.ofVanilla(tex))
        );
    }

    public static class SimpleAnimalRenderer<M extends EntityModel<LivingEntityRenderState>> extends MobEntityRenderer<WildNatureMod.WildAnimalEntity, LivingEntityRenderState, M> {
        private final Identifier texture;

        public SimpleAnimalRenderer(EntityRendererFactory.Context ctx, M model, float shadow, Identifier texture) {
            super(ctx, model, shadow);
            this.texture = texture;
        }

        @Override
        public LivingEntityRenderState createRenderState() {
            return new LivingEntityRenderState();
        }

        @Override
        public Identifier getTexture(LivingEntityRenderState state) {
            return this.texture;
        }
    }
}
