package com.everest.itemstack.item;

import com.everest.itemstack.entity.RopeEntity;
import com.everest.itemstack.init.ItemStackEntities;
import net.minecraft.block.Block;
import net.minecraft.block.FenceBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class TightropeItem extends Item {
    private BlockPos firstPoint = null;

    public TightropeItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        BlockPos pos = context.getBlockPos();
        PlayerEntity player = context.getPlayer();

        Block block = world.getBlockState(pos).getBlock();

        if (!(block instanceof FenceBlock) || world.isClient) return ActionResult.PASS;

        if (firstPoint == null) {
            firstPoint = pos;

            if (player != null) {
                player.sendMessage(Text.of(pos.toShortString()));
            }
        } else {
            BlockPos secondPoint = pos;

            if (player != null) {
                player.sendMessage(Text.of("Tightrope points: " + firstPoint.toShortString() + " -> " + secondPoint.toShortString()));

                RopeEntity rope = new RopeEntity(ItemStackEntities.ROPE, world);

                rope.setPoints(firstPoint, secondPoint);

                rope.refreshPositionAfterTeleport(
                        firstPoint.getX() + 0.5,
                        firstPoint.getY() + 0.5,
                        firstPoint.getZ() + 0.5
                );

                world.spawnEntity(rope);
            }

            firstPoint = null;
        }
        return ActionResult.SUCCESS;
    }
}
