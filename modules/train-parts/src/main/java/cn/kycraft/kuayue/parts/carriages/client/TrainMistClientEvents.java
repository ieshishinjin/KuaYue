package cn.kycraft.kuayue.parts.carriages.client;

import cn.kycraft.lattice.rendering.compat.Compat;

import cn.kycraft.kuayue.KuaYue;
import com.simibubi.create.content.trains.entity.Carriage;
import com.simibubi.create.content.trains.entity.CarriageContraption;
import com.simibubi.create.content.trains.entity.CarriageContraptionEntity;
import cn.kycraft.lattice.create.content.contraption.event.ModifyContraptionWeatherEffectEvent;
import cn.kycraft.lattice.create.content.contraption.event.ModifyContraptionWeatherEffectEvent.Mode;
import net.minecraft.core.Direction;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

import java.util.List;

@EventBusSubscriber(modid = KuaYue.MODID, value = Dist.CLIENT)
public final class TrainMistClientEvents {
    private TrainMistClientEvents() {}

    @SubscribeEvent
    public static void onWeatherEffect(ModifyContraptionWeatherEffectEvent event) {
        if (!(event.getEntity() instanceof CarriageContraptionEntity entity)) return;
        if (event.getMode() != Mode.WATER_MIST) {
            event.setFogAmount(0f);
            return;
        }
        if (event.getFogAmount() <= 0f || !(entity.getContraption() instanceof CarriageContraption contraption)) return;

        Carriage carriage = entity.getCarriage();
        if (carriage == null || carriage.train == null) return;
        List<Carriage> carriages = carriage.train.carriages;
        if (carriages.isEmpty()) return;

        boolean backwards = entity.movingBackwards;
        Carriage tail = backwards ? Compat.first(carriages) : Compat.last(carriages);
        if (carriage == tail) {
            // Create builds the consist away from its first carriage in the assembly direction.
            Direction rear = contraption.getAssemblyDirection();
            event.setFogWakeDirection(backwards ? rear.getOpposite() : rear);
        }
    }
}
