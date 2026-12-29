package dev.azurite.framework.module;

import dev.azurite.AzuriteLibs;
import dev.azurite.utils.yaml.AzuriteConfigFile;
import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Copyright (c) 2026. Keano
 * Use or redistribution of source or file is
 * only permitted if given explicit permission.
 */
@Getter
public abstract class ModuleLoader extends JavaPlugin {

    protected final AzuriteLibs azuriteLibs;
    protected final List<AzuriteConfigFile> configs;
    protected final List<Module<?>> modules;

    public ModuleLoader() {
        this.azuriteLibs = new AzuriteLibs(this);
        this.configs = new ArrayList<>();
        this.modules = new ArrayList<>();
    }

    public void registerConfigs(AzuriteConfigFile... configs) {
        this.configs.addAll(Arrays.asList(configs));
    }

    public void registerModules(Module<?>... modules) {
        this.modules.addAll(Arrays.asList(modules));
    }

    public void loadConfigs() {
        this.configs.forEach(AzuriteConfigFile::load);
    }

    public void saveConfigs() {
        this.configs.forEach(AzuriteConfigFile::save);
    }

    public void loadModules() {
        this.modules.forEach(Module::enable);
    }

    public void unloadModules() {
        this.modules.forEach(Module::disable);
    }
}
