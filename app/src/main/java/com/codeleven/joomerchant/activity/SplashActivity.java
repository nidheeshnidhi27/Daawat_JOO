package com.codeleven.joomerchant.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowManager;

import androidx.appcompat.app.AppCompatActivity;

import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.util.Session;
import com.codeleven.joomerchant.util.sessionUrl;

import java.util.HashMap;


public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_TIME_OUT = 3000;
    public static final String PREFS_NAME = "MyPrefsFile";

    private SharedPreferences prefs;
    int private_Mode = 0;
    Session session;

    String resid ;

    public void onCreate(Bundle savedInstanceState) {

        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);

        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.splash);

        session = new Session(getApplicationContext());

        HashMap<String, String> user = session.getEmployeeDetails();

        resid = user.get(session.USER_NAME);

        new Handler().postDelayed(new Runnable() {

            @Override
            public void run() {

                //set login status as true
               boolean isLoggedIn= sessionUrl.getBoolen(sessionUrl.IS_LOGGED_IN);

                if (isLoggedIn) {
                    Intent i = new Intent(SplashActivity.this, Homenewactivity.class);
                    startActivity(i);
                } else {
                    Intent i = new Intent(SplashActivity.this, MainActivity.class);
                    startActivity(i);
                }


                finish();
            }
        }, SPLASH_TIME_OUT);
    }
}
