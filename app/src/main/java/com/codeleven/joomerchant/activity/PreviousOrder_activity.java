package com.codeleven.joomerchant.activity;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Vibrator;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.airbnb.lottie.LottieAnimationView;
import com.codeleven.joomerchant.Adapter.ordrenewadapter;
import com.codeleven.joomerchant.Model.Order;
import com.codeleven.joomerchant.Model.getorderdatamodel;
import com.codeleven.joomerchant.Model.getorderlistmodel;
import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.database.Databasesql;
import com.codeleven.joomerchant.http.httprequest;
import com.codeleven.joomerchant.util.Session;
import com.codeleven.joomerchant.util.sessionUrl;
import com.google.gson.Gson;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class PreviousOrder_activity extends AppCompatActivity {
    private static final String ARG_SECTION_NUMBER = "section_number";
    private final int Order_ACTION = 1;
    private ListView OrderListView;
    private TextView tvNoOrders, text1,ntwrk;
    private ArrayList<Order> orders;
    private Vibrator v;
    private String resid;
    private String key10,key11;
    private CountDownTimer timer;

    ImageView back;

    Session session;

    public List<getorderdatamodel> datas = new ArrayList<>();
    getorderlistmodel urlmodell;
    List<com.codeleven.joomerchant.Model.url_model> url_model;
    String baseurll;
    Databasesql db;
    String  fontsizee,token;
    int urlid;
    private static final String DATABASE_NAME = "JOOAPP";
    SwipeRefreshLayout swipeRefreshLayout;
    private static final int DATABASE_VERSION = 2;
    LottieAnimationView pBar;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_previous);
        db = new Databasesql(PreviousOrder_activity.this, DATABASE_NAME, null, DATABASE_VERSION);
        Log.d("Reading: ", "Reading all contacts..");

        pBar = findViewById(R.id.progress_bar);
        pBar.setVisibility(View.VISIBLE);
        tvNoOrders = findViewById(R.id.tvNoOrders);

        url_model = db.geturlll();
        Log.d("qwe", url_model.toString());
        if(url_model.size()==0){
        }else {
            urlid = url_model.get(0).getId();
            baseurll  = url_model.get(0).getBaseurl();
            Log.d("baseurll",baseurll);
        }
        token= sessionUrl.getString("token","");
        OrderListView = (ListView) findViewById(R.id.OrderListView);
        back = findViewById(R.id.ivBack);

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(), Homenewactivity.class);
                startActivity(i);
            }
        });
        new getorder().execute();
        swipeRefreshLayout = findViewById(R.id.swipeRefresh);
        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                getOrderList();
            }
        });
        getOrderList();
    }
    private void getOrderList() {
        new AsyncTask<Void, Void, Void>() {
            @Override
            protected void onPreExecute() {
                super.onPreExecute();
            }

            @RequiresApi(api = Build.VERSION_CODES.O)
            @Override
            protected Void doInBackground(Void... voids) {
                httprequest sh = new httprequest();
                String url = baseurll + "merchant/merallorders";
                final String jsonStr = sh.makeServiceCall(url, token);

                if (jsonStr != null && !jsonStr.equals("error")) {
                    urlmodell = new Gson().fromJson(jsonStr, getorderlistmodel.class);
                    datas = urlmodell.getData();
                }
                return null;
            }

            @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
            @Override
            protected void onPostExecute(Void unused) {
                super.onPostExecute(unused);
                swipeRefreshLayout.setRefreshing(false); // stop animation

                if (datas != null) {

                    OrderListView.setAdapter(new ordrenewadapter(PreviousOrder_activity.this,
                            (ArrayList<getorderdatamodel>) datas, PreviousOrder_activity.this));
                }
            }
        }.execute();
    }
    private class getorder extends AsyncTask<Void, Void, Void> {
        protected void onProgressUpdate(Integer... progress) {
        }
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            pBar.setVisibility(View.VISIBLE);
        }
        @RequiresApi(api = Build.VERSION_CODES.O)
        @Override
        protected Void doInBackground(Void... params) {
            httprequest sh = new httprequest();
            String url = baseurll+"merchant/" +"merallorders";
            final String jsonStr = sh.makeServiceCall(url,token);
            if (jsonStr != null) {

                try {
                    JSONObject jsonObject = new JSONObject(jsonStr);
                    if (jsonObject.has("status") && jsonObject.getString("status").equals("no order")) {
                        Log.e("TAG", "No orders found");
                        datas = new ArrayList<>(); // Set empty list to avoid null pointer
                    } else {
                        urlmodell = new Gson().fromJson(jsonStr, getorderlistmodel.class);
                        datas = urlmodell.getData();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                /*if (jsonStr.equals("error")) {
                    Log.e("TAG", "doInBackground: " );
                } else {
                    urlmodell = new Gson().fromJson(jsonStr, getorderlistmodel.class);
                    datas = urlmodell.getData();
                }*/
            } else {
            }
            return null;
        }
        @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            if(datas == null || datas.size() == 0){
                tvNoOrders.setVisibility(View.VISIBLE);
                pBar.setVisibility(View.GONE);
                Log.i("TAG", "onPostExecute: ");
            }else{
                pBar.setVisibility(View.GONE);
                tvNoOrders.setVisibility(View.GONE);
                OrderListView.setAdapter(new ordrenewadapter(PreviousOrder_activity.this, (ArrayList<getorderdatamodel>) datas, PreviousOrder_activity.this));
            }
        }
    }
}
