package dev.azurite.utils;

import dev.azurite.utils.chatcolor.Replacer;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Copyright (c) 2026. Keano
 * Use or redistribution of source or file is
 * only permitted if given explicit permission.
 */
public class CC {

    public static final Replacer REPLACER = new Replacer();
    public static final String LINE = CC.t("&7&m--------------------------------");

    public static String t(String t) {
        return REPLACER.apply(t);
    }

    public static String[] t(String[] t) {
        for (int i = 0; i < t.length; i++) {
            t[i] = t(t[i]);
        }
        return t;
    }

    public static List<String> t(List<String> t) {
        return t.stream().map(REPLACER).collect(Collectors.toList());
    }
}
