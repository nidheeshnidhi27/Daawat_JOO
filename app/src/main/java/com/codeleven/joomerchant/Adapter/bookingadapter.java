package com.codeleven.joomerchant.Adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.CountDownTimer;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.codeleven.joomerchant.Model.bookingdatamodel;
import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.activity.bookingdetailsActivity;
import com.codeleven.joomerchant.util.Constants;

import java.util.ArrayList;
import java.util.List;

public class bookingadapter extends ArrayAdapter<bookingdatamodel> {

    private final ArrayList<bookingdatamodel> OrderList;
    private Activity activity;
    private final Activity activity1;
    private String check;
    private CountDownTimer timer;
    String Time;
    long minutes, seconds;
    Context context;
    private int lastAdded;

    public bookingadapter(Context context, ArrayList<bookingdatamodel> OrderList, Activity fragmentActivity) {
        super(context, R.layout.custombokkingview);
        this.context = context;
        this.OrderList = OrderList;
        this.lastAdded = OrderList.size()-1;
        this.activity1 = fragmentActivity;
    }
    public void updateData(List<bookingdatamodel> newData) {
        this.OrderList.clear();
        this.OrderList.addAll(newData);
        notifyDataSetChanged();
    }



    @Override
    public void add(bookingdatamodel object) {
        lastAdded = getCount();
        super.add(object);
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        final ViewHolder row;
//        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(getContext());
            convertView = inflater.inflate(R.layout.custombokkingview, parent, false);
            row = new ViewHolder();
            row.listlayout = (LinearLayout) convertView.findViewById(R.id.list_orderid);
            row.OrderName = (TextView) convertView.findViewById(R.id.name);
            row.orderno = (TextView) convertView.findViewById(R.id.orderno);
            row.orderdate = (TextView) convertView.findViewById(R.id.date);
            row.orderstatus = (TextView) convertView.findViewById(R.id.status);
            row.guest = (TextView) convertView.findViewById(R.id.guest);
            row.exp = (TextView) convertView.findViewById(R.id.expired);

            convertView.setTag(row);
//        }
//        else {
//            row = (ViewHolder) convertView.getTag();
//        }

        bookingdatamodel order = OrderList.get(position);
        String ordername = order.getBookingName();
        String time = order.getBookingTime();
        String id = order.getBookingId();
        String date = order.getDateBooking();
        String noofguest = order.getNumberGuest();
        String status = order.getStatus();
        String bookingtype = order.getBook_type();
        int bookingexpired = order.getExpired();


        if(bookingtype.equals("yes")){

            String first = "Booking ID :"+id;
            String next = "<font color='#F86E49'> *** </font>";
            row.orderno.setText(Html.fromHtml(first + next));

        }else {
            row.orderno.setText("Booking ID :"+id);

        }

        if(bookingexpired==1){
            String first = "Expired";
            row.exp.setText(Html.fromHtml(first));

        }else {
        }

        if(status.equals("pending")){
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
                row.orderstatus.setBackgroundResource(R.drawable.bg_pending);

            }
        }else if(status.equals("approved")){
            row.orderstatus.setBackgroundResource(R.drawable.bg_accepted);

        }else if(status.equals("rejected")){
            row.orderstatus.setBackgroundResource(R.drawable.bg_reject);

        }

        row.OrderName.setText(ordername);
        row.orderstatus.setText(status);
        row.orderdate.setText(date+time);
        row.guest.setText(noofguest);




        row.listlayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Constants.alramstart=true;
                bookingdatamodel order = OrderList.get(position);
                String id = order.getBookingId();
                Intent intent = new Intent(context, bookingdetailsActivity.class);
                intent.putExtra("bookingorderid",id);

                context.startActivity(intent);
            }
        });


        return convertView;
    }

    @Override
    public int getCount() {
        return OrderList.size();
    }

    @Override
    public void insert(bookingdatamodel object, int index) {
        lastAdded = index;
        super.insert(object, index);
    }

    private static class ViewHolder {
        public LinearLayout listlayout;
        public TextView OrderName,orderno,orderdate,orderstatus,guest,exp;

    }

    public bookingdatamodel getLastOrder(){
        return OrderList.get(OrderList.size() - 1);
    }

}

