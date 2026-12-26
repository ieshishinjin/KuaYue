package cn.kycraft.kuayue.interlocking.signal.client;

import cn.kycraft.kuayue.interlocking.signal.SignalConfigurationBehaviour;
import cn.kycraft.kuayue.interlocking.signal.SignalConfigurationMenu;
import cn.kycraft.kuayue.interlocking.signal.SignalConfigurationPackets;
import cn.kycraft.kuayue.spi.ui.ClientUiHooks;

import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;

import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = "kuayue", value = Dist.CLIENT)
public final class SignalClientHooks {
    private SignalClientHooks() {}

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        ClientUiHooks.register(SignalConfigurationMenu.class, SignalConfigurationLayout::build);
        SignalConfigurationPackets.setLevelsHandler(
                (pos, levels) -> {
                    var level = Minecraft.getInstance().level;
                    if (level != null
                            && level.hasChunkAt(pos)
                            && level.getBlockEntity(pos) instanceof SmartBlockEntity be) {
                        var behaviour = be.getBehaviour(SignalConfigurationBehaviour.TYPE);
                        if (behaviour != null) behaviour.setClientLevels(levels);
                    }
                });
    }
}
