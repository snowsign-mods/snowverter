package net.snowsign.snowverter.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ZombieEntity.class)
public abstract class ZombieEntityMixin {
    @Shadow
    abstract public boolean infectVillager(ServerWorld world, VillagerEntity villager);

    @Inject(method = "onKilledOther", at=@At("HEAD"), cancellable = true)
    public void onKilledOther(ServerWorld world, LivingEntity other, DamageSource damageSource, CallbackInfoReturnable<Boolean> cir) {
        if (other instanceof VillagerEntity villagerEntity) {
            this.infectVillager(world, villagerEntity);
            cir.setReturnValue(false);
        }
    }
}
