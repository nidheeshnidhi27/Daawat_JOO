package com.codeleven.joomerchant.fragment;

import android.content.Context;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import com.codeleven.joomerchant.Adapter.Dinein_history_adpeter;
import com.codeleven.joomerchant.Model.Order;
import com.codeleven.joomerchant.Model.getorderdatamodel;
import com.codeleven.joomerchant.Model.getorderlistmodel;
import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.http.httprequest;
import com.codeleven.joomerchant.util.Session;
import com.codeleven.joomerchant.util.sessionUrl;
import com.google.gson.Gson;
//import com.onesignal.OSPermissionSubscriptionState;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;


public class Dine_Fragment extends Fragment {

    private static final String ARG_SECTION_NUMBER = "section_number";
    private final int Order_ACTION = 1;
    private ListView OrderListView;
    private TextView text1, ntwrk;
    private ArrayList<Order> orders;
    private Vibrator v;
    private String resid;
    private CountDownTimer timerss;

    Session session;
    Timer timer, timerstop;
    public List<getorderdatamodel> datas = new ArrayList<>();
    getorderlistmodel urlmodell;

    String res,token;
    String deviceid;

//    OSPermissionSubscriptionState sts;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View rootView = inflater.inflate(R.layout.fragment_main, container, false);

        session = new Session(getContext());
        HashMap<String, String> user = session.getEmployeeDetails();
        text1 = (TextView) rootView.findViewById(R.id.textView1);
        ntwrk = (TextView) rootView.findViewById(R.id.netwrk);
        token= sessionUrl.getString("token","");
        OrderListView = (ListView) rootView.findViewById(R.id.OrderListView);

        v = (Vibrator) getActivity().getSystemService(Context.VIBRATOR_SERVICE);


        new getorder().execute();
        return rootView;

    }






    private class getpendingcheck extends AsyncTask<Void, Void, Void> {
        protected void onProgressUpdate(Integer... progress) {
        }
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }
        @RequiresApi(api = Build.VERSION_CODES.O)
        @Override
        protected Void doInBackground(Void... params) {
            httprequest sh = new httprequest();
            String url = "URL_PENDING_DINE_CHECK";
            final String jsonStr = sh.makeServiceCall(url,token);

            if (jsonStr != null) {
                if (jsonStr.equals("error")) {
                } else {
                    JSONObject resObj = null;
                    try {
                        resObj = new JSONObject(jsonStr);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    res = resObj.optString("value");
                }


            } else {

            }

            return null;
        }

        @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);

            if(res.equals("1")){

                try {
                    Uri notification = Uri.parse("android.resource://" + getContext().getPackageName() + "/" + R.raw.ring);
                    Ringtone r = RingtoneManager.getRingtone(getContext(), notification);
                    r.play();
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }else {
                timerss.onFinish();
                timerss.cancel();
            }


        }
    }




    private class getorder extends AsyncTask<Void, Void, Void> {


        protected void onProgressUpdate(Integer... progress) {
        }
        @Override
        protected void onPreExecute() {
            super.onPreExecute();
        }
        @RequiresApi(api = Build.VERSION_CODES.O)
        @Override
        protected Void doInBackground(Void... params) {
            httprequest sh = new httprequest();
            String url = "URL_GETALL_DINE_ORDER";
            final String jsonStr = sh.makeServiceCall(url,token);
            if (jsonStr != null) {
                if (jsonStr.equals("error")) {
                } else {
                    urlmodell = new Gson().fromJson(jsonStr, getorderlistmodel.class);
                    datas = urlmodell.getData();
                }
            } else {
            }
            return null;
        }

        @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            if (datas == null) {


            } else {

                OrderListView.setAdapter(new Dinein_history_adpeter(getActivity(), (ArrayList<getorderdatamodel>) datas, getActivity()));
            }
        }
    }

    @Override
    public void onResume() {
        super.onResume();

    }


    @Override
    public void onPause() {
        super.onPause();

    }





    private void checknetwork() {
        ConnectivityManager ConnectionManager=(ConnectivityManager)getContext().getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo networkInfo=ConnectionManager.getActiveNetworkInfo();
        if(networkInfo != null && networkInfo.isConnected()==true )
        {
            ntwrk.setVisibility(View.GONE);

        }
        else
        {
            ntwrk.setVisibility(View.VISIBLE);
            ntwrk.setText("Network Not Available,Please check your internet connection");
            try {
                Uri notification = Uri.parse("android.resource://" + getContext().getPackageName() + "/" + R.raw.notify);
                Ringtone r = RingtoneManager.getRingtone(getContext(), notification);
                r.play();
            } catch (Exception e) {
                e.printStackTrace();
            }

        }
    }





}
