package net.b1n_ry.emrekumas.yigd.model;

import net.minecraft.src.Block;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ModConstant {
    public static final String MOD_ID = "yigd";
    public static final Integer MAIN_INVENTORY_SIZE = 36;
    public static final Integer ARMOR_INVENTORY_SIZE = 4;
    public static final List<Integer> PLACEABLE_BLOCKS = List.of(
            0, // air
            8,9 // water
    );
    public static final List<Integer> UNDER_GRAVE_PLACEABLE_BLOCKS = List.of(
            0, // air
            8,9, // water
            10,11 // lava
    );
    public static final List<Integer> NON_REPLACEABLE_BLOCKS = List.of(
            7 // bedrock
    );
    public static final Map<Integer, Integer> UNDER_GRAVE_BLOCKS = new HashMap<>(){{
        put(0, Block.dirt.blockID); // OVERWORLD
        put(-1, Block.slowSand.blockID); // NETHER
        put(1, Block.whiteStone.blockID); // END
    }};
}
