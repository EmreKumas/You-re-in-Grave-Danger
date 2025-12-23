package net.b1n_ry.emrekumas.yigd.controller;

import api.util.MiscUtils;
import net.b1n_ry.emrekumas.yigd.block.GraveBlock;
import net.b1n_ry.emrekumas.yigd.block.GraveTileEntity;
import net.b1n_ry.emrekumas.yigd.helper.PositionHelper;
import net.b1n_ry.emrekumas.yigd.model.DeathInfo;
import net.b1n_ry.emrekumas.yigd.model.ModConstant;
import net.b1n_ry.emrekumas.yigd.model.Position;
import net.b1n_ry.emrekumas.yigd.model.WorldBorder;
import net.minecraft.src.*;

import java.util.LinkedList;
import java.util.Queue;

import static net.b1n_ry.emrekumas.yigd.model.ModConstant.*;

public class GraveController {
    public void generateGrave(DeathInfo deathInfo) {
        IPosition position = shiftAndCoverVoid(deathInfo.position());
        Iterable<Position> positions = PositionHelper.iterateOutwards(position, 5, 5, 5);

        boolean gravePlaced;
        gravePlaced = tryPlacingGraveBlock(deathInfo, positions, false);

        if (!gravePlaced) {
            positions = PositionHelper.iterateOutwards(position, 5, 5, 5);
            tryPlacingGraveBlock(deathInfo, positions, true);
        }
    }

    private static IPosition shiftAndCoverVoid(IPosition position) {
        position = PositionHelper.add(position, 0, -1, 0);

        if (position.getY() <= WorldBorder.MIN_Y.getNum()) {
            return new PositionImpl(position.getX(), 2, position.getZ());
        }

        if (position.getY() >= WorldBorder.MAX_Y.getNum()) {
            return new PositionImpl(position.getX(), 254, position.getZ());
        }

        return position;
    }

    private static boolean tryPlacingGraveBlock(DeathInfo deathInfo, Iterable<Position> positions, boolean strict) {
        for (Position pos : positions) {
            if (!gravePlaceableAt(deathInfo.world(), pos, strict)) continue;

            if (placeGraveBlock(deathInfo, pos)) {
                return true;
            }
        }

        return false;
    }

    private static boolean gravePlaceableAt(World world, Position pos, boolean strict) {
        if (!WorldBorder.isInWorldBorder(pos)) {
            return false;
        }

        if (world.blockHasTileEntity(pos.x(), pos.y(), pos.z())) {
            return false;
        }

        int blockId = world.getBlockId(pos.x(), pos.y(), pos.z());

        if (!strict) {
            return PLACEABLE_BLOCKS.contains(blockId);
        }

        return !NON_REPLACEABLE_BLOCKS.contains(blockId);
    }

    private static boolean placeGraveBlock(DeathInfo deathInfo, Position pos) {
        World world = deathInfo.world();
        int facing = MiscUtils.convertPlacingEntityOrientationToBlockFacingReversed(deathInfo.player());

        boolean gravePlaced = world.setBlock(pos.x(), pos.y(), pos.z(), GraveBlock.BLOCK_ID, facing, 2);

        if (!gravePlaced) {
            return false;
        }

        placeUnderGraveBlock(world, pos);

        TileEntity blockTileEntity = world.getBlockTileEntity(pos.x(), pos.y(), pos.z());

        if (blockTileEntity instanceof GraveTileEntity graveTileEntity) {
            fillTileEntityData(graveTileEntity, deathInfo);
        }

        return true;
    }

    private static void placeUnderGraveBlock(World world, Position pos) {
        Position underGravePos = pos.add(0, -1, 0);
        int blockId = world.getBlockId(underGravePos.x(), underGravePos.y(), underGravePos.z());

        if (UNDER_GRAVE_PLACEABLE_BLOCKS.contains(blockId)) {
            Integer underGraveBlockId = ModConstant.UNDER_GRAVE_BLOCKS.get(world.provider.dimensionId);

            world.setBlock(underGravePos.x(), underGravePos.y(), underGravePos.z(), underGraveBlockId, 0, 2);
        }
    }

    private static void fillTileEntityData(GraveTileEntity te, DeathInfo deathInfo) {
        te.setMainInventory(deathInfo.mainInventory());
        te.setArmorInventory(deathInfo.armorInventory());
        te.setGraveOwner(deathInfo.player().getEntityName());
        te.setExperienceLevel(deathInfo.player().experienceLevel);
    }

    public static void retrieveItems(EntityPlayer player, GraveTileEntity graveTileEntity) {
        Queue<ItemStack> extraItems = new LinkedList<>();
        Queue<Integer> extraSlots = new LinkedList<>();

        ItemStack[] mainInventory = player.inventory.mainInventory;
        ItemStack[] graveMainInventory = graveTileEntity.getMainInventory();

        ItemStack[] armorInventory = player.inventory.armorInventory;
        ItemStack[] graveArmorInventory = graveTileEntity.getArmorInventory();

        moveGraveItemToPlayer(mainInventory, graveMainInventory, extraItems, true, extraSlots);
        moveGraveItemToPlayer(armorInventory, graveArmorInventory, extraItems, false, extraSlots);

        dealExtraItems(player, extraItems, extraSlots, mainInventory);

        player.addExperienceLevel(graveTileEntity.getExperienceLevel());
        player.onUpdate();
    }

    private static void moveGraveItemToPlayer(ItemStack[] inventory, ItemStack[] graveInventory, Queue<ItemStack> extraItems, boolean addToSlot, Queue<Integer> extraSlots) {
        for (int i = 0; i < inventory.length; i++) {
            if (inventory[i] == null && graveInventory[i] == null && addToSlot) {
                extraSlots.offer(i);
                continue;
            }

            if (graveInventory[i] == null) continue;
            if (inventory[i] != null) {
                extraItems.offer(inventory[i]);
            }

            inventory[i] = graveInventory[i];
        }
    }

    private static void dealExtraItems(EntityPlayer player, Queue<ItemStack> extraItems, Queue<Integer> extraSlots, ItemStack[] mainInventory) {
        while (!extraItems.isEmpty()) {
            ItemStack itemStack = extraItems.peek();

            if (!extraSlots.isEmpty()) {
                Integer slot = extraSlots.poll();
                mainInventory[slot] = itemStack;
                extraItems.poll();
            } else {
                break;
            }
        }

        while (!extraItems.isEmpty()) {
            player.dropPlayerItem(extraItems.poll());
        }
    }
}
