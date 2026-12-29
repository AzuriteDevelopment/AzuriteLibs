package dev.azurite.utils.json;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import lombok.Getter;
import lombok.Setter;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/**
 * Copyright (c) 2026. Keano
 * Use or redistribution of source or file is
 * only permitted if given explicit permission.
 */
@Getter
@Setter
public class AzuriteJsonFile implements AzuriteJson {

    private static final Gson GSON = new GsonBuilder()
            .serializeNulls()
            .setPrettyPrinting()
            .create();

    private File file;
    private AzuriteJsonObject main;

    public AzuriteJsonFile(File file) {
        this.file = file;
        this.load();
    }

    public void load() {
        try (FileReader fileReader = new FileReader(file)) {
            this.main = new AzuriteJsonObject(GSON.fromJson(fileReader, JsonObject.class));

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void save() {
        try {
            File parent = file.getParentFile();

            if (!parent.exists() && !parent.mkdirs()) {
                throw new IOException("Could not create directory: " + parent);
            }
            if (!file.exists() && !file.createNewFile()) {
                throw new RuntimeException("Could not create file " + file.getAbsolutePath());
            }
            try (FileWriter fileWriter = new FileWriter(file, true)) {
                GSON.toJson(main.toJsonObject(), fileWriter);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void delete() {
        if (file.exists() && !file.delete()) {
            throw new IllegalArgumentException("Failed to delete file: " + file.getAbsolutePath());
        }
    }

    @Override
    public String getString(String key) {
        return main.getString(key);
    }

    @Override
    public int getInt(String key) {
        return main.getInt(key);
    }

    @Override
    public double getDouble(String key) {
        return main.getDouble(key);
    }

    @Override
    public long getLong(String key) {
        return main.getLong(key);
    }

    @Override
    public boolean getBoolean(String key) {
        return main.getBoolean(key);
    }

    @Override
    public List<String> getStringList(String key) {
        return main.getStringList(key);
    }

    @Override
    public List<Integer> getIntList(String key) {
        return main.getIntList(key);
    }

    @Override
    public List<Boolean> getBooleanList(String key) {
        return main.getBooleanList(key);
    }

    @Override
    public JsonObject getJsonObject(String key) {
        return main.getJsonObject(key);
    }

    @Override
    public void setString(String key, String value) {
        main.setString(key, value);
    }

    @Override
    public void setInt(String key, int value) {
        main.setInt(key, value);
    }

    @Override
    public void setDouble(String key, double value) {
        main.setDouble(key, value);
    }

    @Override
    public void setLong(String key, long value) {
        main.setLong(key, value);
    }

    @Override
    public void setBoolean(String key, boolean value) {
        main.setBoolean(key, value);
    }

    @Override
    public void setStringList(String key, List<String> value) {
        main.setStringList(key, value);
    }

    @Override
    public void setIntList(String key, List<Integer> value) {
        main.setIntList(key, value);
    }

    @Override
    public void setBooleanList(String key, List<Boolean> value) {
        main.setBooleanList(key, value);
    }

    @Override
    public void setJsonObject(String key, JsonObject value) {
        main.setJsonObject(key, value);
    }
}
