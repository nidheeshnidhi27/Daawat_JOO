package com.codeleven.joomerchant.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.airbnb.lottie.LottieAnimationView;
import com.codeleven.joomerchant.Adapter.Booking_Adapter;
import com.codeleven.joomerchant.Model.bookingdatamodel;
import com.codeleven.joomerchant.Model.bookingmodel;
import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.activity.Homenewactivity;
import com.codeleven.joomerchant.activity.bookingModelActivity;
import com.codeleven.joomerchant.database.Databasesql;
import com.codeleven.joomerchant.http.httprequest;
import com.codeleven.joomerchant.util.Session;
import com.codeleven.joomerchant.util.sessionUrl;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class BookingOrderFragment extends Fragment implements Homenewactivity.OnDatabookingPassedListener {
    private RecyclerView OrderListView;// Declare SwipeRefreshLayout
    Session session;
    public List<bookingdatamodel> datas = new ArrayList<>();
    bookingmodel urlmodell;
    List<com.codeleven.joomerchant.Model.url_model> url_model;
    String baseurll;
    Databasesql db;
    String fontsizee, token;
    int urlid;
    private static final String DATABASE_NAME = "JOOAPP";
    private static final int DATABASE_VERSION = 2;
    Booking_Adapter adapter;
    SwipeRefreshLayout swipeRefreshLayout;

    @Override
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof Homenewactivity) {
            ((Homenewactivity) activity).setbookingListener(this);
        } else {
            Log.e("ghd", "Activity is not instance of Homenewactivity, it's: " + activity.getClass().getSimpleName());
        }
    }

    @SuppressLint("MissingInflatedId")
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View rootView = inflater.inflate(R.layout.bookingfragment, container, false);
        session = new Session(getContext());
        HashMap<String, String> user = session.getEmployeeDetails();

        swipeRefreshLayout = rootView.findViewById(R.id.swipeRefreshLayout);

        swipeRefreshLayout.setOnRefreshListener(() -> {
            // Trigger refresh
            new getorder().execute();
        });

        OrderListView = rootView.findViewById(R.id.OrdersList);
        token = sessionUrl.getString("token", "");
        db = new Databasesql(getActivity(), DATABASE_NAME, null, DATABASE_VERSION);
        Log.d("Reading: ", "Reading all contacts..");
        url_model = db.geturlll();
        Log.d("qwe", url_model.toString());
        if (url_model.size() == 0) {
        } else {
            urlid = url_model.get(0).getId();
            baseurll = url_model.get(0).getBaseurl();
            Log.d("baseurll", baseurll);
        }
        // Set up RecyclerView
        OrderListView.setHasFixedSize(true);
        OrderListView.setLayoutManager(new LinearLayoutManager(getContext()));
        OrderListView.setAdapter(adapter);
        // Fetch the data initially
        new getorder().execute();
        return rootView;
    }
    @Override
    public void onDatabookingPassed(List<bookingdatamodel> data) {
        OrderListView.setAdapter(new Booking_Adapter(getActivity(), (ArrayList<bookingdatamodel>) data, getActivity()));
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
            String url = baseurll + "merchant/" + "merpendingbooking";
            final String jsonStr = sh.makeServiceCall(url, token);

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

            // Stop swipe refresh animation
            if (swipeRefreshLayout != null && swipeRefreshLayout.isRefreshing()) {
                swipeRefreshLayout.setRefreshing(false);
            }

            if (getActivity() != null && getActivity() instanceof bookingModelActivity) {
                ((bookingModelActivity) getActivity()).hideProgressBar();
                ((bookingModelActivity) getActivity()).stopRefreshing();
            }


            if (datas != null && !datas.isEmpty()) {
                if (getActivity() != null && getActivity() instanceof bookingModelActivity) {
                    ((bookingModelActivity) getActivity()).tvNoBookings.setVisibility(View.GONE);
                }
                OrderListView.setAdapter(new Booking_Adapter(getActivity(), (ArrayList<bookingdatamodel>) datas, getActivity()));
            } else {
//                Toast.makeText(getContext(), "No Pending Booking Order1", Toast.LENGTH_SHORT).show();
                // You may want to clear the adapter or show an empty view here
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
