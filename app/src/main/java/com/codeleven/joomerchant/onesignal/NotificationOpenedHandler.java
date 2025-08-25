/*
package com.codeleven.joomerchant.onesignal;

import android.content.Intent;
import android.util.Log;

import com.codeleven.joomerchant.activity.Homenewactivity;
import com.codeleven.joomerchant.util.AppSingleton;
import com.onesignal.OSNotificationOpenedResult;
import com.onesignal.OneSignal;
import org.json.JSONObject;

public class NotificationOpenedHandler implements OneSignal.OSNotificationOpenedHandler {
    @Override
    public void notificationOpened(OSNotificationOpenedResult result) {
        JSONObject data = result.getNotification().getAdditionalData();
        String type = "";

        try {
            if (data != null && data.has("type")) {
                type = data.getString("type");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        Intent intent = new Intent(AppSingleton.getAppContext(), Homenewactivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT | Intent.FLAG_ACTIVITY_NEW_TASK);
        intent.putExtra("notification_type", type);
        AppSingleton.getAppContext().startActivity(intent);
    }
}

*/
