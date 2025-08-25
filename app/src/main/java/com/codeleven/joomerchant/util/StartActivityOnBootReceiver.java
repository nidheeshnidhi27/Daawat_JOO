package com.codeleven.joomerchant.util;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.util.Log;

import java.util.Timer;
import java.util.TimerTask;


public class StartActivityOnBootReceiver extends BroadcastReceiver {
    TimerTask taskOpenApp;
    @Override
    public void onReceive(Context context, Intent intent) {

        final Handler openAppHandler = new Handler();
        taskOpenApp = new TimerTask() {
            @Override public void run() {
                openAppHandler.post(new Runnable() {
                    @SuppressLint("ApplySharedPref") @Override public void run() {
                        Log.i("TAG", "App process has already been killed, so schedule app relaunch.");
                        Intent intent = context.getPackageManager().getLaunchIntentForPackage("com.codeleven.joomerchant");
                        sessionUrl.putBoolen(true, sessionUrl.IS_LOGGED_IN);
                        context.startActivity(intent);
                    }
                });
            }
        };

        boolean alreadyForceClosed = sessionUrl.getBoolen(sessionUrl.IS_LOGGED_IN);
        if (alreadyForceClosed) {
            Log.i("TAG", "App process has already been killed, so schedule app relaunch.");
            Timer timerOpen = new Timer();
            timerOpen.schedule(taskOpenApp, 5000 /* reopen the app after 5 sec */);
        }

        // Decide whether we already force-closed the app, so that we don't repeat it
//        boolean alreadyForceClosed= sessionUrl.getBoolen(sessionUrl.IS_LOGGED_IN);
//        if (alreadyForceClosed) {
//            Log.i("TAG", "App process has already been killed, so schedule app relaunch.");
//            Timer timerOpen = new Timer();
//            timerOpen.schedule(taskOpenApp, 5000 /* reopen the app after 5 sec */);
//        }

//        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) {
//            Intent i = new Intent(context, MainActivity.class);
//            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//            context.startActivity(i);
//        }
//        try {
//        String packageName = context.getApplicationContext().getPackageName();
//        Runtime runtime = Runtime.getRuntime();
//        runtime.exec("pm clear "+packageName);
//        Log.d("time", "App Data memory clear");
//        Intent scheduledIntent = new Intent(context,
//                Homenewactivity.class);
//        scheduledIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//        context.startActivity(scheduledIntent);
//    } catch (Exception e) {
//        e.printStackTrace();
//    }



    }
}