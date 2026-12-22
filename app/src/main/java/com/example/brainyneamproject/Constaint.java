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

    // category table create karne ki query (categoryImage me drawable ka naam save hoga)
    public static final String CREATE_CATEGORY_TABLE =
            "CREATE TABLE IF NOT EXISTS category(categoryId INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "categoryName VARCHAR(20), categoryImage VARCHAR(100))";

    // subcategory table create karne ki query
    public static final String CREATE_SUBCATEGORY_TABLE =
            "CREATE TABLE IF NOT EXISTS subcategory(subcategoryId INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "categoryId INTEGER, subcategoryName VARCHAR(30), subcategoryImage VARCHAR(100))";

    // product table create karne ki query
    public static final String CREATE_PRODUCT_TABLE =
            "CREATE TABLE IF NOT EXISTS product(prodId INTEGER PRIMARY KEY, subId INTEGER, " +
                    "name VARCHAR(50), brand VARCHAR(30), image VARCHAR(100), prodDesc TEXT, " +
                    "originalPrice INTEGER, discountPrice INTEGER)";
}