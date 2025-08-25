package com.codeleven.joomerchant.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.NotificationManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.airbnb.lottie.LottieAnimationView;
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.codeleven.joomerchant.Model.Regmodel;
import com.codeleven.joomerchant.Model.RegmodelData;
import com.codeleven.joomerchant.Model.url_model;
import com.codeleven.joomerchant.Model.userdatamodel;
import com.codeleven.joomerchant.Model.usermodel;
import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.database.Databasesql;
import com.codeleven.joomerchant.util.NetworkUtil;
import com.codeleven.joomerchant.util.Session;
import com.codeleven.joomerchant.util.sessionUrl;
//import com.crashlytics.android.Crashlytics;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.koushikdutta.async.future.FutureCallback;
import com.koushikdutta.ion.Ion;


import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

//import io.fabric.sdk.android.Fabric;
import io.sentry.Sentry;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.onesignal.OSDeviceState;
import com.onesignal.OneSignal;

import static com.codeleven.joomerchant.util.Session.PREF_NAME;

import android.Manifest;

public class MainActivity extends Activity {

    private EditText username,password;
    private Button loginButton,btn_reg;
    private String usern, passw;
    private String Message;
    Boolean isConnectionExist = false;
    public static final String PREFS_NAME = "MyPrefsFile";

    private final Session UserSession = null;
    public static SharedPreferences.Editor editor;

    private CheckBox saveLoginCheckBox;
    private SharedPreferences loginPreferences;
    private Boolean saveLogin;
    NotificationManager notificationManager;
    String urll;
    Databasesql db;
    List<url_model> url_model;
    String baseurll;
    String rest_Code;
    private static final String DATABASE_NAME = "JOOAPP";
    private static final int DATABASE_VERSION = 2;
    RelativeLayout lay1;
    //    ProgressBar pBar ;
    LottieAnimationView pBar;

    private static final int REQUEST_NOTIFICATION_PERMISSION = 1;

    @SuppressLint("MissingInflatedId")
    @RequiresApi(api = Build.VERSION_CODES.M)
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Sentry.captureMessage("testing SDK setup");
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        setContentView(R.layout.login_activity);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                showNotificationPermissionDialog();
            }
        }

        username= (EditText) findViewById(R.id.editText_login_uname);
        loginButton= (Button) findViewById(R.id.button_login_loginbtn);
        lay1= findViewById(R.id.layout_editext1);
        btn_reg= (Button) findViewById(R.id.button_restcode);
        db = new Databasesql(MainActivity.this, DATABASE_NAME, null, DATABASE_VERSION);
        pBar = findViewById(R.id.progress_bar);

        loginPreferences = getSharedPreferences("loginPrefs", MODE_PRIVATE);
        editor = loginPreferences.edit();
        url_model = db.geturlll();
        Log.d("qwe", url_model.toString());
        if(url_model.size()==0){
            loginButton.setVisibility(View.GONE);
            btn_reg.setVisibility(View.VISIBLE);
            lay1.setVisibility(View.VISIBLE);
        }else {
            baseurll  = url_model.get(0).getBaseurl();
            Log.d("baseurll",baseurll);
            loginButton.setVisibility(View.VISIBLE);
            btn_reg.setVisibility(View.INVISIBLE);
            lay1.setVisibility(View.GONE);
        }

        saveLogin = loginPreferences.getBoolean("saveLogin", false);
        if (saveLogin == true) {
            username.setText(loginPreferences.getString("username", ""));
            password.setText(loginPreferences.getString("password", ""));
            saveLoginCheckBox.setChecked(true);
        }

        btn_reg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (!NetworkUtil.isInternetAvailable(MainActivity.this)) {
                    pBar.setVisibility(View.GONE);
                    Toast.makeText(MainActivity.this, "No Internet", Toast.LENGTH_SHORT).show();
                }else {
                    rest_Code = username.getText().toString();
                    if (rest_Code.trim().length() > 0) {
                        pBar.setVisibility(View.VISIBLE);
                        getregurl();
                    } else {
                        pBar.setVisibility(View.GONE);
                        Toast.makeText(getApplicationContext(),
                                "Please enter the Phone number",
                                Toast.LENGTH_LONG).show();
                    }
                }
            }
        });
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                url_model = db.geturlll();
                baseurll  = url_model.get(0).getBaseurl();
                usern =url_model.get(0).getUsername();
                passw = url_model.get(0).getPassword();

                if(usern.trim().length() > 0 && passw.trim().length() > 0) {
                    login();
                }
                else{
                    // user didn't entered username or password
                    Toast.makeText(getApplicationContext(),
                            "Please enter username and password",
                            Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    public void getregurl() {
        Ion.with(MainActivity.this)
                .load("POST","https://erp.joopium.com/index.php/admin/appapi")
                .setTimeout(12000)
                .setMultipartParameter("phone",  rest_Code)
                .asJsonObject()
                .setCallback(new FutureCallback<JsonObject>() {
                    @Override
                    public void onCompleted(Exception error, JsonObject result) {
                        String user;
                        RegmodelData loging;
                        if (error == null) {
                            try {
                                JSONObject resObj = new JSONObject(result.toString());
                                String res = resObj.optString("status");

                                Regmodel login = new Gson().fromJson(result, Regmodel.class);
                                loging  =  login.getData();
                                if(res.equals("error")){
                                    pBar.setVisibility(View.GONE);
                                    Toast.makeText(getApplicationContext(), "Invalid Login Credential!", Toast.LENGTH_LONG).show();

                                }else {

                                    urll=loging.getUrl()+"/";
                                    usern=loging.getUsername();
                                    passw=loging.getPassword();
                                    Log.d("Insert: ", "Inserting ..");
                                    db.insertUrldetails(new url_model(1,urll,usern,passw));
                                    url_model = db.geturlll();
                                    baseurll  = url_model.get(0).getBaseurl();
                                    usern =url_model.get(0).getUsername();
                                    passw = url_model.get(0).getPassword();

                                    if(usern.trim().length() > 0 && passw.trim().length() > 0) {

                                        login();

                                    }
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }

                        } else {

                        }
                    }
                });
    }

    public void login() {
        Ion.with(MainActivity.this)
                .load("POST",baseurll+"merchant/" +"merlogin")
                .setTimeout(12000)
                .setMultipartParameter("username",  usern)
                .setMultipartParameter("password",  passw )
                .asJsonObject()
                .setCallback(new FutureCallback<JsonObject>() {
                    @Override
                    public void onCompleted(Exception error, JsonObject result) {
                        String user;
                        List<userdatamodel> loging;
                        if (error == null) {
                            try {
                                JSONObject resObj = new JSONObject(result.toString());
                                String res = resObj.optString("status");
                                String tok = resObj.optString("access_token");
                                usermodel login = new Gson().fromJson(result, usermodel.class);
                                loging  =  login.getData();
                                pBar.setVisibility(View.GONE);
                                if(res.equals("error")){
                                    pBar.setVisibility(View.GONE);
                                    Toast.makeText(getApplicationContext(), "Server Error", Toast.LENGTH_LONG).show();
                                }else {
                                    pBar.setVisibility(View.GONE);
                                    SharedPreferences pref =MainActivity.this.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
                                    SharedPreferences.Editor editor = pref.edit();
                                    editor.putString("restaurant_name",  loging.get(0).getRestaurantName());
                                    editor.putString("userName",  loging.get(0).getUsername());
                                    editor.putString("restaurant_phone",  loging.get(0).getRestaurantPhone());
                                    editor.putString("address",  loging.get(0).getAddress());
                                    editor.apply();
                                    sessionUrl.putString("small","24");
                                    sessionUrl.putString("medium","29");
                                    sessionUrl.putString("large","48");
                                    sessionUrl.putString("noofprint","2");
                                    sessionUrl.putString("starttime","17");
                                    sessionUrl.putString("endtime","22");
                                    sessionUrl.putString("token",tok);
                                    sessionUrl.putString("takeaway","0");
                                    sessionUrl.putString("paynow","1");
                                    sessionUrl.putString("dinein","1");
                                    sessionUrl.putString("booking","0");
                                    sessionUrl.putString("voucher","1");//TODO NIDHI
                                    sessionUrl.putString("noforingsec","4000");
                                    sessionUrl.putString("bookingring","0");
                                    sessionUrl.putBoolen(true, sessionUrl.IS_LOGGED_IN);

                                    // Nidhi_ID // replace with actual
                                    String api = "merchant/merdeid?id=";

                                    waitForOneSignalDeviceIdAndCallApi(tok);

                                    Intent intent = new Intent(MainActivity.this, Homenewactivity.class);
                                    startActivity(intent);

                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }

                        } else {
                            Log.d("err", result.toString());
                        }
                    }
                });
    }

    private void waitForOneSignalDeviceIdAndCallApi(String token) {
        Handler handler = new Handler(Looper.getMainLooper());

        Runnable checkDeviceIdRunnable = new Runnable() {
            @Override
            public void run() {

                OSDeviceState deviceState = OneSignal.getDeviceState();
//              V2 login with UserID
                String externalUserId = "user-" + UUID.randomUUID().toString().substring(0, 5);
                if (deviceState != null && deviceState.getUserId() != null) {
                    String userId = deviceState.getUserId();
                    OneSignal.setExternalUserId(externalUserId);
                    Log.d("DEVICE_ID", "Device ID ready: " + userId);
                    callAppIdApi(MainActivity.this, baseurll, "merchant/merdeid?id=", token, externalUserId);

                }

//                V4 login with device ID

               /* if (deviceState != null && deviceState.getUserId() != null) {
                    String deviceId = deviceState.getUserId();
                    Log.d("DEVICE_ID", "Device ID ready: " + deviceId);
                    callAppIdApi(MainActivity.this, baseurll, "merchant/merdeid?id=", token, deviceId);
                }*/

                else {
                    Log.d("DEVICE_ID", "Waiting for OneSignal Device ID...");
                    handler.postDelayed(this, 1000); // Retry every 1 second
                }
            }
        };

        handler.postDelayed(checkDeviceIdRunnable, 1000);
    }


    public void callAppIdApi(Context context, String base, String api, String token, String externalId) {
        String fullUrl = base + api + externalId;

        Ion.with(context)
                .load("GET", fullUrl)
                .setTimeout(12000)
                .addHeader("Authorization", "Bearer " + token)
                .addHeader("Accept", "application/json")
                .asJsonObject()
                .setCallback(new FutureCallback<JsonObject>() {
                    @Override
                    public void onCompleted(Exception error, JsonObject result) {
                        if (error == null) {
                            // API call success
                            Log.d("API_SUCCESS", result.toString());
                        } else {
                            // API call failed
                            Log.e("API_ERROR", error.toString());
                            Toast.makeText(context, "Error: " + error.toString(), Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }

    @Override
    protected void onStop() {
        super.onStop();
    }

    @Override
    public void onBackPressed() {
    }

    private void showNotificationPermissionDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Notification Permission Required")
                .setMessage("This app needs notification permission to alert you about important updates.")
                .setPositiveButton("Allow", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        ActivityCompat.requestPermissions(
                                MainActivity.this,
                                new String[]{Manifest.permission.POST_NOTIFICATIONS},
                                REQUEST_NOTIFICATION_PERMISSION
                        );
                    }
                })
                .setNegativeButton("Deny", null)
                .show();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults)
    {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_NOTIFICATION_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Notification permission granted.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Notification permission denied.", Toast.LENGTH_SHORT).show();
            }
        }
    }
}