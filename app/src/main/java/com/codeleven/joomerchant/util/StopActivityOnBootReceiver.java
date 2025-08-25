package com.codeleven.joomerchant.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.util.Log;


public class StopActivityOnBootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {

        final Handler closeAppHandler = new Handler();
        closeAppHandler.post(new Runnable() {
            @Override public void run() {
                sessionUrl.putBoolen(true, sessionUrl.IS_LOGGED_IN);
                Log.i("TAG", "Gonna force kill the app process completely!");
                System.exit(0);
                android.os.Process.killProcess(android.os.Process.myPid());


            }
        });    }

}