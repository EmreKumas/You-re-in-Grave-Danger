package net.b1n_ry.emrekumas.yigd.mixin;

import net.b1n_ry.emrekumas.yigd.controller.SingletonController;
import net.b1n_ry.emrekumas.yigd.model.DeathInfo;
import net.minecraft.server.MinecraftServer;
import net.minecraft.src.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;

@Mixin(EntityPlayer.class)
public class EntityPlayerMixin {
    @Redirect(method = "onDeath", at = @At(value = "INVOKE", target = "Lnet/minecraft/src/InventoryPlayer;dropAllItems()V"))
    private void onDeath(InventoryPlayer inventoryPlayer) {
        EntityPlayer player = inventoryPlayer.player;

        ItemStack[] mainInventory = inventoryPlayer.mainInventory;
        ItemStack[] armorInventory = inventoryPlayer.armorInventory;

        if (!hasAnyItem(mainInventory, armorInventory)) {
            return;
        }

        IPosition position = new PositionImpl(
                player.posX,
                player.posY,
                player.posZ
        );

        DeathInfo deathInfo = new DeathInfo(
                Arrays.copyOf(mainInventory, mainInventory.length),
                Arrays.copyOf(armorInventory, armorInventory.length),
                position,
                player,
                MinecraftServer.getServer().worldServerForDimension(player.dimension)
        );

        SingletonController.getGraveControllerInstance().generateGrave(deathInfo);
    }

    @Unique
    private static boolean hasAnyItem(ItemStack[] mainInventory, ItemStack[] armorInventory) {
        ArrayList<ItemStack> itemStacks = new ArrayList<>();
        Collections.addAll(itemStacks, mainInventory);
        Collections.addAll(itemStacks, armorInventory);

        return itemStacks.stream().anyMatch(Objects::nonNull);
    }
}
