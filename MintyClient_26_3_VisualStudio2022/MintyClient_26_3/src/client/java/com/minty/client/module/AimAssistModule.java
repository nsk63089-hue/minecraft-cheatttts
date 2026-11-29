package com.minty.client.module;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class AimAssistModule {
    private static final double MAX_DISTANCE_SQR = 32.0 * 32.0;
    private static final float TURN_SPEED = 1.0f;

    private AimAssistModule() {
    }

    public static void tick(Minecraft client) {
        Player local = client.player;
        if (!ModuleManager.isEnabled("aim_assist") || local == null || client.level == null
                || !client.options.keyUse.isDown()) {
            return;
        }

        Monster target = client.level.getEntitiesOfClass(
                        Monster.class,
                        local.getBoundingBox().inflate(32.0),
                        entity -> entity.isAlive() && !entity.isRemoved() && local.hasLineOfSight(entity)
                ).stream()
                .filter(entity -> local.distanceToSqr(entity) <= MAX_DISTANCE_SQR)
                .min((first, second) -> Double.compare(
                        local.distanceToSqr(first), local.distanceToSqr(second)))
                .orElse(null);

        if (target == null) {
            return;
        }

        Vec3 eye = local.getEyePosition();
        Vec3 head = target.getEyePosition();
        double dx = head.x - eye.x;
        double dy = head.y - eye.y;
        double dz = head.z - eye.z;
        double horizontal = Math.sqrt(dx * dx + dz * dz);

        float targetYaw = (float) (Math.toDegrees(Math.atan2(dz, dx)) - 90.0);
        float targetPitch = (float) -Math.toDegrees(Math.atan2(dy, horizontal));

        local.setYRot(local.getYRot() + Mth.wrapDegrees(targetYaw - local.getYRot()) * TURN_SPEED);
        local.setXRot(local.getXRot() + (targetPitch - local.getXRot()) * TURN_SPEED);
        local.setYHeadRot(local.getYRot());
    }
}
