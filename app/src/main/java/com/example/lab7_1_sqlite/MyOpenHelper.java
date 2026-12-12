package com.example.lab7_1_sqlite;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class MyOpenHelper extends SQLiteOpenHelper {

    public static final String TABLE_NAME = "first_table";
    public static final String FIELD_NAME_1 = "first_field";
    public static final String FIELD_NAME_2 = "second_field";

    public MyOpenHelper(Context ct, String nm, SQLiteDatabase.CursorFactory cf, int vs) {
        super(ct, nm, cf, vs);
    }

    @Override
    public void onCreate(SQLiteDatabase DB) {
        Log.d("myLogs", "| Create | " + DB.toString());
        String query = "CREATE TABLE " + TABLE_NAME + " ("
                + "_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + FIELD_NAME_1 + " TEXT, "
                + FIELD_NAME_2 + " TEXT)";
        DB.execSQL(query);
    }

    @Override
    public void onUpgrade(SQLiteDatabase DB, int oldVersion, int newVersion) {
        Log.d("myLogs", "| Upgrade | " + DB.toString());
        DB.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(DB);
    }
}
