package com.minty.client.module;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;

public final class DiamondVisualsModule {
    private static final int HORIZONTAL_RANGE = 32;
    private static final int RESCAN_TICKS = 20;
    private static final List<BlockPos> ORES = new ArrayList<>();
    private static int ticksUntilScan;

    private DiamondVisualsModule() {
    }

    public static void tick(Minecraft client) {
        if (!ModuleManager.isEnabled("diamond_visuals") || client.player == null || client.level == null) {
            ORES.clear();
            ticksUntilScan = 0;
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
        int minY = client.level.getMinY();
        int maxY = client.level.getMaxY();
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();

        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                if (!client.level.hasChunkAt(cursor.set(x, origin.getY(), z))) {
                    continue;
                }

                for (int y = minY; y < maxY; y++) {
                    cursor.set(x, y, z);
                    var state = client.level.getBlockState(cursor);
                    if (state.is(Blocks.DIAMOND_ORE) || state.is(Blocks.DEEPSLATE_DIAMOND_ORE)) {
                        ORES.add(cursor.immutable());
                    }
                }
            }
        }
    }

    public static List<BlockPos> getOres() {
        return List.copyOf(ORES);
    }
}
