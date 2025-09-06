package net.b1n_ry.emrekumas.yigd.model;

public enum NbtConstant {
    MAIN_INVENTORY("MainInventory"),
    ARMOR_INVENTORY("ArmorInventory"),
    OWNER("Owner"),
    EXPERIENCE_LEVEL("ExperienceLevel"),
    SLOT("Slot"),
    ;

    public final String nbtValue;

    NbtConstant(String nbtValue) {
        this.nbtValue = nbtValue;
    }
}
