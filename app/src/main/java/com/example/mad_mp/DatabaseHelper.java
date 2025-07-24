package com.example.mad_mp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DatabaseHelper extends SQLiteOpenHelper {

    public final static String DATABASE_NAME = "users.db";
    public final static String TABLE_NAME = "userinfo";
    public final static String COL_1 = "UserName";
    public final static String COL_2 = "Email";
    public final static String COL_3 = "Mobile";
    public final static String COL_4 = "Password";
    public final static String COL_5 = "Gender";
    public final static String COL_6 = "Count";



    public DatabaseHelper(@Nullable Context context) {
        super(context,DATABASE_NAME,null,1);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        sqLiteDatabase.execSQL("CREATE TABLE "+ TABLE_NAME + " (UserName TEXT, Email TEXT, Mobile TEXT, Password TEXT, Gender TEXT, Count INTEGER)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS "+TABLE_NAME);
        onCreate(sqLiteDatabase);
    }

    public boolean insertData(String name, String email, String mobile,String password,String gender, int count) {
        SQLiteDatabase sqLiteDatabase = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_1, name);
        contentValues.put(COL_2, email);
        contentValues.put(COL_3, mobile);
        contentValues.put(COL_4, password);
        contentValues.put(COL_5, gender);
        contentValues.put(COL_6, count);
        long result = sqLiteDatabase.insert(TABLE_NAME, null, contentValues);
        if(result == -1) {
            return false;
        } else {
            return true;
        }
    }

    public boolean checkuser(String uname)
    {
        SQLiteDatabase sqLiteDatabase = this.getWritableDatabase();
        Cursor cursor=sqLiteDatabase.rawQuery( "Select * FROM "+TABLE_NAME +" WHERE "+COL_1+ " = ?", new String[] {uname});
        if (cursor.getCount() > 0)
            return true;
        else
            return false;
    }

    public boolean checkusernamepassword(String username,String password)
    {
        SQLiteDatabase sqLiteDatabase = this.getReadableDatabase();
        Cursor cursor=sqLiteDatabase.rawQuery("SELECT * FROM "+TABLE_NAME +" WHERE "+COL_1+ " = ? AND "+COL_4+ " = ? ", new String[] {username,password});
        if (cursor.getCount() > 0)
            return true;
        else
            return false;
    }

    public String ViewData(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor res = db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE " + COL_1 + " = ?", new String[]{username});

        StringBuilder result = new StringBuilder();

        if (res.moveToFirst()) {
            do {
                String name = res.getString(res.getColumnIndex(COL_1));
                String email = res.getString(res.getColumnIndex(COL_2));
                String mobile = res.getString(res.getColumnIndex(COL_3));
                String gender = res.getString(res.getColumnIndex(COL_5));
                int count = res.getInt(res.getColumnIndex(COL_6));



                result.append(name).append("\n");
                result.append(email).append("\n");
                result.append(mobile).append("\n");
                result.append(gender).append("\n");
                result.append(String.valueOf(count));

            } while (res.moveToNext());
        }
        res.close();
        return result.toString();
    }

    public void DeleteData(String username) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("delete from " + TABLE_NAME + " WHERE " + COL_1 + " = ?",new String[] {username});
    }

    public boolean updateData(String name, int count){
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM "+TABLE_NAME+" WHERE "+COL_1+" =?",new String[]{name});
        if(cursor!=null){
            ContentValues contentValues = new ContentValues();
            contentValues.put(COL_6,count);

            long res = db.update(TABLE_NAME,contentValues,COL_1+" =?",new String[]{name});
            if(res == -1)
                return false;
            else
                return true;
        }
        else {
            return false;
        }
    }
}
