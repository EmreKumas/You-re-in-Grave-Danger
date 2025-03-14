package net.b1n_ry.emrekumas.yigd.mixin;

import net.minecraft.src.EntityLivingBase;
import net.minecraft.src.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(EntityLivingBase.class)
public abstract class EntityLivingBaseMixin {
    @Shadow
    protected abstract int getExperiencePoints(EntityPlayer par1EntityPlayer);

    @Redirect(method = "onDeathUpdate", at = @At(value = "INVOKE", target = "Lnet/minecraft/src/EntityLivingBase;getExperiencePoints(Lnet/minecraft/src/EntityPlayer;)I"))
    private int experienceToDrop(EntityLivingBase instance, EntityPlayer par1EntityPlayer) {
        if (instance instanceof EntityPlayer) {
            return 0;
        }

        return this.getExperiencePoints(par1EntityPlayer);
    }
}
