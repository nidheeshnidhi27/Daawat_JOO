package com.codeleven.joomerchant.fragment;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Vibrator;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import com.codeleven.joomerchant.Adapter.paynowadpter;
import com.codeleven.joomerchant.Model.Order;
import com.codeleven.joomerchant.Model.getorderdatamodel;
import com.codeleven.joomerchant.Model.getorderlistmodel;
import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.database.Databasesql;
import com.codeleven.joomerchant.http.httprequest;
import com.codeleven.joomerchant.util.Session;
import com.codeleven.joomerchant.util.sessionUrl;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PaynowDinein_fragment extends Fragment {

    private static final String ARG_SECTION_NUMBER = "section_number";
    private final int Order_ACTION = 1;
    private ListView OrderListView;
    private ArrayList<Order> orders;
    private Vibrator v;
    private String resid;
    private CountDownTimer timerss;

        Session session;
        public List<getorderdatamodel> datas = new ArrayList<>();
        getorderlistmodel urlmodell;

    String res;
    String deviceid;
        List<com.codeleven.joomerchant.Model.url_model> url_model;
        String baseurll,token;
        Databasesql db;
        String  fontsizee;
        int urlid;
        private static final String DATABASE_NAME = "JOOAPP";
        private static final int DATABASE_VERSION = 2;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View rootView = inflater.inflate(R.layout.fragment_main, container, false);

        session = new Session(getContext());
        HashMap<String, String> user = session.getEmployeeDetails();

        token= sessionUrl.getString("token","");
        OrderListView = (ListView) rootView.findViewById(R.id.OrderListView);

        v = (Vibrator) getActivity().getSystemService(Context.VIBRATOR_SERVICE);

        db = new Databasesql(getActivity(), DATABASE_NAME, null, DATABASE_VERSION);
        Log.d("Reading: ", "Reading all contacts..");
        url_model = db.geturlll();
        Log.d("qwe", url_model.toString());
        if(url_model.size()==0){
        }else {
            urlid = url_model.get(0).getId();
            baseurll  = url_model.get(0).getBaseurl();
//            fontsizee = url_model.get(0).getFontsize();
            Log.d("baseurll",baseurll);
        }
        new getorder().execute();
        return rootView;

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
            String url =baseurll+"merchant/"+"merpallorders";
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

                OrderListView.setAdapter(new paynowadpter(getActivity(), (ArrayList<getorderdatamodel>) datas, getActivity()));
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


}

