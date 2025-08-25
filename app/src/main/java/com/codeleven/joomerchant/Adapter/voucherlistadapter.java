package com.codeleven.joomerchant.Adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.codeleven.joomerchant.Model.voucherdatamodel;
import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.activity.voucher_Detail_activity;
import com.codeleven.joomerchant.util.Constants;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class voucherlistadapter extends ArrayAdapter<voucherdatamodel> {

    private final ArrayList<voucherdatamodel> OrderList;
    private Activity activity;
    private final Activity activity1;
    private String check;
    private CountDownTimer timer;
    String Time;
    long minutes, seconds;
    Context context;
    private int lastAdded;

    public voucherlistadapter(Context context, ArrayList<voucherdatamodel> OrderList, Activity fragmentActivity) {
        super(context, com.codeleven.joomerchant.R.layout.custombokkingview);
        this.context = context;
        this.OrderList = OrderList;
        this.lastAdded = OrderList.size()-1;
        this.activity1 = fragmentActivity;
    }

    @Override
    public void add(voucherdatamodel object) {
        lastAdded = getCount();
        super.add(object);
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        final ViewHolder row;
        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(getContext());
            convertView = inflater.inflate(com.codeleven.joomerchant.R.layout.custombokkingview, parent, false);
            row = new ViewHolder();
            row.listlayout = (LinearLayout) convertView.findViewById(com.codeleven.joomerchant.R.id.list_orderid);
            row.OrderName = (TextView) convertView.findViewById(com.codeleven.joomerchant.R.id.name);
            row.orderno = (TextView) convertView.findViewById(com.codeleven.joomerchant.R.id.orderno);
            row.orderdate = (TextView) convertView.findViewById(com.codeleven.joomerchant.R.id.date);
            row.orderstatus = (TextView) convertView.findViewById(com.codeleven.joomerchant.R.id.status);
            row.guest = (TextView) convertView.findViewById(com.codeleven.joomerchant.R.id.guest);
            row.purchaes = (TextView) convertView.findViewById(com.codeleven.joomerchant.R.id.purchase);
            row.guest.setVisibility(View.GONE);

            convertView.setTag(row);
        }
        else {
            row = (ViewHolder) convertView.getTag();
        }

        voucherdatamodel order = OrderList.get(position);
        String ordername = order.getBookingName();
        String time = order.getDateCreated();
        String id = order.getBookingId();
        String status = order.getStatus();
        String purchasecode = order.getPurchasecode();

        Calendar c = Calendar.getInstance();
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String formattedDate = df.format(c.getTime());

        Date dateBefore = null;
        Date dateAfter=null;
        try {
            dateBefore = df.parse(time);
            dateAfter= df.parse(formattedDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }


        long difference = dateAfter.getTime() - dateBefore.getTime();
        float daysBetween = (difference / (1000*60*60*24));

        if(daysBetween > 60){
            row.orderstatus.setText("Expired");
            row.orderstatus.setBackgroundColor(Color.parseColor("#F86E49"));
        }else {
            row.orderstatus.setText(status);
        }

            if(status.equals("Pending")){
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
                row.orderstatus.setBackgroundResource(R.drawable.bg_pending);

            }
        }else {
                row.orderstatus.setBackgroundResource(R.drawable.bg_accepted);

        }

        row.OrderName.setText(ordername);
        row.orderno.setText("Voucher no : "+id);
        row.orderdate.setText(time);
        row.purchaes.setText(purchasecode);


        row.listlayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Constants.alramstart=true;
                voucherdatamodel order = OrderList.get(position);
                String id = order.getBookingId();
                Intent intent = new Intent(context, voucher_Detail_activity.class);
                intent.putExtra("Voucherorderid",id);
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
    public void insert(voucherdatamodel object, int index) {
        lastAdded = index;
        super.insert(object, index);
    }

    private static class ViewHolder {
        public LinearLayout listlayout;
        public TextView OrderName,orderno,orderdate,orderstatus,guest,purchaes;

    }

    public voucherdatamodel getLastOrder(){
        return OrderList.get(OrderList.size() - 1);
    }

}

