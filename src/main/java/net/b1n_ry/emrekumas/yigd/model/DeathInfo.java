package net.b1n_ry.emrekumas.yigd.model;

import net.minecraft.src.EntityPlayer;
import net.minecraft.src.IPosition;
import net.minecraft.src.ItemStack;
import net.minecraft.src.World;

public record DeathInfo(
        ItemStack[] mainInventory,
        ItemStack[] armorInventory,
        IPosition position,
        EntityPlayer player,
        World world
        ) {}
