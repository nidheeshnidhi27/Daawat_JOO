package com.codeleven.joomerchant.util;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;


public class sessionUrl {


    private static SharedPreferences prefs;
    private static SharedPreferences.Editor editor;
    public static final String IS_LOGGED_IN="isLogged";

    private sessionUrl()
    {

    }

    public static void init(Context context) {
        if (prefs == null) {
            prefs = context.getSharedPreferences(context.getPackageName(), Activity.MODE_PRIVATE);
            editor = prefs.edit();
        }
    }
    public static void putString(String key, String value) {
        editor.putString(key, value);
        editor.apply();
    }

public static void putBoolen(boolean status,String KEY){
        editor.putBoolean(KEY, status);
        editor.apply();
}

public static boolean getBoolen(String KEY){
        return prefs.getBoolean(KEY, false);
}

    public static String getString(String key, String defValue) {
        return prefs.getString(key, defValue);
    }

    public static void delete() {
        editor.clear();
        editor.commit();
    }
}
