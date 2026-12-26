package cn.kycraft.kuayue.coupling.event;

import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.Cancelable;

import java.util.UUID;

@Cancelable
public final class TrainCouplerPreMergeEvent extends Event {

    private final UUID locoId;
    private final UUID carriageId;
    private final boolean locoHead;
    private final boolean carriageTail;
    private final float spacing;

    public TrainCouplerPreMergeEvent(
            UUID locoId,
            UUID carriageId,
            boolean locoHead,
            boolean carriageTail,
            float spacing
    ) {
        this.locoId = locoId;
        this.carriageId = carriageId;
        this.locoHead = locoHead;
        this.carriageTail = carriageTail;
        this.spacing = spacing;
    }

    public UUID getLocoId() {
        return locoId;
    }

    public UUID getCarriageId() {
        return carriageId;
    }

    public boolean isLocoHead() {
        return locoHead;
    }

    public boolean isCarriageTail() {
        return carriageTail;
    }

    public float getSpacing() {
        return spacing;
    }
}
