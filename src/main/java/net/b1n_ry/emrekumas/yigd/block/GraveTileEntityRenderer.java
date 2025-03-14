package net.b1n_ry.emrekumas.yigd.block;

import net.b1n_ry.emrekumas.yigd.model.ModConstant;
import net.minecraft.src.ResourceLocation;
import net.minecraft.src.TileEntity;
import net.minecraft.src.TileEntitySpecialRenderer;
import org.lwjgl.opengl.GL11;

public class GraveTileEntityRenderer extends TileEntitySpecialRenderer {

    private static final ResourceLocation texture = new ResourceLocation(ModConstant.MOD_ID, "textures/blocks/grave.png");

    private final GraveModel graveModel;

    public GraveTileEntityRenderer() {
        this.graveModel = new GraveModel();
    }

    @Override
    public void renderTileEntityAt(TileEntity tileEntity, double x, double y, double z, float g) {
        int metadata = tileEntity.worldObj.getBlockMetadata(tileEntity.xCoord, tileEntity.yCoord, tileEntity.zCoord);
        int facing = GraveBlock.getFacingDirection(metadata);

        GL11.glPushMatrix();
        GL11.glTranslated(x + .5f, y, z + .5f);
        GL11.glScalef(1.0F, 1.0F, 1.0F);

        int yaw = convertFacingToYaw(facing);
        GL11.glRotatef(yaw, 0, 1, 0);

        this.bindTexture(texture);

        this.graveModel.render(null, 0, 0, 0, 0, 0, 0.0625F);

        GL11.glPopMatrix();
    }

    private int convertFacingToYaw(int facing) {
        return switch (facing) {
            case 3 -> 180;
            case 4 -> 90;
            case 5 -> 270;
            default -> 0;
        };
    }
}
