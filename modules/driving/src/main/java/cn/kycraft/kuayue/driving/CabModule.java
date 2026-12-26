package cn.kycraft.kuayue.driving;

import cn.kycraft.lattice.create.registration.train.CarriageSystemReg;
import com.simibubi.create.api.behaviour.movement.MovementBehaviour;

import cn.kycraft.lattice.create.content.train.device.*;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.registries.*;
import net.minecraft.world.level.block.Block;

import java.util.List;

public final class CabModule {
    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, "kuayue");
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, "kuayue");
    private static final DeferredRegister<BlockEntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, "kuayue");
    public static final RegistryObject<CabBlock> CAB =
            CabBlock.LAYOUT.block(BLOCKS,
                    "internal_combustion_drive_controller",
                    layout -> new CabBlock(BlockBehaviour.Properties.of().strength(2).noOcclusion()));
    public static final RegistryObject<BlockItem> CAB_ITEM = ITEMS.register("internal_combustion_drive_controller", () -> new BlockItem(CAB.get(), new Item.Properties()));
    public static final RegistryObject<BlockEntityType<CabBlockEntity>> CAB_ENTITY =
                    ENTITIES.register(
                            "internal_combustion_drive_controller",
                            () ->
                                    BlockEntityType.Builder.of(CabBlockEntity::new, CAB.get())
                                            .build(null));
    public static final RegistryObject<DriverSeatBlock> SEAT =
            BLOCKS.register(
                    "double_driver_seat",
                    () ->
                            new DriverSeatBlock(
                                    BlockBehaviour.Properties.of().strength(2).noOcclusion()));
    public static final RegistryObject<BlockItem> SEAT_ITEM = ITEMS.register("double_driver_seat", () -> new BlockItem(SEAT.get(), new Item.Properties()));
    public static final RegistryObject<BlockEntityType<DriverSeatBlockEntity>> SEAT_ENTITY =
                    ENTITIES.register(
                            "double_driver_seat",
                            () ->
                                    BlockEntityType.Builder.of(
                                                    DriverSeatBlockEntity::new, SEAT.get())
                                            .build(null));
    private static final DeferredRegister<EntityType<?>> RIDERS =
            DeferredRegister.create(Registries.ENTITY_TYPE, "kuayue");
    public static final RegistryObject<EntityType<DriverSeatEntity>> SEAT_RIDER =
            RIDERS.register(
                    "driver_seat",
                    () ->
                            EntityType.Builder.<DriverSeatEntity>of(
                                            DriverSeatEntity::new, MobCategory.MISC)
                                    .sized(.25f, .35f)
                                    .clientTrackingRange(10)
                                    .build("kuayue:driver_seat"));
    public static final CarriageSystemReg<CabDevice> DEVICE =
            CarriageSystemReg.create(new ResourceLocation("kuayue:driving_cabs"), CabDevice::new);

    public static void register(IEventBus bus) {
        for (var key : List.of("internal_combustion_drive_controller", "double_driver_seat")) {
            var id = new ResourceLocation("kuayue", key);
            cn.kycraft.kuayue.KuaYue.reserveClaim("minecraft:block", id);
            cn.kycraft.kuayue.KuaYue.reserveClaim("minecraft:item", id);
            cn.kycraft.kuayue.KuaYue.reserveClaim("minecraft:block_entity_type", id);
        }
        cn.kycraft.kuayue.KuaYue.reserveClaim(
                "minecraft:entity_type",
                new ResourceLocation("kuayue", "driver_seat"));
        MonitorModule.register(bus);
        BLOCKS.register(bus);
        ITEMS.register(bus);
        ENTITIES.register(bus);
        RIDERS.register(bus);
        bus.addListener(CabPackets::register);
        bus.addListener(EquipmentPackets::register);
        bus.addListener(
                (BuildCreativeModeTabContentsEvent e) -> {
                    if (e.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
                        e.accept(CAB_ITEM);
                        e.accept(SEAT_ITEM);
                    }
                });
        bus.addListener(
                (FMLCommonSetupEvent e) ->
                        e.enqueueWork(
                                () -> {
                                    MountedCabDevices.TYPE.register(false);
                                    DEVICE.register(true);
                                    MovementBehaviour.REGISTRY.register(
                                            CAB.get(), new CabMovement());
                                    com.simibubi.create.api.behaviour.interaction.MovingInteractionBehaviour.REGISTRY
                                            .register(CAB.get(), new EquipmentInteraction());
                                    MovementBehaviour.REGISTRY.register(
                                            SEAT.get(), new DriverSeatMovement());
                                    CabMenu.register();
                                    EquipmentMenu.register();
                                    cn.kycraft.kuayue.driving.workspace.LkjWorkspaceMenu.register();
                                }));
        MinecraftForge.EVENT_BUS.addListener(CommissioningCommands::register);
        MinecraftForge.EVENT_BUS.addListener(EquipmentMenu::tick);
        MinecraftForge.EVENT_BUS.addListener(LkjMaintenance::tickAll);
        MinecraftForge.EVENT_BUS.addListener(LkjMaintenance::stopped);
        MinecraftForge.EVENT_BUS.addListener(cn.kycraft.kuayue.driving.workspace.LkjWorkspaceMenu::tick);
        MinecraftForge.EVENT_BUS.addListener(cn.kycraft.kuayue.driving.workspace.LkjWorkspaceMenu::stopped);
        MinecraftForge.EVENT_BUS.addListener(CabMenu::tick);
        MinecraftForge.EVENT_BUS.addListener(CabMenu::closed);
    }
}
