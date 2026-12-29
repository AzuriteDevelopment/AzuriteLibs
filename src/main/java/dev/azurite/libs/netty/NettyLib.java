package dev.azurite.libs.netty;

import dev.azurite.AzuriteLibs;
import dev.azurite.framework.lib.Lib;
import dev.azurite.libs.netty.injectors.ModernNetty;
import dev.azurite.libs.netty.listener.NettyListener;
import dev.azurite.utils.nms.NMSUtils;
import org.bukkit.entity.Player;

/**
 * Copyright (c) 2026. Keano
 * Use or redistribution of source or file is
 * only permitted if given explicit permission.
 */
public class NettyLib extends Lib<AzuriteLibs> {

    private final Netty netty;

    public NettyLib(AzuriteLibs loader) {
        super(loader);
        this.netty = new ModernNetty();
    }

    public void tryInjectListener(Player player, NettyListener listener, String name, boolean overwrite) {
        Object channel = NMSUtils.getChannel(player);

        if (channel != null) {
            netty.inject(player, listener, name, channel, overwrite);
        }
    }
}
