package net.snobby55.swaggermod.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.snobby55.swaggermod.SwaggerMod;
import net.snobby55.swaggermod.block.ModBlocks;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SwaggerMod.MODID);


    public static final Supplier<CreativeModeTab> SWAGGER_ITEMS_TAB = CREATIVE_MODE_TAB.register( "swagger_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.RADIUM.get()))
                    .title(Component.translatable( "creativetab.swaggermod.swagger_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.RADIUM);
                        output.accept(ModItems.GLOGNUT);

                        output.accept(ModItems.WAND);

                    }).build());

    public static final Supplier<CreativeModeTab> SWAGGER_BLOCK_TAB = CREATIVE_MODE_TAB.register( "swagger_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.RADIUM_BLOCK.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(SwaggerMod.MODID, "swagger_items_tab"))
                    .title(Component.translatable( "creativetab.swaggermod.swagger_blocks"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.RADIUM_ORE);
                        output.accept(ModBlocks.RADIUM_BLOCK);
                        output.accept(ModBlocks.DEEPSLATE_RADIUM_ORE);
                        output.accept(ModBlocks.MAGIC_BLOCK);

                    }).build());

//[I][EGGS][SIT][SBT]

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }

}
