package com.orca.grapplinghook;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.ThrownEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class HookEntity extends ThrownEntity {
    private boolean attached = false;
    private Vec3d attachPoint = null;
    private int attachedTicks = 0;
    private static final int MAX_ATTACHED_TIME = 40; // 2 seconds max pull time
    private static final double PULL_SPEED = 1.5;

    public HookEntity(EntityType<? extends ThrownEntity> entityType, World world) {
        super(entityType, world);
    }

    public HookEntity(EntityType<? extends ThrownEntity> entityType, World world, LivingEntity owner) {
        super(entityType, owner, world);
    }

    @Override
    protected void initDataTracker(net.minecraft.entity.data.DataTracker.Builder builder) {
        // No data to track
    }

    @Override
    protected void onBlockHit(BlockHitResult blockHitResult) {
        super.onBlockHit(blockHitResult);

        if (!this.getWorld().isClient && !attached) {
            attached = true;
            attachPoint = blockHitResult.getPos();
            this.setVelocity(Vec3d.ZERO);
            this.setPosition(attachPoint);

            this.getWorld().playSound(null, this.getX(), this.getY(), this.getZ(),
                SoundEvents.BLOCK_CHAIN_PLACE, SoundCategory.PLAYERS,
                1.0f, 1.0f);
        }
    }

    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        // Ignore entity hits, pass through
    }

    @Override
    public void tick() {
        super.tick();

        Entity owner = this.getOwner();
        if (owner == null || !owner.isAlive()) {
            this.discard();
            return;
        }

        // Discard if too far
        if (this.distanceTo(owner) > 100) {
            this.discard();
            return;
        }

        if (attached && attachPoint != null) {
            attachedTicks++;

            if (owner instanceof PlayerEntity player) {
                // Pull the player toward the attach point
                Vec3d toHook = attachPoint.subtract(player.getPos());
                double distance = toHook.length();

                if (distance < 2.0 || attachedTicks > MAX_ATTACHED_TIME) {
                    // Close enough or time's up, release
                    this.discard();
                    return;
                }

                // Pull player toward hook
                Vec3d pullDirection = toHook.normalize().multiply(PULL_SPEED);

                // Reduce fall damage by resetting fall distance
                player.fallDistance = 0;

                // Apply velocity to player
                player.setVelocity(pullDirection);
                player.velocityModified = true;
            }
        } else {
            // Not attached yet, check for timeout
            if (this.age > 60) { // 3 seconds to hit something
                this.discard();
            }
        }
    }

    public boolean isAttached() {
        return attached;
    }

    public Vec3d getAttachPoint() {
        return attachPoint;
    }

    @Override
    protected void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putBoolean("Attached", attached);
        if (attachPoint != null) {
            nbt.putDouble("AttachX", attachPoint.x);
            nbt.putDouble("AttachY", attachPoint.y);
            nbt.putDouble("AttachZ", attachPoint.z);
        }
    }

    @Override
    protected void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        attached = nbt.getBoolean("Attached");
        if (nbt.contains("AttachX")) {
            attachPoint = new Vec3d(
                nbt.getDouble("AttachX"),
                nbt.getDouble("AttachY"),
                nbt.getDouble("AttachZ")
            );
        }
    }
}
