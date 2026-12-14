package net.frozenblock.skins3d.mixins;

import net.frozenblock.skins3d.Skins3D;
import net.frozenblock.skins3d.model.CustomPlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerModel.class)
public abstract class PlayerModelMixin {
    @Unique private ModelPart skins3d$face;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void skins3d$init(ModelPart root, boolean slim, CallbackInfo ci) {
        this.skins3d$face = root.getChild("head").getChild("face");
    }

    @Inject(method = "createMesh", at = @At("RETURN"), cancellable = true)
    private static void skins3d$mesh(CubeDeformation deformation, boolean slim,
            CallbackInfoReturnable<MeshDefinition> cir) {
        if (Skins3D.configRes1) {
            cir.setReturnValue(CustomPlayerModel.create(deformation, slim));
        }
    }

    @Inject(method = "setupAnim", at = @At("TAIL"))
    private void skins3d$animate(AvatarRenderState state, CallbackInfo ci) {
        if (this.skins3d$face != null) {
            this.skins3d$face.visible = Math.cos(state.ageInTicks / 5.0F + state.id) >= 0.95D;
        }
    }
}
