package cn.kycraft.kuayue.time;

import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.event.TickEvent.ClientTickEvent;

@EventBusSubscriber(modid = "kuayue", value = Dist.CLIENT)
public final class RailwayTimeClient {
    private RailwayTimeClient() {}

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent event) {
        if (event.phase != net.minecraftforge.event.TickEvent.Phase.END) return;
        var level = Minecraft.getInstance().level;
        if (level != null) RailwayTimeSync.advanceClient(level.getGameTime());
    }

    @SubscribeEvent
    public static void onLogout(ClientPlayerNetworkEvent.LoggingOut event) {
        RailwayTimeSync.resetClient();
    }
}
