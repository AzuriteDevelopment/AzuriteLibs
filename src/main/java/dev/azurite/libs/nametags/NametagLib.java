package dev.azurite.libs.nametags;

import dev.azurite.AzuriteLibs;
import dev.azurite.framework.lib.ticking.TickingLib;
import dev.azurite.libs.nametags.adapter.NametagAdapter;
import dev.azurite.libs.nametags.listener.NametagListener;
import dev.azurite.libs.nametags.lunar.AzuriteLunar;
import dev.azurite.libs.nametags.runnable.NametagRunnable;
import dev.azurite.libs.nametags.settings.NametagSettings;
import lombok.Getter;
import org.bukkit.Bukkit;

/**
 * Copyright (c) 2026. Keano
 * Use or redistribution of source or file is
 * only permitted if given explicit permission.
 */
@Getter
public class NametagLib extends TickingLib<AzuriteLibs, Nametag, NametagSettings, NametagAdapter> {

    private final AzuriteLunar azuriteLunar;

    public NametagLib(AzuriteLibs loader) {
        super(loader, "azurite_nametag");
        this.azuriteLunar = Bukkit.getPluginManager().isPluginEnabled("Apollo-Bukkit") ? new AzuriteLunar() : null;
    }

    @Override
    public void enable(NametagSettings settings) {
        this.settings = settings;
        this.adapter = settings.getAdapter();
        this.loader.registerListener(new NametagListener(this));
        this.enableAndStartTicking(settings.getTickTime(), new NametagRunnable(this));
    }
}
