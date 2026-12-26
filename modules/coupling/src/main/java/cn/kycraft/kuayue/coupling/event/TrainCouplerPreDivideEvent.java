package cn.kycraft.kuayue.coupling.event;

import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.Cancelable;

import java.util.UUID;

@Cancelable
public final class TrainCouplerPreDivideEvent extends Event {

    private final UUID originalTrainId;
    private final UUID newTrainId;
    private final int carriageIndex;

    public TrainCouplerPreDivideEvent(UUID originalTrainId, UUID newTrainId, int carriageIndex) {
        this.originalTrainId = originalTrainId;
        this.newTrainId = newTrainId;
        this.carriageIndex = carriageIndex;
    }

    public UUID getOriginalTrainId() {
        return originalTrainId;
    }

    public UUID getNewTrainId() {
        return newTrainId;
    }

    public int getCarriageIndex() {
        return carriageIndex;
    }
}
