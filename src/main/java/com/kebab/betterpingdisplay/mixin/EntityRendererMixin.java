package com.kebab.betterpingdisplay.mixin;

import com.kebab.betterpingdisplay.util.PingUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin {
    @Inject(method = "extractRenderState", at = @At("RETURN"))
    private void betterpingdisplay$appendPing(Entity entity,
                                              EntityRenderState renderState,
                                              float partialTick,
                                              CallbackInfo ci) {
        if (!(entity instanceof AbstractClientPlayer player) || renderState == null) {
            return;
        }

        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.getConnection() == null) {
            return;
        }

        PlayerInfo playerInfo = minecraft.getConnection().getPlayerInfo(player.getUUID());
        Component displayName = renderState.nameTag;
        if (playerInfo != null && displayName != null) {
            renderState.nameTag = PingUtil.appendPing(displayName, playerInfo.getLatency());
        }
    }
}
