package com.example.project2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class LoginDatabase extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "logins.db"; //Name the database
    private static final int VERSION = 2;
    public LoginDatabase(Context context) { //Default Constructor
        super(context, DATABASE_NAME, null, VERSION);
    }

    private static final class LoginTable { // Name the database columns
        private static final String TABLE = "login";
        private static final String COL_USERNAME = "username";
        private static final String COL_PASSWORD = "password";
    }

    @Override
    public void onCreate(SQLiteDatabase db) { //On create method to handle the database
        db.execSQL("create table " + LoginTable.TABLE + " (" +
                LoginTable.COL_USERNAME + " text, " +
                LoginTable.COL_PASSWORD + " text)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion,
                          int newVersion) { // Method for updating the entire table
        db.execSQL("drop table if exists " + LoginTable.TABLE);
        onCreate(db);
    }

    public boolean checkLogins(String username, String password) { // Retrieve data from database when user logs in
        SQLiteDatabase db = getReadableDatabase();

        String sql = "select * from " + LoginTable.TABLE + " where username = ? and password = ?";
        Cursor cursor = db.rawQuery(sql, new String[] { username, password });
        if (cursor.moveToFirst()) {
            return true;
        }
        cursor.close();
        return false;
    }

    public long addLogin(String username, String password) { //Add a new login if the user is new
        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(LoginTable.COL_USERNAME, username);
        values.put(LoginTable.COL_PASSWORD, password);

        long loginId = db.insert(LoginTable.TABLE, null, values);
        return loginId;
    }
}
