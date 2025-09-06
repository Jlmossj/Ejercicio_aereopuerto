package com.example.ejercicio2;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class HobbyDbHelper extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "jobicat.db";
    public static final int DATABASE_VERSION = 1;

    public static final String TABLE_HOBBIES = "hobbies";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NOMBRE = "nombre";
    public static final String COLUMN_DIFICULTAD = "dificultad";

    private static final String SQL_CREATE_TABLE =
            "CREATE TABLE " + TABLE_HOBBIES + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_NOMBRE + " TEXT NOT NULL, " +
                    COLUMN_DIFICULTAD + " TEXT NOT NULL);";

    public HobbyDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQL_CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HOBBIES);
        onCreate(db);
    }
}

