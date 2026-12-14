package net.frozenblock.skins3d.mixins;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.SkinTextureDownloader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SkinTextureDownloader.class)
public abstract class SkinTextureDownloaderMixin {
    @Inject(method = "setNoAlpha", at = @At("HEAD"), cancellable = true)
    private static void skins3d$preserveSkinAlpha(NativeImage image,
            int x0, int y0, int x1, int y1, CallbackInfo ci) {
        if (x0 == 0 && y0 == 0) {
            ci.cancel();
        }
    }
}
