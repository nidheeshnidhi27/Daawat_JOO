package com.codeleven.joomerchant.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

import com.codeleven.joomerchant.activity.MainActivity;
import com.codeleven.joomerchant.Model.userdatamodel;

import java.util.HashMap;
import java.util.List;

public class Session {

    private SharedPreferences pref;
    private final SharedPreferences.Editor editor;
    private final Context _context;

    //SharePreference FileName
    public static final String PREF_NAME = "EMPDETAILS";

    public static final int private_Mode = 0;

    //EmployeeID (make variable public to access from outside)

    public static String USER_NAME = "userName";
    public static String RES_NAME = "restaurant_name";
    public static String RES_ID = "merchant_id";
    public static String RES_PHONENUMBER = "restaurant_phone";
    public static String RES_ADDRESS = "address";
    public static String RES_BOOKIN_PER = "booking_per";


    //EmpDetails Available
    public static final String IS_EMP_DETAILS_AVAIL = "IsAvail";


    public Session(Context ctx) {
        this._context = ctx;
        pref = _context.getSharedPreferences(PREF_NAME, private_Mode);
        editor = pref.edit();
    }

    @SuppressLint("HardwareIds")
    public void createEmployeeSession(List<userdatamodel> user) {

        editor.putBoolean(IS_EMP_DETAILS_AVAIL, true);
        editor.putString(USER_NAME, user.get(0).getUsername());
        editor.putString(RES_NAME, user.get(0).getRestaurantName());
//        editor.putString(RES_ID, user.get(0).getMerchantId());
        editor.putString(RES_PHONENUMBER, user.get(0).getRestaurantPhone());
        editor.putString(RES_ADDRESS, user.get(0).getAddress());
        editor.putString(RES_BOOKIN_PER, user.get(0).getB_permission());


        editor.apply();
    }

    public HashMap<String, String> getEmployeeDetails() {

        HashMap<String, String> user = new HashMap<>();

        user.put(USER_NAME, pref.getString(USER_NAME, null));
        user.put(RES_NAME, pref.getString(RES_NAME, null));
//        user.put(RES_ID, pref.getString(RES_ID, null));
        user.put(RES_PHONENUMBER, pref.getString(RES_PHONENUMBER, null));
        user.put(RES_ADDRESS, pref.getString(RES_ADDRESS, null));
        user.put(RES_BOOKIN_PER, pref.getString(RES_BOOKIN_PER, null));

        return user;
    }

    public void saveFlags(String key, Object value) {

        pref = _context.getSharedPreferences("dRsharePref", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = pref.edit();
        editor.putString(key, value.toString());
        editor.apply();
    }

    public void saveDate(String key, String value)
    {
        pref = _context.getSharedPreferences("currentDate", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = pref.edit();
        editor.putString(key,value);
        editor.apply();
    }



    public String getDate(String key) {
        pref = _context.getSharedPreferences("currentDate", Context.MODE_PRIVATE);
        return pref.getString(key, "");
    }
    public String getFlag(String key) {
        pref = _context.getSharedPreferences("dRsharePref", Context.MODE_PRIVATE);
        return pref.getString(key, "");
    }

    public void checkEmpDetails() {
        if (!this.isEmpDetailAvail()) {
            System.out.println("Emp Details is not Available");
            // user is not logged in redirect him to LoginActivity Activity
            Intent intent = new Intent(_context, MainActivity.class);
            // Closing all the Activities
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            // Add new Flag to start new Activity
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            // Starting LoginActivity Activity
            _context.startActivity(intent);
        }
    }

    public boolean isEmpDetailAvail() {
        return pref.getBoolean(IS_EMP_DETAILS_AVAIL, false);
    }
}
