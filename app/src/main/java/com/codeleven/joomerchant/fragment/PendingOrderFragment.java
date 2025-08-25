package com.codeleven.joomerchant.fragment;

import android.app.Activity;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import com.codeleven.joomerchant.Adapter.ordrenewadapter;
import com.codeleven.joomerchant.Model.getorderdatamodel;
import com.codeleven.joomerchant.Model.getorderlistmodel;
import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.activity.Homenewactivity;
import com.codeleven.joomerchant.database.Databasesql;
import com.codeleven.joomerchant.http.httprequest;
import com.codeleven.joomerchant.util.Session;
import com.codeleven.joomerchant.util.sessionUrl;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class PendingOrderFragment extends Fragment implements Homenewactivity.OnDataPassedListener {

    private static ListView OrderListView;

    Session session;
    public static List<getorderdatamodel> datas = new ArrayList<>();
    static getorderlistmodel urlmodell;


    List<com.codeleven.joomerchant.Model.url_model> url_model;
    String baseurll,token;
    Databasesql db;

    int urlid;
    private static final String DATABASE_NAME = "JOOAPP";
    private static final int DATABASE_VERSION = 2;


@Override
public void onAttach(Activity activity) {
    super.onAttach(activity);
    try {
        ((Homenewactivity) activity).setListener(this);
    } catch (ClassCastException e) {
        Log.e("ghd", e.toString());
    }
}

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View rootView = inflater.inflate(R.layout.fragment_main, container, false);

        session = new Session(getContext());
        HashMap<String, String> user = session.getEmployeeDetails();

        OrderListView = (ListView) rootView.findViewById(R.id.OrderListView);
        token= sessionUrl.getString("token","");
        db = new Databasesql(getActivity(), DATABASE_NAME, null, DATABASE_VERSION);
        Log.d("Reading: ", "Reading all contacts..");
        url_model = db.geturlll();
        Log.d("qwe", url_model.toString());
        if(url_model.size()==0){
        }else {
            urlid = url_model.get(0).getId();
            baseurll  = url_model.get(0).getBaseurl();
            Log.d("baseurll",baseurll);
        }

        new getorder().execute();
        return rootView;

    }
    @Override
    public void onDataPassed(List<getorderdatamodel> data) {

        if (getActivity() != null) {
            OrderListView.setAdapter(new ordrenewadapter(getActivity(), (ArrayList<getorderdatamodel>) data, getActivity()));
        }
        OrderListView.setAdapter(new ordrenewadapter(getActivity(), (ArrayList<getorderdatamodel>) data, getActivity()));
    }

    public  class getorder extends AsyncTask<Void, Void, Void> {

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
//            String url = URL_GETTODAY_ORDER;
            String url = baseurll+"merchant/" +"mertodayorders";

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

                OrderListView.setAdapter(new ordrenewadapter(getActivity(), (ArrayList<getorderdatamodel>) datas, getActivity()));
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
