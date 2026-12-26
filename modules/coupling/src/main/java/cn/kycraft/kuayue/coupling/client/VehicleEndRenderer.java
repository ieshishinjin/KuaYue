package cn.kycraft.kuayue.coupling.client;

import cn.kycraft.kuayue.coupling.attachment.*;

import com.mojang.blaze3d.vertex.PoseStack;
import com.simibubi.create.content.trains.entity.CarriageContraptionEntity;

import net.createmod.catnip.render.CachedBuffers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.*;
import net.minecraft.core.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import org.joml.Quaternionf;

import java.util.ArrayList;

final class VehicleEndRenderer {
    private VehicleEndRenderer() {}

    private static void translate(PoseStack pose, Vec3 point) {
        pose.translate(point.x, point.y, point.z);
    }

    private static BlockState state(TrainLine line, Direction out, boolean open, boolean coupled) {
        return BuiltInRegistries.BLOCK
                .get(line.id())
                .defaultBlockState()
                .setValue(EndFittingBlock.FACING, out)
                .setValue(EndFittingBlock.OPEN, open)
                .setValue(EndFittingBlock.LINKED, coupled);
    }


    /**
     * Bake only sections containing a preset. This works for both OBJ and animated 25K hosts and
     * does not bake a second, permanently dangling pipe into a Create contraption.
     */
    // Forge 1.20.1 has no chunk section geometry bake event; static end fittings
    // are rendered by the contraption renderer hook instead.

    static void rotateCar(PoseStack pose, CarriageContraptionEntity car, float partial) {
        var forward = car.applyRotation(new Vec3(0, 0, -1), partial);
        var up = car.applyRotation(new Vec3(0, 1, 0), partial);
        pose.mulPose(
                new Quaternionf().lookAlong(forward.toVector3f(), up.toVector3f()).conjugate());
    }

    static boolean mounted(
            CarriageContraptionEntity car,
            Direction assembly,
            CarriagePorts ports,
            PoseStack pose,
            MultiBufferSource buffers,
            Vec3 eye,
            float partial,
            int light) {
        boolean started = false;
        for (var mount : ports.all()) {
            boolean standalone = mount.socket() == null;
            if (standalone
                            && (!mount.port().line().electrical()
                                    || !mount.port().exposed()
                                    || mount.port().mate() != null)
                    || mount.port().line().mechanical()
                    || car.getContraption().isHiddenInPortal(mount.pos())) continue;
            if (!started) {
                started = true;
                pose.pushPose();
                translate(pose, car.toGlobalVector(Vec3.ZERO, partial).subtract(eye));
                rotateCar(pose, car, partial);
            }
            var dir = mount.outward(assembly);
            var port = mount.port();
            pose.pushPose();
            translate(
                    pose,
                    standalone
                            ? Vec3.atLowerCornerOf(mount.pos())
                            : mount.socket().origin(mount.pos(), dir));
            if (!LinkPreview.lid(pose, buffers, port, standalone, dir, partial, light)
                    && !standalone)
                CachedBuffers.block(state(port.line(), dir, port.exposed(), port.mate() != null))
                        .light(light)
                        .renderInto(pose, buffers.getBuffer(FlexibleLinkRenderer.METAL));
            pose.popPose();
        }
        if (started) pose.popPose();
        return started;
    }
}
