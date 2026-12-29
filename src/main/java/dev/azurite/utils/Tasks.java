package dev.azurite.utils;

import dev.azurite.framework.module.Module;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitTask;

/**
 * Copyright (c) 2026. Keano
 * Use or redistribution of source or file is
 * only permitted if given explicit permission.
 */
public class Tasks {

    public static BukkitTask execute(Module<?> module, Runnable runnable) {
        return Bukkit.getScheduler().runTask(module.getLoader(), runnable);
    }

    public static BukkitTask executeLater(Module<?> module, Runnable runnable, long delay) {
        return Bukkit.getScheduler().runTaskLater(module.getLoader(), runnable, delay);
    }

    public static BukkitTask executeTimer(Module<?> module, Runnable runnable, long period) {
        return Bukkit.getScheduler().runTaskTimer(module.getLoader(), runnable, 0L, period);
    }

    public static BukkitTask executeTimer(Module<?> module, Runnable runnable, long delay, long period) {
        return Bukkit.getScheduler().runTaskTimer(module.getLoader(), runnable, delay, period);
    }

    public static BukkitTask executeAsync(Module<?> module, Runnable runnable) {
        return Bukkit.getScheduler().runTaskAsynchronously(module.getLoader(), runnable);
    }

    public static BukkitTask executeLaterAsync(Module<?> module, Runnable runnable, long delay) {
        return Bukkit.getScheduler().runTaskLaterAsynchronously(module.getLoader(), runnable, delay);
    }

    public static BukkitTask executeTimerAsync(Module<?> module, Runnable runnable, long period) {
        return Bukkit.getScheduler().runTaskTimerAsynchronously(module.getLoader(), runnable, 0L, period);
    }

    public static BukkitTask executeTimerAsync(Module<?> module, Runnable runnable, long delay, long period) {
        return Bukkit.getScheduler().runTaskTimerAsynchronously(module.getLoader(), runnable, delay, period);
    }
}

