package net.frozenblock.skins3d.model;

import net.frozenblock.skins3d.Skins3D;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.model.geom.PartPose;

public final class CustomPlayerModel {
    private CustomPlayerModel() {}

    public static MeshDefinition create(CubeDeformation d, boolean slim) {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition head = root.addOrReplaceChild("head",
                CubeListBuilder.create().texOffs(0, 0).addBox(-4, -8, -4, 8, 8, 8, d),
                PartPose.ZERO);
        head.addOrReplaceChild("face",
                layering(1, d, 24, 0, -4, -8, -4.05F, 8, 8, 0),
                PartPose.ZERO);
        root.addOrReplaceChild("hat", layering(2, d, 32, 0, -4, -8, -4, 8, 8, 8), PartPose.ZERO);
        root.addOrReplaceChild("body",
                CubeListBuilder.create().texOffs(16, 16).addBox(-4, 0, -2, 8, 12, 4, d),
                PartPose.ZERO);
        root.addOrReplaceChild("right_arm",
                CubeListBuilder.create().texOffs(40, 16).addBox(slim ? -2 : -3, -2, -2, slim ? 3 : 4, 12, 4, d),
                PartPose.offset(-5, slim ? 2.5F : 2, 0));
        root.addOrReplaceChild("left_arm",
                CubeListBuilder.create().texOffs(32, 48).addBox(-1, -2, -2, slim ? 3 : 4, 12, 4, d),
                PartPose.offset(5, slim ? 2.5F : 2, 0));
        root.addOrReplaceChild("right_leg",
                CubeListBuilder.create().texOffs(0, 16).addBox(-2, 0, -2, 4, 12, 4, d),
                PartPose.offset(-1.9F, 12, 0));
        root.addOrReplaceChild("left_leg",
                CubeListBuilder.create().texOffs(16, 48).addBox(-2, 0, -2, 4, 12, 4, d),
                PartPose.offset(1.9F, 12, 0));

        root.addOrReplaceChild("right_sleeve",
                layering(1, d, 40, 32, slim ? -2 : -3, -2, -2, slim ? 3 : 4, 12, 4),
                PartPose.offset(-5, slim ? 2.5F : 2, 0));
        root.addOrReplaceChild("left_sleeve",
                layering(1, d, 48, 48, -1, -2, -2, slim ? 3 : 4, 12, 4),
                PartPose.offset(5, slim ? 2.5F : 2, 0));
        root.addOrReplaceChild("right_pants",
                layering(1, d, 0, 32, -2, 0, -2, 4, 12, 4),
                PartPose.offset(-1.9F, 12, 0));
        root.addOrReplaceChild("left_pants",
                layering(1, d, 0, 48, -2, 0, -2, 4, 12, 4),
                PartPose.offset(1.9F, 12, 0));
        root.addOrReplaceChild("jacket",
                layering(1, d, 16, 32, -4, 0, -2, 8, 12, 4),
                PartPose.ZERO);
        root.addOrReplaceChild("ear",
                CubeListBuilder.create().texOffs(24, 0).addBox(-3, -6, -1, 6, 6, 1, d),
                PartPose.ZERO);
        root.addOrReplaceChild("cloak",
                CubeListBuilder.create().texOffs(0, 0).addBox(-5, 0, -1, 10, 16, 1, d),
                PartPose.ZERO);
        return mesh;
    }

    public static CubeListBuilder layering(int amount, CubeDeformation d, int u, int v,
            float x, float y, float z, float w, float h, float depth) {
        CubeListBuilder builder = CubeListBuilder.create();
        int count = Math.max(1, amount * Skins3D.configRes3);
        for (int i = count; i > 0; i--) {
            float grow = ((float) i / 100.0F) * (25.0F / count);
            builder.texOffs(u, v).addBox(x, y, z, w, h, depth, d.extend(grow));
        }
        return builder;
    }
}
