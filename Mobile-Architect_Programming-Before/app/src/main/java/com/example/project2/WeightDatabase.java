package com.example.project2;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.Toast;

import java.time.LocalDate;

public class WeightDatabase extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "weights.db";
    private static final int VERSION = 2;
    public WeightDatabase(Context context) {
        super(context, DATABASE_NAME, null, VERSION);
    }

    private static final class WeightTable {
        private static final String TABLE = "weight";
        private static final String COL_Weight = "weight";
        private static final String COL_Date = "date";
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("create table " + WeightTable.TABLE + " (" +
                WeightTable.COL_Weight + " text, "+ WeightTable.COL_Date + " text)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion,
                          int newVersion) {
        db.execSQL("drop table if exists " + WeightTable.TABLE);
        onCreate(db);
    }

    public Cursor recieveWeights() {
        return this.getReadableDatabase().rawQuery("SELECT * FROM weight", null);

    }

    public long addWeight(int weight, LocalDate date) {
        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(WeightTable.COL_Weight, weight);
        values.put(WeightTable.COL_Date, String.valueOf(date));

        long weightID = db.insert(WeightTable.TABLE, null, values);
        return weightID;
    }

    public void deleteWeight(String weightValue) {
        SQLiteDatabase db = this.getWritableDatabase();
        // This deletes the row where the weight matches what was clicked
        db.delete(WeightTable.TABLE, WeightTable.COL_Weight + "=?", new String[]{weightValue});
        db.close();
    }

    public void updateWeight(String oldWeight, String newWeight) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(WeightTable.COL_Weight, newWeight);

        // This updates rows where the weight matches the old value
        db.update(WeightTable.TABLE, values, WeightTable.COL_Weight + "=?", new String[]{oldWeight});
        db.close();
    }
}