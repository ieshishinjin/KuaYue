package cn.kycraft.kuayue.update;

import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.AddReloadListenerEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.event.TickEvent.ServerTickEvent;

/**
 * Triggers KuaYue 1.0 -> 2.0 data model upgrades on server, reload, tick, and player lifecycle hooks.
 */
public final class UpdateServerEvents {

    @SubscribeEvent
    public void onAddReloadListeners(AddReloadListenerEvent event) {
        event.addListener(UpdateManager.getInstance().bogeyReloadListener());
    }

    @SubscribeEvent
    public void onServerStarted(ServerStartedEvent event) {
        UpdateManager.getInstance().runServerUpgrades(event.getServer());
    }

    @SubscribeEvent
    public void onServerStopped(ServerStoppedEvent event) {
        UpdateManager.getInstance().onServerStopped();
    }

    @SubscribeEvent
    public void onServerTickPost(ServerTickEvent event) {
        if (event.phase != net.minecraftforge.event.TickEvent.Phase.END) return;
        UpdateManager.getInstance().onServerTick(event.getServer());
    }

    @SubscribeEvent
    public void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer serverPlayer) {
            UpdateManager.getInstance().migratePlayerTechTreeOnLogin(serverPlayer);
        }
    }
}
