package cn.kycraft.kuayue.content.booking;

import io.micronaut.context.annotation.Context;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.eventbus.api.IEventBus;

/** Registers client entry points for the KuaYueOS desktop and its ticket programs. */
@Context
public class BookingUiModule {
    @Inject
    @Named("modEventBus")
    IEventBus modEventBus;

    @Inject net.minecraftforge.fml.ModContainer container;

    @PostConstruct
    public void init() {
        TicketOfficeComputer.register(modEventBus);
        ComputerHardware.register(modEventBus);
        net.minecraftforge.fml.ModLoadingContext.get().registerConfig(net.minecraftforge.fml.config.ModConfig.Type.CLIENT, ComputerSettings.SPEC, "kuayue-computer-client.toml");
        modEventBus.addListener(KynNetwork::register);
        KynServer.register();
        KynMailbox.register();
        if (FMLEnvironment.dist == Dist.CLIENT) {
            cn.kycraft.kuayue.content.booking.client.BookingClient.register(modEventBus);
        }
    }
}
