package com.everest.itemstack.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class RopeEntity extends Entity {
    private static final TrackedData<BlockPos> START =
            DataTracker.registerData(RopeEntity.class, TrackedDataHandlerRegistry.BLOCK_POS);

    private static final TrackedData<BlockPos> END =
            DataTracker.registerData(RopeEntity.class, TrackedDataHandlerRegistry.BLOCK_POS);

    public RopeEntity(EntityType<?> type, World world) {
        super(type, world);
    }

    public void setPoints(BlockPos start, BlockPos end) {
        this.dataTracker.set(START, start);
        this.dataTracker.set(END, end);
    }

    public BlockPos getStart() {
        return this.dataTracker.get(START);
    }

    public BlockPos getEnd() {
        return this.dataTracker.get(END);
    }

    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        builder.add(START, BlockPos.ORIGIN);
        builder.add(END, BlockPos.ORIGIN);
    }

    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) {
        if (nbt.contains("start")) {
            dataTracker.set(START, BlockPos.fromLong(nbt.getLong("start")));
        }

        if (nbt.contains("end")) {
            dataTracker.set(END, BlockPos.fromLong(nbt.getLong("end")));
        }
    }

    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {
        nbt.putLong("start", getStart().asLong());
        nbt.putLong("end", getEnd().asLong());
    }
}
