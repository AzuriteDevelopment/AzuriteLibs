package dev.azurite.utils;

import dev.azurite.framework.module.Module;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Copyright (c) 2026. Keano
 * Use or redistribution of source or file is
 * only permitted if given explicit permission.
 */
public class Cooldown {

    private final Map<UUID, Long> cooldowns;

    public Cooldown(Module<?> module) {
        this.cooldowns = new HashMap<>();
        Tasks.executeTimer(module, () -> cooldowns.values().removeIf(time -> System.currentTimeMillis() > time), (20 * 60) * 5);
    }

    public String getCooldownFormatted(UUID uuid) {
        return Formatter.formatDuration(getCooldown(uuid));
    }

    public long getCooldown(UUID uuid) {
        return hasCooldown(uuid) ? cooldowns.get(uuid) - System.currentTimeMillis() : -1L;
    }

    public void addCooldown(UUID uuid, long time) {
        cooldowns.put(uuid, System.currentTimeMillis() + time);
    }

    public void addCooldownSeconds(UUID uuid, int seconds) {
        cooldowns.put(uuid, System.currentTimeMillis() + (seconds * 1000L));
    }

    public void removeCooldown(UUID uuid) {
        cooldowns.remove(uuid);
    }

    public boolean hasCooldown(UUID uuid) {
        return cooldowns.containsKey(uuid) && System.currentTimeMillis() < cooldowns.get(uuid);
    }
}
