package com.prehistoricsurvival.client.renderer;

import com.prehistoricsurvival.client.model.TriceratopsModel;
import com.prehistoricsurvival.entity.TriceratopsEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class TriceratopsRenderer extends DinoRenderer<TriceratopsEntity, TriceratopsModel> {
    public TriceratopsRenderer(EntityRendererProvider.Context context) {
        super(context, new TriceratopsModel(context.bakeLayer(TriceratopsModel.LAYER)),
                1.2f, "triceratops", new String[] {"forest", "earth", "stone"});
    }
}
