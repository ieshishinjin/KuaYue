package cn.kycraft.kuayue.content.tech_tree;

import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.loading.FMLEnvironment;

/**
 * Forge 1.20.1 replacement for the NeoForge player data attachment: progress is persisted in the
 * player's persistent NBT through {@link PlayerProgress}.
 */
public final class TechTreeAttachments {

    private static boolean initialized;

    private TechTreeAttachments() {
    }

    /**
     * Installs the lifecycle hooks that save, copy and release per-player tech tree progress.
     * Safe to call twice.
     */
    public static synchronized void init(IEventBus modEventBus) {
        if (initialized) return;
        initialized = true;
        MinecraftForge.EVENT_BUS.addListener((PlayerEvent.PlayerLoggedOutEvent event) -> {
            if (event.getEntity() instanceof ServerPlayer player) {
                PlayerProgress.save(player);
                PlayerProgress.unload(player.getUUID());
            }
        });
        MinecraftForge.EVENT_BUS.addListener((PlayerEvent.Clone event) -> {
            if (event.getOriginal() instanceof ServerPlayer original
                    && event.getEntity() instanceof ServerPlayer replacement) {
                PlayerProgress.clone(original, replacement);
            }
        });
    }
}
