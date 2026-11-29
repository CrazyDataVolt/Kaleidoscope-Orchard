package com.crazydatavolt.kaleidoscopeorchard.event;

import com.crazydatavolt.kaleidoscopeorchard.KaleidoscopeOrchard;
import com.crazydatavolt.kaleidoscopeorchard.block.RoundCakeBlock;
import com.crazydatavolt.kaleidoscopeorchard.compat.ponder.init.PonderCompat;
import com.crazydatavolt.kaleidoscopeorchard.config.CilentConfig;
import com.crazydatavolt.kaleidoscopeorchard.init.OrchardWoodType;
import com.crazydatavolt.kaleidoscopeorchard.register.BlockRegister;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.blockentity.SignRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RenderHighlightEvent;
import org.joml.Matrix4f;
import org.joml.Vector3f;

@EventBusSubscriber(modid = KaleidoscopeOrchard.MODID, value = Dist.CLIENT)
public class ClientEvent {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(PonderCompat::init);
    }

    @SubscribeEvent
    public static void onRenderBlockHighlight(RenderHighlightEvent.Block event) {
        if (!CilentConfig.CAKE_WITH_SPECIAL_OUTLINE.get()) return;

        Level level = Minecraft.getInstance().level;
        if (level == null) return;

        BlockPos pos = event.getTarget().getBlockPos();
        BlockState state = level.getBlockState(pos);
        if (!(state.getBlock() instanceof RoundCakeBlock)) return;

        int bites = state.getValue(RoundCakeBlock.BITES);
        Direction facing = state.getValue(RoundCakeBlock.FACING);

        event.setCanceled(true);
        renderPrism(event, pos, bites, facing);
    }

    private static final double HEIGHT = 7.0 / 16;

    // 8 个顶点（相对方块中心，x、z 偏移，已除以 16）
    private static final double[][] CORNERS = {
            { 7.244 / 16,  3.001 / 16},
            { 3.001 / 16,  7.244 / 16},
            {-3.001 / 16,  7.244 / 16},
            {-7.244 / 16,  3.001 / 16},
            {-7.244 / 16, -3.001 / 16},
            {-3.001 / 16, -7.244 / 16},
            { 3.001 / 16, -7.244 / 16},
            { 7.244 / 16, -3.001 / 16},
    };

    // 8 个边中点（内切圆半径 7.244 / 16）
// 边中点 j 是边 (j-1, j) 与边 (j, j+1) 的分界
    private static final double[][] MIDPOINTS = {
            { 7.244  / 16,  0},
            { 5.1225 / 16,  5.1225 / 16},
            { 0,  7.244  / 16},
            {-5.1225 / 16,  5.1225 / 16},
            {-7.244  / 16,  0},
            {-5.1225 / 16, -5.1225 / 16},
            { 0, -7.244  / 16},
            { 5.1225 / 16, -5.1225 / 16},
    };

    private static void renderPrism(RenderHighlightEvent.Block event, BlockPos pos,
                                    int bites, Direction facing) {
        PoseStack poseStack = event.getPoseStack();
        MultiBufferSource buffers = event.getMultiBufferSource();
        Vec3 cam = event.getCamera().getPosition();

        poseStack.pushPose();
        poseStack.translate(
                pos.getX() + 0.5 - cam.x,
                pos.getY() - cam.y,
                pos.getZ() + 0.5 - cam.z
        );

        Matrix4f mat = poseStack.last().pose();
        VertexConsumer vc = buffers.getBuffer(RenderType.lines());

        float yBottom = 0f;
        float yTop = (float) HEIGHT;
        float r = 0f, g = 0f, b = 0f, a = 1.0f;

        int F = switch (facing) {
            case EAST -> 0;
            case SOUTH -> 2;
            case WEST -> 4;
            case NORTH -> 6;
            default -> 2;
        };

        boolean[] missing = new boolean[8];
        for (int i = 1; i <= bites; i++) {
            missing[((F - i) % 8 + 8) % 8] = true;
        }

        // 1. 竖棱
        for (int i = 0; i < 8; i++) {
            if (missing[i]) continue;
            float x = (float) CORNERS[i][0];
            float z = (float) CORNERS[i][1];
            line(vc, mat, x, yBottom, z, x, yTop, z, r, g, b, a);
        }

        // 2. 水平边（半边归属一个楔形）
        for (int i = 0; i < 8; i++) {
            int j = (i + 1) % 8;
            float x1 = (float) CORNERS[i][0], z1 = (float) CORNERS[i][1];
            float x2 = (float) CORNERS[j][0], z2 = (float) CORNERS[j][1];
            float mx = (float) MIDPOINTS[j][0], mz = (float) MIDPOINTS[j][1];

            if (!missing[i]) {
                line(vc, mat, x1, yTop, z1, mx, yTop, mz, r, g, b, a);
                line(vc, mat, x1, yBottom, z1, mx, yBottom, mz, r, g, b, a);
            }
            if (!missing[j]) {
                line(vc, mat, mx, yTop, mz, x2, yTop, z2, r, g, b, a);
                line(vc, mat, mx, yBottom, mz, x2, yBottom, z2, r, g, b, a);
            }
        }

        // 3. 径向边界线：只有 bites > 0 才画，把缺失楔形夹在两条线之间
        if (bites > 0) {
            float cx = 0f, cz = 0f;

            // 中心垂线：起点端和终点端的径向线共用这条竖线
            if (bites != 4) line(vc, mat, cx, yBottom, cz, cx, yTop, cz, r, g, b, a);

            // 起点边界：边中点 F
            float mx1 = (float) MIDPOINTS[F][0], mz1 = (float) MIDPOINTS[F][1];
            line(vc, mat, cx, yTop, cz, mx1, yTop, mz1, r, g, b, a);
            line(vc, mat, cx, yBottom, cz, mx1, yBottom, mz1, r, g, b, a);
            line(vc, mat, mx1, yBottom, mz1, mx1, yTop, mz1, r, g, b, a);

            // 终点边界：边中点 (F - bites) mod 8
            int endIdx = ((F - bites) % 8 + 8) % 8;
            float mx2 = (float) MIDPOINTS[endIdx][0], mz2 = (float) MIDPOINTS[endIdx][1];
            line(vc, mat, cx, yTop, cz, mx2, yTop, mz2, r, g, b, a);
            line(vc, mat, cx, yBottom, cz, mx2, yBottom, mz2, r, g, b, a);
            line(vc, mat, mx2, yBottom, mz2, mx2, yTop, mz2, r, g, b, a);
        }

        poseStack.popPose();
    }

    private static void line(VertexConsumer vc, Matrix4f mat,
                             float x1, float y1, float z1,
                             float x2, float y2, float z2,
                             float r, float g, float b, float a) {
        Vector3f n = new Vector3f(x2 - x1, y2 - y1, z2 - z1).normalize();
        vc.addVertex(mat, x1, y1, z1).setColor(r, g, b, a).setNormal(n.x, n.y, n.z);
        vc.addVertex(mat, x2, y2, z2).setColor(r, g, b, a).setNormal(n.x, n.y, n.z);
    }
}
