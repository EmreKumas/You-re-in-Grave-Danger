package net.b1n_ry.emrekumas.yigd.block;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.src.Entity;
import net.minecraft.src.ModelBase;
import net.minecraft.src.ModelRenderer;

@Environment(EnvType.CLIENT)
public class GraveModel extends ModelBase {

    private final ModelRenderer baseLayer;
    private final ModelRenderer graveBase;
    private final ModelRenderer graveCore;
    private final ModelRenderer graveTop;

    public GraveModel() {
        this.textureWidth = 64;
        this.textureHeight = 64;

        baseLayer = new ModelRenderer(this, 0, 0);
        baseLayer.addBox(0, 0, 0, 16, 1, 16);
        baseLayer.setRotationPoint(-8, 0, -8);
        graveBase = new ModelRenderer(this, 0, 21);
        graveBase.addBox(2, 1, 10, 12, 2, 5);
        graveBase.setRotationPoint(-8, 0, -8);
        graveCore = new ModelRenderer(this, 0, 28);
        graveCore.addBox(3, 3, 11, 10, 12, 3);
        graveCore.setRotationPoint(-8, 0, -8);
        graveTop = new ModelRenderer(this, 0, 17);
        graveTop.addBox(4, 15, 11, 8, 1, 3);
        graveTop.setRotationPoint(-8, 0, -8);
    }

    @Override
    public void render(Entity entity, float f, float g, float h, float i, float j, float scale) {
        this.baseLayer.render(scale);
        this.graveBase.render(scale);
        this.graveCore.render(scale);
        this.graveTop.render(scale);
    }
}
