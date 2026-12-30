package net.snobby55.swaggermod.item.custom;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.snobby55.swaggermod.block.ModBlocks;

import java.util.Map;

public class WandItem extends Item {
    private static final Map<Block, Block> WAND_MAP =
            Map.of(
                    Blocks.LIGHT_GRAY_WOOL, Blocks.IRON_BLOCK,
                    Blocks.YELLOW_WOOL, Blocks.GOLD_BLOCK,
                    Blocks.ORANGE_WOOL, Blocks.COPPER_BLOCK,
                    Blocks.LIGHT_BLUE_WOOL, Blocks.DIAMOND_BLOCK,
                    Blocks.BLUE_WOOL, Blocks.LAPIS_BLOCK,
                    Blocks.RED_WOOL, Blocks.REDSTONE_BLOCK,
                    Blocks.LIME_WOOL, Blocks.EMERALD_BLOCK,
                    Blocks.BLACK_WOOL, Blocks.COAL_BLOCK,
                    Blocks.PURPLE_WOOL, Blocks.AMETHYST_BLOCK,
                    Blocks.GREEN_WOOL, ModBlocks.RADIUM_BLOCK.get()

            );

    public WandItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Block clickedBlock = level.getBlockState(context.getClickedPos()).getBlock();

        if(WAND_MAP.containsKey(clickedBlock)) {
            if(!level.isClientSide()) {
                // ONLY ON SERVER!
                level.setBlockAndUpdate(context.getClickedPos(), WAND_MAP.get(clickedBlock).defaultBlockState());

                context.getItemInHand().hurtAndBreak(1, ((ServerLevel) level), context.getPlayer(),
                        item -> context.getPlayer().onEquippedItemBroken(item, EquipmentSlot.MAINHAND));

                level.playSound(null, context.getClickedPos(), SoundEvents.AMETHYST_BLOCK_STEP, SoundSource.BLOCKS);
            }
        }

        return InteractionResult.SUCCESS;
    }
}
