package dev.azurite.utils.json;

import com.google.gson.JsonObject;

import java.util.List;

/**
 * Copyright (c) 2026. Keano
 * Use or redistribution of source or file is
 * only permitted if given explicit permission.
 */
public interface AzuriteJson {

    String getString(String key);

    int getInt(String key);

    double getDouble(String key);

    long getLong(String key);

    boolean getBoolean(String key);

    List<String> getStringList(String key);

    List<Integer> getIntList(String key);

    List<Boolean> getBooleanList(String key);

    JsonObject getJsonObject(String key);

    void setString(String key, String value);

    void setInt(String key, int value);

    void setDouble(String key, double value);

    void setLong(String key, long value);

    void setBoolean(String key, boolean value);

    void setStringList(String key, List<String> value);

    void setIntList(String key, List<Integer> value);

    void setBooleanList(String key, List<Boolean> value);

    void setJsonObject(String key, JsonObject value);
}
