package net.sarria.kayflife;

import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.sarria.kayflife.item.ModItems;
import org.slf4j.Logger;

@Mod(Kayflife.MOD_ID)
public class Kayflife
{
    public static final String MOD_ID = "kayflife";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Kayflife()
    {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.register(modEventBus);

        modEventBus.addListener(this::setup);
        modEventBus.addListener(this::enqueueIMC);
        modEventBus.addListener(this::processIMC);
        modEventBus.addListener(this::processClient);

        MinecraftForge.EVENT_BUS.register(this);
    }

    private void setup(final FMLCommonSetupEvent event) {
    }

    private void enqueueIMC(final FMLCommonSetupEvent event) {
        
    }

    private void processIMC(final FMLCommonSetupEvent event) {
        
    }

    private void processClient(final FMLCommonSetupEvent event) {
    }

    private void commonSetup(final FMLCommonSetupEvent event)
        {

        }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {

        }
    }
}
