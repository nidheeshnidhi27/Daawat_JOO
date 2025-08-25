package com.codeleven.joomerchant.fragment;

import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;

import com.codeleven.joomerchant.Adapter.voucherlistadapter;
import com.codeleven.joomerchant.Model.voucherdatamodel;
import com.codeleven.joomerchant.Model.voucherlistmodel;
import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.activity.Voucher_Model_Activity;
import com.codeleven.joomerchant.activity.bookingModelActivity;
import com.codeleven.joomerchant.database.Databasesql;
import com.codeleven.joomerchant.http.httprequest;
import com.codeleven.joomerchant.util.Session;
import com.codeleven.joomerchant.util.sessionUrl;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class voucher_Fragment extends Fragment {

    Session session;
    private String resid;
    private TextView text1;
    private ListView OrderListView;

    public List<voucherdatamodel> datas = new ArrayList<>();
    voucherlistmodel urlmodell;
    List<com.codeleven.joomerchant.Model.url_model> url_model;
    String baseurll;
    Databasesql db;
    String  fontsizee,token;
    int urlid;
    private static final String DATABASE_NAME = "JOOAPP";
    private static final int DATABASE_VERSION = 2;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_main, container, false);
        session = new Session(getContext());
        HashMap<String, String> user = session.getEmployeeDetails();

        text1 = (TextView) rootView.findViewById(R.id.textView1);
        OrderListView = (ListView) rootView.findViewById(R.id.OrderListView);
        text1.setVisibility(View.GONE);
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
        new getvoucher().execute();
        return rootView;
    }

    private class getvoucher extends AsyncTask<Void, Void, Void> {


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
            String url = baseurll+"merchant/"+"merpendingvoucher" ;
            final String jsonStr = sh.makeServiceCall(url,token);

            if (jsonStr != null) {
                if (jsonStr.equals("error")) {
                    if (getActivity() != null && getActivity() instanceof Voucher_Model_Activity) {
                        ((Voucher_Model_Activity) getActivity()).hideProgressBar();
                    }
                } else {

                    urlmodell = new Gson().fromJson(jsonStr, voucherlistmodel.class);
                    datas = urlmodell.getData();
                }


            } else {

            }

            return null;
        }

        @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            if (getActivity() != null && getActivity() instanceof Voucher_Model_Activity) {
                ((Voucher_Model_Activity) getActivity()).hideProgressBar();
            }
            if (datas == null) {
                if (getActivity() != null && getActivity() instanceof Voucher_Model_Activity) {
                    ((Voucher_Model_Activity) getActivity()).tvNoVoucher.setVisibility(View.VISIBLE);
                }

            } else {
                OrderListView.setAdapter(new voucherlistadapter(getActivity(), (ArrayList<voucherdatamodel>) datas, getActivity()));
            }
        }
    }

}
