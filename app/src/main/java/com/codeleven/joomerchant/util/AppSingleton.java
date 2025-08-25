package com.codeleven.joomerchant.util;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.multidex.MultiDex;
import androidx.multidex.MultiDexApplication;


import com.onesignal.OneSignal;

import java.util.Random;

public class AppSingleton extends MultiDexApplication {
    private static final String TAG ="AppSingleton" ;

    private static AppSingleton instance;

//    private static final String ONESIGNAL_APP_ID = "dffbe8ae-acd8-4287-a412-51f6d1397000";
    private static final String ONESIGNAL_APP_ID = "c81a5971-02a1-4c7f-8b7f-2e3200a7234f";
//private static final String ONESIGNAL_APP_ID = "63170e9d-7156-4909-b654-9b45c6bebe17";
//private static final String ONESIGNAL_APP_ID = "61281882-6d66-4a31-98c8-c54a7a4b7b16";

    @Override
    public void onCreate() {
        super.onCreate();
        sessionUrl.init(this);
        instance = this;

//        my_work_onesignel
        /*OneSignal.setLogLevel(OneSignal.LOG_LEVEL.VERBOSE, OneSignal.LOG_LEVEL.NONE);

        // OneSignal Initialization
        OneSignal.initWithContext(this);
        OneSignal.setAppId(ONESIGNAL_APP_ID);*/

        // Correct OneSignal setup
//        onesignel_flutter_related
        /*OneSignal.getDebug().setLogLevel(LogLevel.VERBOSE); // ✅ set log level
        OneSignal.initWithContext(this, ONESIGNAL_APP_ID);  // ✅ initialize with App ID

        // Login (External ID)
        String externalId = getOrCreateExternalId();
        if (OneSignal.getUser() != null) {
            OneSignal.getUser().addAlias("external_id", externalId);
        }*/
    }

    private String getOrCreateExternalId() {
        SharedPreferences preferences = getSharedPreferences("MyPrefs", MODE_PRIVATE);
        String externalId = preferences.getString("OsExternalId", "");

        if (externalId == null || externalId.isEmpty()) {
            externalId = "user-" + new Random().nextInt(99999);
            preferences.edit().putString("OsExternalId", externalId).apply();
        }

        return externalId;
    }

    @Override
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);
        MultiDex.install(this);
    }

    public static Context getAppContext() {
        return instance.getApplicationContext();
    }
}