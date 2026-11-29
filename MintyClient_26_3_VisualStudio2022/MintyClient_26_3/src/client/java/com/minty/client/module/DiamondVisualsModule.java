package com.minty.client.module;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;

public final class DiamondVisualsModule {
    private static final int HORIZONTAL_RANGE = 100;
    private static final int VERTICAL_RANGE = 12;
    private static final int RESCAN_TICKS = 100;
    private static final List<BlockPos> ORES = new ArrayList<>();
    private static int ticksUntilScan;

    private DiamondVisualsModule() {
    }

    public static void tick(Minecraft client) {
        if (!ModuleManager.isEnabled("diamond_visuals") || client.player == null || client.level == null || client.getSingleplayerServer() == null) {
            ORES.clear();
            return;
        }

        if (ticksUntilScan-- > 0) {
            return;
        }

        ticksUntilScan = RESCAN_TICKS;
        ORES.clear();

        BlockPos origin = client.player.blockPosition();
        int minX = origin.getX() - HORIZONTAL_RANGE;
        int maxX = origin.getX() + HORIZONTAL_RANGE;
        int minZ = origin.getZ() - HORIZONTAL_RANGE;
        int maxZ = origin.getZ() + HORIZONTAL_RANGE;
        int minY = Math.max(client.level.getMinY(), origin.getY() - VERTICAL_RANGE);
        int maxY = Math.min(client.level.getMaxY() - 1, origin.getY() + VERTICAL_RANGE);

        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                if (!client.level.hasChunkAt(new BlockPos(x, origin.getY(), z))) {
                    continue;
                }
                for (int y = minY; y <= maxY; y++) {
                    BlockPos pos = new BlockPos(x, y, z);
                    if (client.level.getBlockState(pos).is(Blocks.DIAMOND_ORE)
                            || client.level.getBlockState(pos).is(Blocks.DEEPSLATE_DIAMOND_ORE)) {
                        ORES.add(pos.immutable());
                    }
                }
            }
        }
    }

    public static List<BlockPos> getOres() {
        return List.copyOf(ORES);
    }
}
