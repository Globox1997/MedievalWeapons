package net.medievalweapons.init;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.medievalweapons.compat.CompatRender;
import net.medievalweapons.entity.renderer.Francisca_Entity_Renderer;
import net.medievalweapons.entity.renderer.Healing_Ball_Entity_Renderer;
import net.medievalweapons.entity.renderer.Javelin_Entity_Renderer;
import net.medievalweapons.init.ParticleInit.HealingAuraParticle;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderPhase;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.DyeColor;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class RenderInit {

    public static final Map<DyeColor, RenderLayer> CUSTOM_GLINT = customGlints();

    public static void init() {
        // Francisca
        EntityRendererRegistry.register(EntityInit.WOODEN_FRANCISCA, Francisca_Entity_Renderer::new);
        EntityRendererRegistry.register(EntityInit.STONE_FRANCISCA, Francisca_Entity_Renderer::new);
        EntityRendererRegistry.register(EntityInit.IRON_FRANCISCA, Francisca_Entity_Renderer::new);
        EntityRendererRegistry.register(EntityInit.GOLDEN_FRANCISCA, Francisca_Entity_Renderer::new);
        EntityRendererRegistry.register(EntityInit.DIAMOND_FRANCISCA, Francisca_Entity_Renderer::new);
        EntityRendererRegistry.register(EntityInit.NETHERITE_FRANCISCA, Francisca_Entity_Renderer::new);
        // Javelin
        EntityRendererRegistry.register(EntityInit.WOODEN_JAVELIN, Javelin_Entity_Renderer::new);
        EntityRendererRegistry.register(EntityInit.STONE_JAVELIN, Javelin_Entity_Renderer::new);
        EntityRendererRegistry.register(EntityInit.IRON_JAVELIN, Javelin_Entity_Renderer::new);
        EntityRendererRegistry.register(EntityInit.GOLDEN_JAVELIN, Javelin_Entity_Renderer::new);
        EntityRendererRegistry.register(EntityInit.DIAMOND_JAVELIN, Javelin_Entity_Renderer::new);
        EntityRendererRegistry.register(EntityInit.NETHERITE_JAVELIN, Javelin_Entity_Renderer::new);
        // Healing Ball
        EntityRendererRegistry.register(EntityInit.HEALING_BALL_ENTITY, Healing_Ball_Entity_Renderer::new);
        // Particle
        ParticleFactoryRegistry.getInstance().register(ParticleInit.HEALING_AURA_PARTICLE, HealingAuraParticle.Factory::new);
        // Compat
        CompatRender.loadRenderer();
    }

    private static Map<DyeColor, RenderLayer> customGlints() {
        Map<DyeColor, RenderLayer> map = new HashMap<>();
        for (DyeColor color : List.of(DyeColor.BLUE, DyeColor.RED, DyeColor.YELLOW)) {
            final Identifier glintId = new Identifier("medievalweapons", "textures/glint/" + color.getName() + "_item_glint.png");
            map.put(color,
                    RenderLayer.of(color.getName() + "_glint", VertexFormats.POSITION_TEXTURE, VertexFormat.DrawMode.QUADS, 256,
                            RenderLayer.MultiPhaseParameters.builder().program(RenderPhase.GLINT_PROGRAM).texture(new RenderPhase.Texture(glintId, true, false))
                                    .writeMaskState(RenderPhase.COLOR_MASK).cull(RenderPhase.DISABLE_CULLING).depthTest(RenderPhase.EQUAL_DEPTH_TEST)
                                    .transparency(RenderPhase.GLINT_TRANSPARENCY).texturing(RenderPhase.GLINT_TEXTURING).build(false)));
        }
        return map;
    }

}
