package com.minty.client.module;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class AimAssistModule {
    private static final double MAX_DISTANCE_SQR = 36.0;
    private static final double MAX_ANGLE = 32.0;
    private static final float TURN_SPEED = 0.42f;

    private AimAssistModule() {
    }

    public static void tick(Minecraft client) {
        if (!ModuleManager.isEnabled("head_lock") || client.player == null || client.level == null) {
            return;
        }

        Player local = client.player;
        Player target = client.level.players().stream()
                .filter(player -> player != local && player.isAlive() && !player.isSpectator())
                .filter(player -> local.distanceToSqr(player) <= MAX_DISTANCE_SQR)
                .filter(player -> angleTo(local, player) <= MAX_ANGLE)
                .min((a, b) -> Double.compare(angleTo(local, a), angleTo(local, b)))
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

        local.setYRot(local.getYRot() + wrapDegrees(targetYaw - local.getYRot()) * TURN_SPEED);
        local.setXRot(local.getXRot() + (targetPitch - local.getXRot()) * TURN_SPEED);
    }

    private static double angleTo(Player source, Player target) {
        Vec3 delta = target.getEyePosition().subtract(source.getEyePosition()).normalize();
        Vec3 look = source.getLookAngle();
        double dot = Math.max(-1.0, Math.min(1.0, look.dot(delta)));
        return Math.toDegrees(Math.acos(dot));
    }

    private static float wrapDegrees(float angle) {
        angle %= 360.0f;
        if (angle >= 180.0f) angle -= 360.0f;
        if (angle < -180.0f) angle += 360.0f;
        return angle;
    }
}
