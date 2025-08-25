package com.codeleven.joomerchant.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import com.codeleven.joomerchant.Model.url_model;

import java.util.ArrayList;

public class Databasesql extends SQLiteOpenHelper {


    private static final String DATABASE_NAME = "JOODatabase";

    private static final String TABLE_MESSAGE = "baseurl";
    //    private static final String TABLE_MESS = "mes";
    private static final String TABLE_USER = "urldetail";

    private static final String KEY_ID  = "id";


    private static final String URL_BASE = "url_base";
    private static final String USERNAME = "username";
    private static final String PASSWORD = "password";




    public Databasesql(Context context, String name, SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {


        String CREATE_TABLE_BASEURL = "CREATE TABLE " + TABLE_USER +
                "("  + KEY_ID + " INTEGER PRIMARY KEY," + URL_BASE + " TEXT," + USERNAME + " TEXT," + PASSWORD + " TEXT"+ ")";


        db.execSQL(CREATE_TABLE_BASEURL);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
//        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MESSAGE);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER);
//        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MESS);
        onCreate(db);
    }


    public void insertUrldetails(url_model userDetails){
        Log.d("Insert table: ", "Inserting ..");
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(URL_BASE,userDetails.getBaseurl());
        values.put(USERNAME,userDetails.getUsername());
        values.put(PASSWORD,userDetails.getPassword());
        db.insert(TABLE_USER,null,values);
        db.close();

    }

    public boolean insertData(String id, String url, String fontsize) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(KEY_ID,id);
        contentValues.put(URL_BASE,url);
        contentValues.put(USERNAME,fontsize);
        contentValues.put(PASSWORD,fontsize);

        long result = db.insert(TABLE_USER,null ,contentValues);
        if(result == -1)
            return false;
        else
            return true;
    }

    public Cursor getAllData() {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor res = db.rawQuery("select * from "+TABLE_USER,null);
        return res;
    }

    public boolean updateData(String id, String url, String fontsize) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(KEY_ID,id);
        contentValues.put(URL_BASE,url);
        contentValues.put(USERNAME,fontsize);
        db.update(TABLE_USER, contentValues, "ID = ?",new String[] { id });
        return true;
    }



    public ArrayList<url_model> geturlll() {
        ArrayList<url_model> contactList = new ArrayList<url_model>();
        // Select All Query
        String selectQuery = "SELECT  * FROM " + TABLE_USER;

        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        // looping through all rows and adding to list
        if (cursor.moveToFirst()) {
            do {
                url_model contact = new url_model();

                contact.setId(cursor.getInt(0));
                contact.setBaseurl(cursor.getString(1));
                contact.setUsername(cursor.getString(2));
                contact.setPassword(cursor.getString(3));
                // Adding contact to list
                contactList.add(contact);
            } while (cursor.moveToNext());
        }

        // return contact list
        return contactList;
    }


    public int updateContact(url_model contact) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(URL_BASE, contact.getBaseurl());
        values.put(USERNAME, contact.getUsername());

        // updating row
        return db.update(TABLE_USER, values, KEY_ID + " = ?",
                new String[] { String.valueOf(contact.getId()) });
    }



    public void deleteContact(int id){
        String deleteContactQuery = "DELETE FROM " + TABLE_USER + " WHERE ( ID = " + id + " ) ) ";
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery(deleteContactQuery,null);
        cursor.close();
        db.close();
        return;
    }



    public Integer deleteData (String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_USER, "ID = ?",new String[] {id});
    }


    public void updateContact(int urlid, String baseurl, String fontsizee) {
    }
}