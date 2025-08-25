package com.codeleven.joomerchant.Adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.codeleven.joomerchant.Model.getorderdatamodel;
import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.activity.Order_Detail_New_activity;
import com.codeleven.joomerchant.util.Constants;

import java.util.ArrayList;
import java.util.Collections;

public class pendingorderadpter extends ArrayAdapter<getorderdatamodel> {

    private final ArrayList<getorderdatamodel> OrderList;
    private Activity activity;
    private Activity activity1;
    private String check;
    private CountDownTimer timer;
    String Time;
    Context context;
    long minutes, seconds;
    private int lastAdded;

    public pendingorderadpter(Context context, ArrayList<getorderdatamodel> OrderList, Activity fragmentActivity) {
        super(context, R.layout.customlistvieew);
        this.context = context;
        this.OrderList = OrderList;
        this.lastAdded = OrderList.size()-1;
        this.activity1 = fragmentActivity;
        Collections.reverse(OrderList);
    }

    public pendingorderadpter(Activity activity, ArrayList<getorderdatamodel> OrderList) {
        super(activity, R.layout.customlistvieew);
        this.activity = activity;
        this.OrderList = OrderList;
        this.check = check;
    }

    @Override
    public void add(getorderdatamodel object) {
        lastAdded = getCount();
        super.add(object);
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        final ViewHolder row;
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(getContext());
            convertView = inflater.inflate(R.layout.customlistvieew, parent, false);
            row = new ViewHolder();
            row.listlayout = (LinearLayout) convertView.findViewById(R.id.list_orderid);
            row.OrderName = (TextView) convertView.findViewById(R.id.name);
            row.orderno = (TextView) convertView.findViewById(R.id.orderno);
            row.orderdate = (TextView) convertView.findViewById(R.id.date);
            row.ordertime = (TextView) convertView.findViewById(R.id.time);
            row.orderstatus = (TextView) convertView.findViewById(R.id.status);
            row.orderamount = (TextView) convertView.findViewById(R.id.amount);

            convertView.setTag(row);
        }
        else {
            row = (ViewHolder) convertView.getTag();
        }

        getorderdatamodel order = OrderList.get(position);
        String ordername = order.getFirstname();
        String time = order.getOrdertime();
        String id = order.getOrderid();
        String amount = order.getTotal();
        String last = order.getLastname();


        double num = Double.valueOf(amount);
        double roundOff = (double) Math.round(num * 100) / 100;
        row.orderstatus.setBackgroundResource(R.drawable.bg_pending);

        row.orderstatus.startAnimation(AnimationUtils.loadAnimation(context, R.anim.blink));


        row.OrderName.setText(ordername);
        row.orderno.setText("orderno : "+id);
        row.orderstatus.setText("pending");
        row.orderdate.setText(time);
        row.orderamount.setText("$ " +roundOff);



        row.listlayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Constants.alramstart=true;
                getorderdatamodel order = OrderList.get(position);
                String id = order.getOrderid();
                String memberid = order.getMemberid();
                Intent intent = new Intent(context, Order_Detail_New_activity.class);
                intent.putExtra("orderid",id);
                intent.putExtra("memberid",memberid);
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
    public void insert(getorderdatamodel object, int index) {
        lastAdded = index;
        super.insert(object, index);
    }

    private static class ViewHolder {
        public LinearLayout listlayout;
        public TextView OrderName,orderno,orderdate,ordertime,orderstatus,orderamount;

    }

    public getorderdatamodel getLastOrder(){
        return OrderList.get(OrderList.size() - 1);
    }

}

