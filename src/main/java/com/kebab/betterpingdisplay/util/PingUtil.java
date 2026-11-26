package com.kebab.betterpingdisplay.util;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public final class PingUtil {
    private PingUtil() {}

    public static Component appendPing(Component originalName, int ping) {
        ChatFormatting pingColor = ping < 80
                ? ChatFormatting.GREEN
                : ping <= 150 ? ChatFormatting.YELLOW : ChatFormatting.RED;

        MutableComponent result = originalName.copy();
        result.append(Component.literal(" | ").withStyle(ChatFormatting.WHITE));
        result.append(Component.literal(ping + "ms").withStyle(pingColor));
        return result;
    }
}
