package com.minty.client.render;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ARGB;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;

import com.minty.client.module.DiamondVisualsModule;
import com.minty.client.module.ModuleManager;

public final class DiamondOreRenderer {
    private static final int COLOR = ARGB.colorFromFloat(0.34f, 0.1f, 0.85f, 1.0f);

    private DiamondOreRenderer() {
    }

    public static void register() {
        LevelRenderEvents.BEFORE_TRANSLUCENT_TERRAIN.register(DiamondOreRenderer::render);
    }

    private static void render(LevelRenderContext context) {
        if (!ModuleManager.isEnabled("diamond_visuals")) {
            return;
        }

        Vec3 camera = context.levelState().cameraRenderState.pos;
        PoseStack poses = context.poseStack();

        for (BlockPos pos : DiamondVisualsModule.getOres()) {
            double x = pos.getX() - camera.x;
            double y = pos.getY() - camera.y;
            double z = pos.getZ() - camera.z;
            poses.pushPose();
            poses.translate(x, y, z);
            context.submitNodeCollector().submitCustomGeometry(poses, RenderTypes.debugFilledBox(), (pose, buffer) -> {
                AABB box = new AABB(0.04, 0.04, 0.04, 0.96, 0.96, 0.96);
                buffer.addVertex(pose, (float) box.minX, (float) box.minY, (float) box.minZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.maxX, (float) box.minY, (float) box.minZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.maxX, (float) box.maxY, (float) box.minZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.minX, (float) box.maxY, (float) box.minZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.maxX, (float) box.minY, (float) box.maxZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.minX, (float) box.minY, (float) box.maxZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.minX, (float) box.maxY, (float) box.maxZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.maxX, (float) box.maxY, (float) box.maxZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.minX, (float) box.minY, (float) box.maxZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.minX, (float) box.minY, (float) box.minZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.minX, (float) box.maxY, (float) box.minZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.minX, (float) box.maxY, (float) box.maxZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.maxX, (float) box.minY, (float) box.minZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.maxX, (float) box.minY, (float) box.maxZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.maxX, (float) box.maxY, (float) box.maxZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.maxX, (float) box.maxY, (float) box.minZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.minX, (float) box.maxY, (float) box.minZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.maxX, (float) box.maxY, (float) box.minZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.maxX, (float) box.maxY, (float) box.maxZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.minX, (float) box.maxY, (float) box.maxZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.minX, (float) box.minY, (float) box.maxZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.maxX, (float) box.minY, (float) box.maxZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.maxX, (float) box.minY, (float) box.minZ).setColor(COLOR);
                buffer.addVertex(pose, (float) box.minX, (float) box.minY, (float) box.minZ).setColor(COLOR);
            });
            poses.popPose();
        }
    }
}
