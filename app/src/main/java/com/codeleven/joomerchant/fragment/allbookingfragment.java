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
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.codeleven.joomerchant.Adapter.Booking_Adapter;
import com.codeleven.joomerchant.Model.Order;
import com.codeleven.joomerchant.Model.bookingdatamodel;
import com.codeleven.joomerchant.Model.bookingmodel;
import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.activity.bookingModelActivity;
import com.codeleven.joomerchant.database.Databasesql;
import com.codeleven.joomerchant.http.httprequest;
import com.codeleven.joomerchant.util.Session;
import com.codeleven.joomerchant.util.sessionUrl;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class allbookingfragment extends Fragment {
    private static final String ARG_SECTION_NUMBER = "section_number";
    private final int Order_ACTION = 1;
    private RecyclerView OrderListView;
    private TextView text1;
    private ArrayList<Order> orders;
    private Vibrator v;
    private String resid;
    private String key10,key11;
    private CountDownTimer timer;
    Session session;
    public List<bookingdatamodel> datas = new ArrayList<>();
    bookingmodel urlmodell;
    Booking_Adapter adapter;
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

        View rootView = inflater.inflate(R.layout.bookingfragment, container, false);

        session = new Session(getContext());
        HashMap<String, String> user = session.getEmployeeDetails();
        text1=(TextView) rootView.findViewById(R.id.textView1);
        OrderListView = rootView.findViewById(R.id.OrdersList);
        token= sessionUrl.getString("token","");
        v = (Vibrator)getActivity().getSystemService(Context.VIBRATOR_SERVICE);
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
        OrderListView.setHasFixedSize(true);
        OrderListView.setLayoutManager(new LinearLayoutManager(getContext()));
        OrderListView.setAdapter(adapter);
        new getorder().execute();
        return  rootView;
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
            String url = baseurll+"merchant/"+"merallbooking";
            final String jsonStr = sh.makeServiceCall(url,token);

            if (jsonStr != null) {
                if (jsonStr.equals("error")) {
                } else {

                    urlmodell = new Gson().fromJson(jsonStr, bookingmodel.class);
                    datas = urlmodell.getData();
                }
            } else {
            }
            return null;
        }

        @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            if (getActivity() != null && getActivity() instanceof bookingModelActivity) {
                ((bookingModelActivity) getActivity()).hideProgressBar();
                ((bookingModelActivity) getActivity()).stopRefreshing();
            }

            /*if(datas==null || datas.size() == 0){
                if (getActivity() != null && getActivity() instanceof bookingModelActivity) {
                    ((bookingModelActivity) getActivity()).tvNoBookings.setVisibility(View.VISIBLE);
                }
            }*/

            if(datas==null || datas.size() == 0){
                if (getActivity() != null && getActivity() instanceof bookingModelActivity) {
                    ((bookingModelActivity) getActivity()).tvNoBookings.setVisibility(View.VISIBLE);
                }
//                Toast.makeText(getContext(),  "No Booking Order1" , Toast.LENGTH_SHORT).show();
            }else{
//                ((bookingModelActivity) getActivity()).tvNoBookings.setVisibility(View.GONE);
//                ((bookingModelActivity) getActivity()).pBarBooking.setVisibility(View.GONE);
                OrderListView.setAdapter(new Booking_Adapter(getActivity(), (ArrayList<bookingdatamodel>) datas,getActivity()));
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
