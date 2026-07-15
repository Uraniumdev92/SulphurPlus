package com.SulphurPlus;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class SulphurGrenadeItem extends Item {
    public SulphurGrenadeItem(Settings settings) {
        super(settings);
    }

    @Override
    public net.minecraft.util.TypedActionResult<ItemStack> use(World world, net.minecraft.entity.player.PlayerEntity user, net.minecraft.util.Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);
        
        world.playSound(null, user.getX(), user.getY(), user.getZ(), 
            net.minecraft.sound.SoundEvents.ENTITY_SNOWBALL_THROW, net.minecraft.sound.SoundCategory.NEUTRAL, 0.5F, 0.4F / (world.getRandom().nextFloat() * 0.4F + 0.8F));
        
        if (!world.isClient) {
            SulphurGrenadeEntity grenade = new SulphurGrenadeEntity(world, user);
            grenade.setItem(itemStack);
            grenade.setVelocity(user, user.getPitch(), user.getYaw(), 0.0F, 1.5F, 1.0F);
            world.spawnEntity(grenade);
        }

        user.incrementStat(net.minecraft.stat.Stats.USED.getOrCreateStat(this));
        if (!user.getAbilities().creativeMode) {
            itemStack.decrement(1);
        }

        return net.minecraft.util.TypedActionResult.success(itemStack, world.isClient());
    }

    public static class SulphurGrenadeEntity extends ThrownItemEntity {
        public SulphurGrenadeEntity(EntityType<? extends ThrownItemEntity> entityType, World world) {
            super(entityType, world);
        }

        public SulphurGrenadeEntity(World world, LivingEntity owner) {
            super(EntityType.SNOWBALL, owner, world);
        }

        @Override
        protected Item getDefaultItem() {
            return SulphurPlus.SULPHUR_GRENADE;
        }

        @Override
        protected void onCollision(HitResult hitResult) {
            super.onCollision(hitResult);
            if (!this.getWorld().isClient) {
                // "true" parametresini ekledik! 
                // Bu sayede patlama sadece blokları kırmayacak, her yeri ateşe verecek!
                this.getWorld().createExplosion(this, this.getX(), this.getY(), this.getZ(), 2.5F, true, World.ExplosionSourceType.MOB);
                this.discard();
            }
        }
    }
}