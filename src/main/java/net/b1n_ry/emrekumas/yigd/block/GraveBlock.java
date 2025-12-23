package net.b1n_ry.emrekumas.yigd.block;

import api.util.MiscUtils;
import net.b1n_ry.emrekumas.yigd.controller.GraveController;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.b1n_ry.emrekumas.yigd.model.ModConstant;
import net.minecraft.src.*;

import java.util.List;

public class GraveBlock extends BlockContainer {

    public static final int BLOCK_ID = 2690;
    public static GraveBlock instance;

    public GraveBlock() {
        super(BLOCK_ID, Material.ground);
        this.setBlockUnbreakable();
        this.setResistance(6000000.0F);
        this.setStepSound(Block.soundGravelFootstep);
        this.setUnlocalizedName("grave");
        this.disableStats();
        this.setTextureName(ModConstant.MOD_ID + ":grave");
        addToItemList();
    }

    public static void init() {
        instance = new GraveBlock();
    }

    private static void addToItemList() {
        Item.itemsList[BLOCK_ID] = new ItemBlock(BLOCK_ID - 256)
                .setUnlocalizedName("grave")
                .hideFromEMI();
    }

    @Override
    public TileEntity createNewTileEntity(World world) {
        return new GraveTileEntity();
    }

    @Override
    public boolean onBlockActivated(World world, int x, int y, int z, EntityPlayer player, int iFacing, float fXClick, float fYClick, float fZClick) {
        if (world.isRemote) return false;

        TileEntity blockTileEntity = world.getBlockTileEntity(x, y, z);

        if (blockTileEntity instanceof GraveTileEntity graveTileEntity) {
            if (graveTileEntity.getMainInventory() != null) {
                GraveController.retrieveItems(player, graveTileEntity);
            }

            world.removeBlockTileEntity(x, y, z);
            world.setBlockToAir(x, y, z);

            return true;
        }

        return false;
    }

    @Override
    public void addCollisionBoxesToList(World world, int x, int y, int z, AxisAlignedBB aabb, List collisionList, Entity entity) {
        int facing = getFacing(world.getBlockMetadata(x, y, z));

        AxisAlignedBB.getAABBPool()
                .getAABB(0, 0, 0, 1, 0.2, 1)
                .offset(x, y, z)
                .addToListIfIntersects(aabb, collisionList);

        AxisAlignedBB graveStone = AxisAlignedBB.getAABBPool()
                .getAABB(0.2, 0, 0.7, 0.8, 1, 0.85);

        graveStone.rotateAroundYToFacing(facing);
        graveStone.offset(x, y, z);
        graveStone.addToListIfIntersects(aabb, collisionList);
    }

    @Override
    public boolean renderAsNormalBlock() {
        return false;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    @Environment(EnvType.CLIENT)
    public boolean renderBlock(RenderBlocks renderBlocks, int x, int y, int z) {
        return false;
    }

    @Override
    public int getRenderType() {
        return 11;
    }

    public static int getFacingDirection(int iMetadata) {
        return (iMetadata & -2) >> 1;
    }

    @Override
    public void onBlockPlacedBy(World world, int x, int y, int z, EntityLivingBase entityLiving, ItemStack itemStack) {
        int iFacing = MiscUtils.convertPlacingEntityOrientationToBlockFacingReversed(entityLiving);
        this.setFacing(world, x, y, z, iFacing);
    }

    @Override
    public int getFacing(int iMetadata) {
        return getFacingDirection(iMetadata);
    }

    @Override
    public int setFacing(int iMetadata, int iFacing) {
        return iMetadata & 1 | iFacing << 1;
    }
}
