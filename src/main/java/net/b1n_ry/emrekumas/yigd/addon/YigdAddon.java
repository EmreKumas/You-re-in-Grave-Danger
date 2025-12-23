package net.b1n_ry.emrekumas.yigd.addon;

import api.BTWAddon;
import net.b1n_ry.emrekumas.yigd.block.GraveBlock;
import net.b1n_ry.emrekumas.yigd.block.GraveTileEntity;
import net.b1n_ry.emrekumas.yigd.block.GraveTileEntityRenderer;
import net.minecraft.src.TileEntity;
import net.minecraft.src.TileEntityRenderer;

public class YigdAddon extends BTWAddon {

    public YigdAddon() {
        super();
    }

    @Override
    public void initialize() {
        GraveBlock.init();
        TileEntity.addMapping(GraveTileEntity.class, "grave");
        TileEntityRenderer.instance.addSpecialRendererForClass(GraveTileEntity.class, new GraveTileEntityRenderer());
    }
}
