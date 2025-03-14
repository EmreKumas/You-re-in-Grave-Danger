package net.b1n_ry.emrekumas.yigd.mixin;

import net.minecraft.src.EntityPlayerMP;
import net.minecraft.src.InventoryPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(EntityPlayerMP.class)
public class EntityPlayerMpMixin {
    @Redirect(method = "onDeath", at = @At(value = "INVOKE", target = "Lnet/minecraft/src/InventoryPlayer;dropAllItems()V"))
    private void doNotDropItems(InventoryPlayer instance) {
    }
}
