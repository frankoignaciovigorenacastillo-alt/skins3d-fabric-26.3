package net.frozenblock.skins3d.mixins;

import net.frozenblock.skins3d.Skins3D;
import net.frozenblock.skins3d.model.CustomPlayerModel;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.object.skull.SkullModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SkullModel.class)
public abstract class SkullModelMixin {
    @Inject(method = "createHumanoidHeadLayer", at = @At("RETURN"), cancellable = true)
    private static void skins3d$head(CallbackInfoReturnable<LayerDefinition> cir) {
        if (!Skins3D.configRes2) return;
        var mesh = SkullModel.createHeadModel();
        mesh.getRoot().getChild("head").addOrReplaceChild("hat",
                CustomPlayerModel.layering(1, CubeDeformation.NONE, 32, 0,
                        -4, -8, -4, 8, 8, 8),
                net.minecraft.client.model.geom.PartPose.ZERO);
        cir.setReturnValue(LayerDefinition.create(mesh, 64, 64));
    }
}
