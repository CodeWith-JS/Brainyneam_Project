package com.example.brainyneamproject;

public class Constaint
{
    public static final String DBNAME = "brainyneam.db";
    public static final String PREF = "pref";

    // SharedPreferences  keys
    public static final String USER_ID = "user_id";
    public static final String USER_NAME = "user_name";
    public static final String USER_EMAIL = "user_email";
    public static final String USER_CONTACT = "user_contact";
    public static final String USER_PASSWORD = "user_password";

    // user table create karne ki query
    public static final String CREATE_USER_TABLE =
            "CREATE TABLE IF NOT EXISTS user(userid INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name VARCHAR(50), email VARCHAR(30), contact VARCHAR(10), password VARCHAR(20))";
}
