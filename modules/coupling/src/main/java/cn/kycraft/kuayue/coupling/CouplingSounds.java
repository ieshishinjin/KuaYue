package cn.kycraft.kuayue.coupling;

import cn.kycraft.kuayue.KuaYue;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class CouplingSounds {

    private static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(Registries.SOUND_EVENT, KuaYue.MODID);

    public static final RegistryObject<SoundEvent> COUPLER =
            SOUND_EVENTS.register(
                    "coupler",
                    () -> SoundEvent.createVariableRangeEvent(
                            new ResourceLocation(KuaYue.MODID, "coupler")
                    )
            );

    private CouplingSounds() {}

    public static void register(IEventBus modEventBus) {
        SOUND_EVENTS.register(modEventBus);
    }
}
