package org.example.utils;

public class LoginUser {
    private String caseName;
    private String username;
    private String password;
    private String expectedPage;
    private String expectedError;

    public String getCaseName() {
        return caseName;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getExpectedPage() {
        return expectedPage;
    }

    public String getExpectedError() {
        return expectedError;
    }

    @Override
    public String toString() {
        return caseName;
    }
}
