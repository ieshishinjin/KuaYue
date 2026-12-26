package cn.kycraft.kuayue.content.booking;

import cn.kycraft.kuayue.KuaYue;
import cn.kycraft.kuayue.storage.UsbDrives;
import cn.kycraft.kuayue.storage.Workstation.Software;
import com.lowdragmc.lowdraglib2.gui.factory.PlayerUIMenuType;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.world.level.block.Block;

import java.util.List;
import java.util.UUID;

final class ComputerHardware {
    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, "kuayue");
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, "kuayue");
    private static final DeferredRegister<BlockEntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, "kuayue");
    static final RegistryObject<ServerRackBlock> RACK = BLOCKS.register("server_rack", ServerRackBlock::new);
    static final RegistryObject<Item> SERVER_DISC =
            ITEMS.register(
                    "dmis_server_disc",
                    () ->
                            new Item(new Item.Properties().stacksTo(1)) {
                                @Override
                                public boolean doesSneakBypassUse(
                                        ItemStack stack,
                                        LevelReader level,
                                        BlockPos pos,
                                        Player player) {
                                    return level.getBlockState(pos).is(RACK.get());
                                }
                            });
    static final RegistryObject<BlockEntityType<ServerRackBlock.Tile>> RACK_TILE =
            ENTITIES.register("server_rack",
                    () -> BlockEntityType.Builder.of(ServerRackBlock.Tile::new, RACK.get()).build(null));
    static final RegistryObject<PeripheralBlock> READER =
            BLOCKS.register("ic_card_reader", () -> new PeripheralBlock(true));
    static final RegistryObject<PeripheralBlock> PRINTER =
            BLOCKS.register("drawing_printer", () -> new PeripheralBlock(false));
    static final RegistryObject<UsbDriveItem> USB_DRIVE =
            ITEMS.register("usb_drive", UsbDriveItem::new);
    static final RegistryObject<BlockEntityType<OfficeDevice>> DEVICE =
            ENTITIES.register(
                    "office_device",
                    () ->
                            BlockEntityType.Builder.of(
                                            OfficeDevice::new,
                                            TicketOfficeComputer.BLOCK.get(),
                                            READER.get(),
                                            PRINTER.get())
                                    .build(null));

    private static ResourceLocation id(String path) {
        return new ResourceLocation("kuayue", path);
    }

    static void register(IEventBus bus) {
        KuaYue.reserveClaim("minecraft:block", id("ic_card_reader"));
        KuaYue.reserveClaim("minecraft:item", id("ic_card_reader"));
        KuaYue.reserveClaim("minecraft:block", id("drawing_printer"));
        KuaYue.reserveClaim("minecraft:item", id("drawing_printer"));
        KuaYue.reserveClaim("minecraft:block_entity_type", id("office_device"));
        KuaYue.reserveClaim("minecraft:item", id("usb_drive"));
        for (String type : List.of("block","block_entity_type","item"))
            KuaYue.reserveClaim("minecraft:" + type, id("server_rack"));
        KuaYue.reserveClaim("minecraft:item",id("dmis_server_disc"));
        ITEMS.register("server_rack", () -> new BlockItem(RACK.get(), new Item.Properties()));
        ITEMS.register("ic_card_reader", () -> new BlockItem(READER.get(), new Item.Properties()));
        ITEMS.register("drawing_printer", () -> new BlockItem(PRINTER.get(), new Item.Properties()));
        for (var program : Software.values()) {
            String floppyId = program.key() + "_floppy";
            KuaYue.reserveClaim("minecraft:item", id(floppyId));
            ITEMS.register(floppyId, () -> new Floppy(program));
        }
        BLOCKS.register(bus);
        ITEMS.register(bus);
        ENTITIES.register(bus);
        bus.addListener((BuildCreativeModeTabContentsEvent event) -> {
            if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
                ITEMS.getEntries().forEach(item -> event.accept(item.get()));
            }
        });
        bus.addListener(ComputerNetwork::register);
        PlayerUIMenuType.register(PrinterMenu.ID, p -> new PrinterMenu(null));
    }

    static final class Floppy extends Item {
        final Software program;

        Floppy(Software program) {
            super(new Properties().stacksTo(1));
            this.program = program;
        }

        @Override
        public InteractionResult useOn(UseOnContext context) {
            if (!(context.getLevel().getBlockEntity(context.getClickedPos()) instanceof OfficeDevice pc)
                    || !pc.computer()) return InteractionResult.PASS;
            if (context.getPlayer() instanceof ServerPlayer player) {
                ComputerNetwork.show(player, pc, "install", program.name());
            }
            return InteractionResult.sidedSuccess(context.getLevel().isClientSide);
        }
    }

    static final class UsbDriveItem extends Item implements UsbDrives.Carrier {
        UsbDriveItem() {
            super(new Properties().stacksTo(1));
        }

        @Override
        public InteractionResult useOn(UseOnContext context) {
            if (!(context.getLevel().getBlockEntity(context.getClickedPos()) instanceof OfficeDevice pc)
                    || !pc.computer()) return InteractionResult.PASS;
            if (context.getPlayer() instanceof ServerPlayer player) {
                pc.insertUsb(player, context.getItemInHand());
            }
            return InteractionResult.sidedSuccess(context.getLevel().isClientSide);
        }

        @Override
        public void appendHoverText(
                ItemStack stack, net.minecraft.world.level.Level context, List<Component> tooltip, TooltipFlag flag) {
            UUID id = UsbDrives.existingIdentity(stack);
            if (id == null) {
                tooltip.add(Component.literal("空 U 盘 · 插入电脑或联锁机初始化").withStyle(ChatFormatting.GRAY));
            } else {
                tooltip.add(
                        Component.literal("卷 ID: " + UsbDrives.shortId(id))
                                .withStyle(ChatFormatting.AQUA));
            }
        }
    }
}
