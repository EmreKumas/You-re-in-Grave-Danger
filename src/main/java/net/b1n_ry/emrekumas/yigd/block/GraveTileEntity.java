package net.b1n_ry.emrekumas.yigd.block;

import net.minecraft.src.ItemStack;
import net.minecraft.src.NBTTagCompound;
import net.minecraft.src.NBTTagList;
import net.minecraft.src.TileEntity;

import static net.b1n_ry.emrekumas.yigd.model.ModConstant.ARMOR_INVENTORY_SIZE;
import static net.b1n_ry.emrekumas.yigd.model.ModConstant.MAIN_INVENTORY_SIZE;
import static net.b1n_ry.emrekumas.yigd.model.NbtConstant.*;

public class GraveTileEntity extends TileEntity {
    private ItemStack[] mainInventory;
    private ItemStack[] armorInventory;
    private String graveOwner;
    public int experienceLevel;

    @Override
    public void writeToNBT(NBTTagCompound tag) {
        super.writeToNBT(tag);

        NBTTagList mainInventory = createTagList(this.mainInventory);
        NBTTagList armorInventory = createTagList(this.armorInventory);

        tag.setTag(MAIN_INVENTORY.nbtValue, mainInventory);
        tag.setTag(ARMOR_INVENTORY.nbtValue, armorInventory);
        tag.setString(OWNER.nbtValue, graveOwner);
        tag.setInteger(EXPERIENCE_LEVEL.nbtValue, experienceLevel);
    }

    private static NBTTagList createTagList(ItemStack[] inventory) {
        NBTTagList tagList = new NBTTagList();

        for (int i = 0; i < inventory.length; i++) {
            ItemStack itemStack = inventory[i];

            if (itemStack == null) {
                continue;
            }

            NBTTagCompound tagCompound = new NBTTagCompound();
            tagCompound.setByte(SLOT.nbtValue, (byte) i);
            itemStack.writeToNBT(tagCompound);
            tagList.appendTag(tagCompound);
        }

        return tagList;
    }

    @Override
    public void readFromNBT(NBTTagCompound tag) {
        super.readFromNBT(tag);

        if (tag.hasKey(MAIN_INVENTORY.nbtValue)) {
            this.mainInventory = loadTagList(tag.getTagList(MAIN_INVENTORY.nbtValue), MAIN_INVENTORY_SIZE);
        }

        if (tag.hasKey(ARMOR_INVENTORY.nbtValue)) {
            this.armorInventory = loadTagList(tag.getTagList(ARMOR_INVENTORY.nbtValue), ARMOR_INVENTORY_SIZE);
        }

        if (tag.hasKey(OWNER.nbtValue)) {
            this.graveOwner = tag.getString(OWNER.nbtValue);
        }

        if (tag.hasKey(EXPERIENCE_LEVEL.nbtValue)) {
            this.experienceLevel = tag.getInteger(EXPERIENCE_LEVEL.nbtValue);
        }
    }

    private static ItemStack[] loadTagList(NBTTagList tagList, Integer size) {
        ItemStack[] itemStacks = new ItemStack[size];

        for (int i = 0; i < tagList.tagCount(); i++) {
            NBTTagCompound tagCompound = (NBTTagCompound) tagList.tagAt(i);
            int slot = tagCompound.getByte(SLOT.nbtValue) & 255;

            if (slot < size) {
                itemStacks[slot] = ItemStack.loadItemStackFromNBT(tagCompound);
            }
        }

        return itemStacks;
    }

    public ItemStack[] getMainInventory() {
        return mainInventory;
    }

    public void setMainInventory(ItemStack[] mainInventory) {
        this.mainInventory = mainInventory;
    }

    public ItemStack[] getArmorInventory() {
        return armorInventory;
    }

    public void setArmorInventory(ItemStack[] armorInventory) {
        this.armorInventory = armorInventory;
    }

    public String getGraveOwner() {
        return graveOwner;
    }

    public void setGraveOwner(String graveOwner) {
        this.graveOwner = graveOwner;
    }

    public int getExperienceLevel() {
        return experienceLevel;
    }

    public void setExperienceLevel(int experienceLevel) {
        this.experienceLevel = experienceLevel;
    }
}
