package dev.azurite.utils.json;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.util.ArrayList;
import java.util.List;

/**
 * Copyright (c) 2026. Keano
 * Use or redistribution of source or file is
 * only permitted if given explicit permission.
 */
public class AzuriteJsonObject implements AzuriteJson {

    private final JsonObject jsonObject;

    public AzuriteJsonObject() {
        this.jsonObject = new JsonObject();
    }

    public AzuriteJsonObject(JsonObject jsonObject) {
        this.jsonObject = jsonObject;
    }

    @Override
    public String getString(String key) {
        return jsonObject.get(key).getAsString();
    }

    @Override
    public int getInt(String key) {
        return jsonObject.get(key).getAsInt();
    }

    @Override
    public double getDouble(String key) {
        return jsonObject.get(key).getAsDouble();
    }

    @Override
    public long getLong(String key) {
        return jsonObject.get(key).getAsLong();
    }

    @Override
    public boolean getBoolean(String key) {
        return jsonObject.get(key).getAsBoolean();
    }

    @Override
    public List<String> getStringList(String key) {
        JsonArray array = jsonObject.get(key).getAsJsonArray();
        List<String> list = new ArrayList<>();

        for (JsonElement jsonElement : array) {
            list.add(jsonElement.getAsString());
        }

        return list;
    }

    @Override
    public List<Integer> getIntList(String key) {
        JsonArray array = jsonObject.get(key).getAsJsonArray();
        List<Integer> list = new ArrayList<>();

        for (JsonElement jsonElement : array) {
            list.add(jsonElement.getAsInt());
        }

        return list;
    }

    @Override
    public List<Boolean> getBooleanList(String key) {
        JsonArray array = jsonObject.get(key).getAsJsonArray();
        List<Boolean> list = new ArrayList<>();

        for (JsonElement jsonElement : array) {
            list.add(jsonElement.getAsBoolean());
        }

        return list;
    }

    @Override
    public JsonObject getJsonObject(String key) {
        return jsonObject.getAsJsonObject(key);
    }

    @Override
    public void setString(String key, String value) {
        jsonObject.addProperty(key, value);
    }

    @Override
    public void setInt(String key, int value) {
        jsonObject.addProperty(key, value);
    }

    @Override
    public void setDouble(String key, double value) {
        jsonObject.addProperty(key, value);
    }

    @Override
    public void setLong(String key, long value) {
        jsonObject.addProperty(key, value);
    }

    @Override
    public void setBoolean(String key, boolean value) {
        jsonObject.addProperty(key, value);
    }

    @Override
    public void setStringList(String key, List<String> value) {
        JsonArray array = new JsonArray();

        for (String string : value) {
            array.add(string);
        }

        jsonObject.add(key, array);
    }

    @Override
    public void setIntList(String key, List<Integer> value) {
        JsonArray array = new JsonArray();

        for (Integer integer : value) {
            array.add(integer);
        }

        jsonObject.add(key, array);
    }

    @Override
    public void setBooleanList(String key, List<Boolean> value) {
        JsonArray array = new JsonArray();

        for (Boolean bool : value) {
            array.add(bool);
        }

        jsonObject.add(key, array);
    }

    @Override
    public void setJsonObject(String key, JsonObject value) {
        jsonObject.add(key, value);
    }

    public JsonObject toJsonObject() {
        return jsonObject;
    }
}
