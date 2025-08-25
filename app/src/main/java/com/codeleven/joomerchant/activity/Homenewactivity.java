package com.codeleven.joomerchant.activity;
import static com.codeleven.joomerchant.util.Session.PREF_NAME;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.codeleven.joomerchant.Model.bookingdatamodel;
import com.codeleven.joomerchant.Model.bookingmodel;
import com.codeleven.joomerchant.Model.getorderdatamodel;
import com.codeleven.joomerchant.Model.getorderlistmodel;
import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.database.Databasesql;
import com.codeleven.joomerchant.fragment.BookingOrderFragment;
import com.codeleven.joomerchant.fragment.Dinein_history_fragment;
import com.codeleven.joomerchant.fragment.PaynowDinein_fragment;
import com.codeleven.joomerchant.fragment.PendingOrderFragment;
import com.codeleven.joomerchant.fragment.voucher_Fragment;
import com.codeleven.joomerchant.http.httprequest;
import com.codeleven.joomerchant.smartdialogbox.SmartDialog;
import com.codeleven.joomerchant.smartdialogbox.SmartDialogBuilder;
import com.codeleven.joomerchant.smartdialogbox.SmartDialogClickListener;
import com.codeleven.joomerchant.util.BadgedTabCustomView;
import com.codeleven.joomerchant.util.NetworkUtil;
import com.codeleven.joomerchant.util.Session;
import com.codeleven.joomerchant.util.TabLayoutPlus;
import com.codeleven.joomerchant.util.sessionUrl;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.File;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import com.onesignal.OSNotification;
import com.onesignal.OneSignal;

public class Homenewactivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {
    NavigationView navigationView;
    TabLayoutPlus tabLayout;
    Session session;
    private ListView OrderListView;
    ViewPager viewPager;
    public List<getorderdatamodel> datas = new ArrayList<>();
    getorderlistmodel urlmodell;
    public List<bookingdatamodel> bookingdatas = new ArrayList<>();
    bookingmodel bookigmodell;
    private CountDownTimer timer;
    BadgedTabCustomView customView;
    private CountDownTimer timerss;
    String token;
    Ringtone r;
    Fragment fragment;
    ImageView ivsetting;
    ImageView mute;
    static MediaPlayer mediaPlayer;
    Boolean isplay =false, isBooking = false;
    private OnDataPassedListener fragmentInterfaceListener;
    private OnDatabookingPassedListener bookingfragmentInterfaceListener;
    String currentTime;
    int curt_time;
    int starttime;
    int endtime;
    String porder,pdinein,ppaynow,pbooking;
    String rorder,rdinein,rpaynow,rbooking,rvoucher,r_nofosec,r_bookinring;;
    List<com.codeleven.joomerchant.Model.url_model> url_model;
    String baseurll;
    Databasesql db;
    int urlid;
    private static final String DATABASE_NAME = "JOOAPP";
    private static final int DATABASE_VERSION = 2;
    ViewPagerAdapter adapter;
    private ArrayList<String> arrayList;
    int bookingexp;
//        private static final String ONESIGNAL_APP_ID = "c81a5971-02a1-4c7f-8b7f-2e3200a7234f";//DeviceID
    private static final String ONESIGNAL_APP_ID = "63170e9d-7156-4909-b654-9b45c6bebe17";//userId
    TextView tvNoOrders, tvNoBookings;
    Uri notification;
    int position;
    private boolean isGettingOrders = false;
    private boolean isGettingBookings = false;
    private boolean isGettingPending = false;
    static MediaPlayer mediaBookingPlayer;

    @RequiresApi(api = Build.VERSION_CODES.M)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvNoOrders = findViewById(R.id.tvNoOrders);
        tvNoBookings = findViewById(R.id.tvNoBookings);
        adapter = new ViewPagerAdapter(getSupportFragmentManager());
        arrayList = new ArrayList<String>(5);
        if (mediaPlayer == null) {
            notification = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.ring);
            mediaPlayer = MediaPlayer.create(this, notification);
            mediaPlayer.setLooping(true); // Loop continuously
        }
        if(mediaBookingPlayer == null){
            notification = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.ring2);
            mediaBookingPlayer = MediaPlayer.create(this, notification);
            mediaBookingPlayer.setLooping(false); // Loop continuously
        }
        r = RingtoneManager.getRingtone(com.codeleven.joomerchant.activity.Homenewactivity.this, notification);
        session = new Session(com.codeleven.joomerchant.activity.Homenewactivity.this);
        HashMap<String, String> user = session.getEmployeeDetails();
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        OrderListView = (ListView)findViewById(R.id.OrderListView);
        tabLayout = findViewById(R.id.tabLayout);
        ivsetting = findViewById(R.id.ivsetting);
        viewPager = findViewById(R.id.viewPager);
        mute=findViewById(R.id.mute);
        token=sessionUrl.getString("token","");
        db = new Databasesql(Homenewactivity.this, DATABASE_NAME, null, DATABASE_VERSION);
        Log.d("Reading: ", "Reading all contacts..");
        url_model = db.geturlll();
        Log.d("qwe", url_model.toString());
        if(url_model.size()==0){
        }else {
            urlid = url_model.get(0).getId();
            baseurll  = url_model.get(0).getBaseurl();
            Log.d("baseurll",baseurll);
        }
        starttime = Integer.parseInt(sessionUrl.getString("starttime", ""));
        endtime = Integer.parseInt(sessionUrl.getString("endtime", ""));
        rorder = sessionUrl.getString("takeaway", "");
        rdinein = sessionUrl.getString("dinein", "");
        rpaynow = sessionUrl.getString("paynow", "");
        rbooking = sessionUrl.getString("booking", "");
        rvoucher = sessionUrl.getString("voucher", "");
        r_nofosec = sessionUrl.getString("noforingsec", "");
        r_bookinring = sessionUrl.getString("bookingring", "");
        setupViewPager(viewPager);
        setupViewPagerremove(viewPager);
        tabLayout.setupWithViewPager(viewPager);
        tabLayout.setTabMode(TabLayout.MODE_FIXED);

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                position = tab.getPosition(); // Get selected tab index
                if (position == 0) {
                    isBooking = false;// Orders Tab
                    new getorder().execute();
                    tvNoOrders.setVisibility(datas == null || datas.isEmpty() ? View.VISIBLE : View.GONE);
                    tvNoBookings.setVisibility(View.GONE);
                } else if (position == 1) {// Bookings Tab
                    isBooking = true;
                    new getbookingorder().execute();
                    new getpendingcheck().execute();
                    tvNoBookings.setVisibility(bookingdatas == null || bookingdatas.isEmpty() ? View.VISIBLE : View.GONE);
                    tvNoOrders.setVisibility(View.GONE);
                }
            }
            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }
            @Override
            public void onTabReselected(TabLayout.Tab tab) {
                if (tab.getPosition() == 0) {
                    new getpendingcheck().execute();
                    new getorder().execute();
                    new getbookingorder().execute();
                }
            }
        });
        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();
        navigationView = (NavigationView) findViewById(R.id.nav_view);
        View headerView = navigationView.getHeaderView(0);
        navigationView.setNavigationItemSelectedListener(com.codeleven.joomerchant.activity.Homenewactivity.this);
        timer = new CountDownTimer(900000,180000) {
            public void onTick(long millisUntilFinished) {
                currentTime = new SimpleDateFormat("HH", Locale.getDefault()).format(new Date());
                curt_time= Integer.parseInt(currentTime);
                startAlertAtParticularTime();
            }
            public void onFinish() {
                timer.start();
            }
        }.start();

        timerss = new CountDownTimer(60000, 12000) {
            public void onTick(long millisUntilFinished) {
            }
            public void onFinish() {
            }
        }.start();
        fragment= new Fragment();
        new getpendingcheck().execute();
        new getorder().execute();

        ivsetting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(com.codeleven.joomerchant.activity.Homenewactivity.this, Settings_Activity.class);
                startActivity(intent);
            }
        });
        mute.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isplay == true) {
                    mediaPlayer.pause();
                    mediaPlayer.seekTo(0);
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                        mute.setImageDrawable(getResources().getDrawable(R.drawable.ic_baseline_volume_off_24, getApplicationContext().getTheme()));
                    } else {
                        mute.setImageDrawable(getResources().getDrawable(R.drawable.ic_baseline_volume_off_24));
                    }
                    timerss.cancel();
                    isplay=false;
                }else {
                    timerss.start();
                    new getpendingcheck().execute();
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                        mute.setImageDrawable(getResources().getDrawable(R.drawable.ic_baseline_volume_up_24, getApplicationContext().getTheme()));
                    } else {
                        mute.setImageDrawable(getResources().getDrawable(R.drawable.ic_baseline_volume_up_24));
                    }
                    isplay=true;
                }
            }
        });
        OneSignal.setLogLevel(OneSignal.LOG_LEVEL.VERBOSE, OneSignal.LOG_LEVEL.NONE);// OneSignal Initialization
        OneSignal.initWithContext(this);
        OneSignal.setAppId(ONESIGNAL_APP_ID);// Set Notification Handlers (Moved here - better than setting inside activities)
        OneSignal.setNotificationOpenedHandler(result -> {
            Log.d("TAG", "Notification clicked");
            callGetPendingCheck();
            if (result.getNotification().getAdditionalData() != null) {
                String customData = result.getNotification().getAdditionalData().optString("custom_key", null);
                if (customData != null) {
                    Log.d("TAG", "Custom Key from Notification: " + customData);
                }
            }
        });
        OneSignal.setNotificationWillShowInForegroundHandler(notificationReceivedEvent -> {
            Log.d("TAG", "Notification received while app in foreground");
            OSNotification notification1 = notificationReceivedEvent.getNotification();// Show the notification in notification tray
            notificationReceivedEvent.complete(notification1);// Perform your custom action
            callGetPendingCheck();
        });
    }
    private void callGetPendingCheck() {
        new getpendingcheck().execute();
        new getorder().execute();
        new getbookingorder().execute();
    }
    private void setupViewPagerremove(ViewPager viewPager) {
        if(rvoucher.equals("1")){
            adapter.removeCurrentItem(4);
            viewPager.setAdapter(adapter);
        }
        if(rpaynow.equals("1")){
            adapter.removeCurrentItem(3);
            viewPager.setAdapter(adapter);
        }
        if(rdinein.equals("1")){
            adapter.removeCurrentItem(2);
            viewPager.setAdapter(adapter);
        }
        if(rbooking.equals("1")){
            adapter.removeCurrentItem(1);
            viewPager.setAdapter(adapter);
        }
        if(rorder.equals("1")){
            adapter.removeCurrentItem(0);
            viewPager.setAdapter(adapter);
        }
    }
    public void startAlertAtParticularTime(){
        timerss.cancel();
        if(curt_time >= starttime && curt_time <= endtime){
            Log.d("time", curt_time + "reop");
            Toast.makeText(Homenewactivity.this, "Restaurant opened", Toast.LENGTH_LONG).show();
            new getpendingcheck().execute();
        }else {
            Log.d("time", curt_time + "recl");
            timer.cancel();
        }
    }
    public interface OnDataPassedListener {
        void onDataPassed(List<getorderdatamodel> data);
    }
    public interface OnDatabookingPassedListener {
        void onDatabookingPassed(List<bookingdatamodel> data);
    }
    public  class getorder extends AsyncTask<Void, Void, Void> {
        private boolean isNoOrder = false;
        protected void onProgressUpdate(Integer... progress) {
        }
        @Override
        protected void onPreExecute() {
            super.onPreExecute();

            if (isGettingOrders) {
                cancel(true); // Avoid duplicate call
                return;
            }
            isGettingOrders = true;
        }
        @RequiresApi(api = Build.VERSION_CODES.O)
        @Override
        protected Void doInBackground(Void... params) {

            if (!NetworkUtil.isInternetAvailable(Homenewactivity.this)) {
                runOnUiThread(() -> Toast.makeText(Homenewactivity.this, "No Internet", Toast.LENGTH_SHORT).show());
                return null;
            }else {
                httprequest sh = new httprequest();
                String url = baseurll + "merchant/" + "mertodayorders";
                final String jsonStr = sh.makeServiceCall(url, token);

                if (jsonStr != null && !jsonStr.equals("error")) {
                    try {
                        JSONObject jsonObject = new JSONObject(jsonStr);
                        String status = jsonObject.optString("status");
                        if ("no order".equalsIgnoreCase(status)) {
                            isNoOrder = true;
                            datas = null; // Clear data
                        } else {
                            urlmodell = new Gson().fromJson(jsonStr, getorderlistmodel.class);
                            datas = urlmodell.getData();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        datas = null;
                    }
                }
                return null;
            }
        }
        @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            isGettingOrders = false;
            isBooking = false;
            tvNoOrders.setVisibility((datas == null || datas.isEmpty() || isNoOrder) ? View.VISIBLE : View.GONE);
            if (!NetworkUtil.isInternetAvailable(Homenewactivity.this)) {
                runOnUiThread(() -> Toast.makeText(Homenewactivity.this, "No Internet", Toast.LENGTH_SHORT).show());
            }else {
                if (datas == null || datas.isEmpty()) {
                    Log.d("order", "No order available11");
                } else {
                    try {
                        tvNoOrders.setVisibility(View.GONE);
                        fragmentInterfaceListener.onDataPassed(datas);
                    }catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }
    private class getbookingorder extends AsyncTask<Void, Void, Void> {
        protected void onProgressUpdate(Integer... progress) {
        }
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
             if (isGettingBookings) {
                cancel(true);
                return;
            }
            isGettingBookings = true;
        }
        @RequiresApi(api = Build.VERSION_CODES.O)
        @Override
        protected Void doInBackground(Void... params) {
            if (!NetworkUtil.isInternetAvailable(Homenewactivity.this)) {
                runOnUiThread(() -> Toast.makeText(Homenewactivity.this, "No Internet", Toast.LENGTH_SHORT).show());
                return null;
            }
            else {
                httprequest sh = new httprequest();
                String url = baseurll + "merchant/" + "merallbooking";//"merpendingbooking"; // todo nidhi_hide for showing today booking list
                final String jsonStr = sh.makeServiceCall(url, token);
                try {
                    if (jsonStr != null) {
                        if (jsonStr.equals("error")) {
                            Log.i("TAG", "doInBackground: ");
                        } else {
                            bookigmodell = new Gson().fromJson(jsonStr, bookingmodel.class);
                            bookingdatas = bookigmodell.getData();
                        }
                    }
                    return null;
                }catch (Exception e){
                    throw new RuntimeException(e);
                }
            }
        }
        @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            isGettingBookings = false;
            if (!NetworkUtil.isInternetAvailable(Homenewactivity.this)) {
                runOnUiThread(() -> Toast.makeText(Homenewactivity.this, "No Internet", Toast.LENGTH_SHORT).show());
            } else {
                if (bookingdatas == null || bookingdatas.isEmpty()) {
                    Log.d("booking", "No bookings available11");
                    // Optionally handle empty state in UI
                } else {
                    String todayDate = new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(new Date());
                    List<bookingdatamodel> filteredBookings = new ArrayList<>();
                    for (bookingdatamodel booking : bookingdatas) {
                        if (todayDate.equals(booking.getDateBooking()) || "pending".equalsIgnoreCase(booking.getStatus())) {
                            filteredBookings.add(booking);
                        }
                    }
                    if (filteredBookings.isEmpty()) {
                        if(isBooking)
                            tvNoBookings.setVisibility(View.VISIBLE);
                        Log.d("booking", "No bookings for today or with pending status");
                    } else {
                        tvNoBookings.setVisibility(View.GONE);
                        bookingfragmentInterfaceListener.onDatabookingPassed(filteredBookings);
                        Log.d("Filtered Booking", filteredBookings.toString());
                    }
                }
            }
        }
    }
    public void setListener(PendingOrderFragment myFragment) {
        try {
            fragmentInterfaceListener = myFragment;
        } catch(ClassCastException e) {
        }
    }
    public void setbookingListener(BookingOrderFragment mybooFragment) {
        try {
            bookingfragmentInterfaceListener = mybooFragment;
        } catch(ClassCastException e) {
        }
    }
    private class getpendingcheck extends AsyncTask<Void, Void, Void> {
        protected void onProgressUpdate(Integer... progress) {
        }
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            if (isGettingPending) {
                cancel(true);
                return;
            }
            isGettingPending = true;
        }
        @RequiresApi(api = Build.VERSION_CODES.O)
        @Override
        protected Void doInBackground(Void... params) {
            if (!NetworkUtil.isInternetAvailable(Homenewactivity.this)) {
                runOnUiThread(() -> Toast.makeText(Homenewactivity.this, "No Internet", Toast.LENGTH_SHORT).show());
                return null;
            } else {
                httprequest sh = new httprequest();
                String url = baseurll + "merchant/" + "pendings";
                final String jsonStr = sh.makeServiceCall(url, token);

                if (jsonStr != null && !jsonStr.equals("error")) {
                    try {
                        JSONObject resObj = new JSONObject(jsonStr);
                        porder = resObj.optString("order", "0");
                        pdinein = resObj.optString("dinein", "0");
                        pbooking = resObj.optString("booking", "0");
                        ppaynow = resObj.optString("paynow", "0");
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                return null;
            }
        }
        @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            isGettingPending = false;
            if (!NetworkUtil.isInternetAvailable(Homenewactivity.this)) {
                runOnUiThread(() -> Toast.makeText(Homenewactivity.this, "No Internet", Toast.LENGTH_SHORT).show());
            } else {
                if ((porder != null && porder.equals("1")) ||
                        (pdinein != null && pdinein.equals("1")) ||
                        (ppaynow != null && ppaynow.equals("1")) ||
                        (pbooking != null && pbooking.equals("1"))) {
                } else if ((porder != null && porder.equals("0")) ||
                        (pdinein != null && pdinein.equals("0")) ||
                        (ppaynow != null && ppaynow.equals("0")) ||
                        (pbooking != null && pbooking.equals("0"))) {
                    timerss.cancel();
                }
                if (porder != null && porder.equals("1")) {
                    for (int i = 0; i < adapter.mFragmentTitleList.size(); i++) {
                        arrayList.add(adapter.mFragmentTitleList.get(i));
                        Log.d("bbb", arrayList.toString());
                    }
                    int pos = arrayList.indexOf("Takeaway");
                    customView = tabLayout.getTabCustomViewAt(pos);
                    try {
                        if (!mediaPlayer.isPlaying()) {
                            customView.setBackgroundColor(Color.parseColor("#F7B900"));
                            mediaPlayer.start();
                            isplay = true;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                if (pdinein != null && pdinein.equals("1")) {
                    for (int i = 0; i < adapter.mFragmentTitleList.size(); i++) {
                        arrayList.add(adapter.mFragmentTitleList.get(i));
                        Log.d("bbb", arrayList.toString());
                    }
                    int pos = arrayList.indexOf("Dinein Pay");
                    customView = tabLayout.getTabCustomViewAt(pos);
                    try {
                        customView.setBackgroundColor(Color.parseColor("#F7B900"));
                        if (!mediaPlayer.isPlaying()) {
                            mediaPlayer.start();
                            isplay = true;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                if (ppaynow != null && ppaynow.equals("1")) {
                    for (int i = 0; i < adapter.mFragmentTitleList.size(); i++) {
                        arrayList.add(adapter.mFragmentTitleList.get(i));
                        Log.d("bbb", arrayList.toString());
                    }
                    int pos = arrayList.indexOf("Paynow");
                    customView = tabLayout.getTabCustomViewAt(pos);
                    try {
                        if (!mediaPlayer.isPlaying()) {
                            customView.setBackgroundColor(Color.parseColor("#F7B900"));
                            mediaPlayer.start();
                            isplay = true;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                if (pbooking != null && pbooking.equals("1")) {
                    for (int i = 0; i < adapter.mFragmentTitleList.size(); i++) {
                        arrayList.add(adapter.mFragmentTitleList.get(i));
                        Log.d("bbb", arrayList.toString());
                    }
                    int pos = arrayList.indexOf("Booking");
                    customView = tabLayout.getTabCustomViewAt(pos);
                    try {
                        customView.setBackgroundColor(Color.parseColor("#F7B900"));
                        if (r_bookinring.equals("0")) {
                            customView.setBackgroundColor(Color.parseColor("#F7B900"));
                            if (!mediaPlayer.isPlaying() && !mediaBookingPlayer.isPlaying()) {
                                mediaBookingPlayer.start();
                                isplay = true;
                            }
                        } else if (r_bookinring.equals("1")) {
                            customView.setBackgroundColor(Color.parseColor("#F7B900"));
                            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                                mediaPlayer.pause();
                                mediaPlayer.seekTo(0);
                                isplay = false;
                            }
                        }
                        if (bookingexp == 0) {
                            customView.setBackgroundColor(Color.parseColor("#F7B900"));
                            if (!mediaPlayer.isPlaying() && !mediaBookingPlayer.isPlaying()) {
                                mediaBookingPlayer.start();
                                isplay = true;
                            }
                        } else if (bookingexp == 1) {
                            customView.setBackgroundColor(Color.parseColor("#F7B900"));
                            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                                mediaPlayer.pause();
                                mediaPlayer.seekTo(0);
                                isplay = false;
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
    private void setupViewPager(ViewPager viewPager) {
        adapter.addFragment(new PendingOrderFragment(), "Takeaway");
        adapter.addFragment(new BookingOrderFragment(), "Booking");
        adapter.addFragment(new Dinein_history_fragment(), "Dinein Pay");
        adapter.addFragment(new PaynowDinein_fragment(), "Paynow");
        adapter.addFragment(new voucher_Fragment(), "Voucher");
        viewPager.setAdapter(adapter);
    }
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.logout) {
            new SmartDialogBuilder(com.codeleven.joomerchant.activity.Homenewactivity.this)
                    .setSubTitle("Are you sure you want to Logout?")
                    .setCancalable(false)
                    .setNegativeButtonHide(false)
                    .setPositiveButton("Yes", new SmartDialogClickListener() {
                        @Override
                        public void onClick(SmartDialog smartDialog) {
                            //set login status as false
                            sessionUrl.putBoolen(false, sessionUrl.IS_LOGGED_IN);
                            SharedPreferences pref = com.codeleven.joomerchant.activity.Homenewactivity.this.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
                            SharedPreferences.Editor editor = pref.edit();
                            editor.clear();
                            editor.commit();
                            Intent i = new Intent(com.codeleven.joomerchant.activity.Homenewactivity.this, MainActivity.class);
                            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                            startActivity(i);
                            finishAffinity();
                        }
                    }).setNegativeButton("No", new SmartDialogClickListener() {
                        @Override
                        public void onClick(SmartDialog smartDialog) {
                            smartDialog.dismiss();
                        }
                    }).build().show();
        }
        else if (id == R.id.previousorder) {
            Intent intent = new Intent(com.codeleven.joomerchant.activity.Homenewactivity.this, PreviousOrder_activity.class);
            startActivity(intent);
        }
        else if (id == R.id.bookinggg) {
            Intent intent = new Intent(com.codeleven.joomerchant.activity.Homenewactivity.this, bookingModelActivity.class);
            startActivity(intent);
        }
        else if (id == R.id.voucher) {
            Intent intent = new Intent(com.codeleven.joomerchant.activity.Homenewactivity.this, Voucher_Model_Activity.class);
            startActivity(intent);
        }
        else if (id == R.id.endofreport) {
            Intent intent = new Intent(com.codeleven.joomerchant.activity.Homenewactivity.this, Endofreport_Activity.class);
            startActivity(intent);
        }
        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
    }
    class ViewPagerAdapter extends FragmentPagerAdapter {
        private final List<Fragment> mFragmentList = new ArrayList<>();
        private final List<String> mFragmentTitleList = new ArrayList<>();
        public ViewPagerAdapter(FragmentManager manager) {
            super(manager);
        }
        @Override
        public Fragment getItem(int position) {
            return mFragmentList.get(position);
        }

        @Override
        public int getCount() {
            return mFragmentList.size();
        }
        public void addFragment(Fragment fragment, String title) {
            mFragmentList.add(fragment);
            mFragmentTitleList.add(title);
        }
        private void removeCurrentItem(int pos) {
            Fragment fragment = mFragmentList.get(pos);
            mFragmentList.remove(fragment);
            mFragmentTitleList.remove(pos);
            adapter.notifyDataSetChanged();
        }
        @Override
        public CharSequence getPageTitle(int position) {
            return mFragmentTitleList.get(position);
        }
    }
    @Override
    public void onResume() {
        super.onResume();
//        Todo_Nidhi_hide_12/05
        new getpendingcheck().execute();
        new getorder().execute();
        new getbookingorder().execute();
    }
    @Override
    protected void onDestroy() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        super.onDestroy();
    }
    @Override
    public void onBackPressed() {
        new SmartDialogBuilder(com.codeleven.joomerchant.activity.Homenewactivity.this)
                .setSubTitle("Are you sure you want to exit?")
                .setCancalable(false)
                .setNegativeButtonHide(false)
                .setPositiveButton("Yes", new SmartDialogClickListener() {
                    @Override
                    public void onClick(SmartDialog smartDialog) {
                        finish();
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
                            finishAffinity();
                        }
                    }
                }).setNegativeButton("No", new SmartDialogClickListener() {
                    @Override
                    public void onClick(SmartDialog smartDialog) {
                        smartDialog.dismiss();
                    }
                }).build().show();
    }
}