package org.example.utils;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.List;

public final class UserDataReader {
    private static final String USERS_FILE = "testdata/users.json";
    private static final Gson GSON = new Gson();
    private static final Type LOGIN_USER_LIST_TYPE = new TypeToken<List<LoginUser>>() {
    }.getType();

    private UserDataReader() {
    }

    public static List<LoginUser> getValidUsers() {
        return getUsers("validUsers");
    }

    public static List<LoginUser> getInvalidUsers() {
        return getUsers("invalidUsers");
    }

    private static List<LoginUser> getUsers(String groupName) {
        JsonObject root = loadUsersFile();
        if (!root.has(groupName)) {
            throw new IllegalArgumentException("Missing user data group: " + groupName);
        }
        return GSON.fromJson(root.getAsJsonArray(groupName), LOGIN_USER_LIST_TYPE);
    }

    private static JsonObject loadUsersFile() {
        InputStream inputStream = UserDataReader.class.getClassLoader().getResourceAsStream(USERS_FILE);
        if (inputStream == null) {
            throw new IllegalArgumentException("Missing test data file: " + USERS_FILE);
        }

        try (InputStreamReader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8)) {
            return GSON.fromJson(reader, JsonObject.class);
        } catch (Exception e) {
            throw new IllegalStateException("Could not read test data file: " + USERS_FILE, e);
        }
    }
}
