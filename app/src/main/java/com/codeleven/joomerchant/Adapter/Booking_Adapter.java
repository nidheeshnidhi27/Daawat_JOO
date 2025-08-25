package com.codeleven.joomerchant.Adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.codeleven.joomerchant.Model.bookingdatamodel;
import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.activity.bookingdetailsActivity;
import com.codeleven.joomerchant.util.Constants;

import java.util.ArrayList;

public class Booking_Adapter extends  RecyclerView.Adapter<Booking_Adapter.ViewHolder>{

    private final ArrayList<bookingdatamodel> OrderList;
    Context context;
    private final Activity activity1;
    private int lastAdded;
    private final LayoutInflater inflater;

    public Booking_Adapter(Context context, ArrayList<bookingdatamodel> OrderList, Activity fragmentActivity) {

        this.context = context;
        this.OrderList = OrderList;
        this.lastAdded = OrderList.size()-1;
        this.activity1 = fragmentActivity;
        this.inflater = LayoutInflater.from(context.getApplicationContext());
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View listItem= layoutInflater.inflate(R.layout.custombokkingview, parent, false);
        ViewHolder viewHolder = new ViewHolder(listItem);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, @SuppressLint("RecyclerView") int position) {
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
            holder.orderno.setText(Html.fromHtml(first + next));

        }else {
            holder.orderno.setText("Booking ID :"+id);
        }
        if(bookingexpired==1){
            String first = "Expired";
            holder.exp.setText(Html.fromHtml(first));

        }else {
            holder.exp.setText("");
        }

        if(status.equals("pending")){
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
                holder.orderstatus.setTextColor(context.getResources().getColor(R.color.pending_txt));
//                holder.orderstatus.setBackgroundResource(R.drawable.bg_pending);
            }
        }else if(status.equals("approved")){
            holder.orderstatus.setTextColor(context.getResources().getColor(R.color.green_color_2));
//            holder.orderstatus.setBackgroundResource(R.drawable.bg_accepted);
        }else if(status.equals("rejected")){
            holder.orderstatus.setTextColor(context.getResources().getColor(R.color.reject_txt));
//            holder.orderstatus.setBackgroundResource(R.drawable.bg_reject);
        }

        holder.OrderName.setText(ordername);
        holder.orderstatus.setText(status);
        holder.orderdate.setText(date/*+"  "+time*/);
        holder.orderTime.setText(time);
        holder.guest.setText("Total Guest : "+noofguest);

        holder.listlayout.setOnClickListener(new View.OnClickListener() {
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
    }
    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public int getItemViewType(int position) {
        return position;
    }
    @Override
    public int getItemCount() {
        return OrderList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public LinearLayout listlayout;
        public TextView OrderName,orderno,orderdate,orderstatus,guest,exp, orderTime;

        public ViewHolder(View itemView) {
            super(itemView);
            this.listlayout = (LinearLayout) itemView.findViewById(R.id.list_orderid);
            this.OrderName = (TextView) itemView.findViewById(R.id.name);
            this.orderno = (TextView) itemView.findViewById(R.id.orderno);
            this.orderdate = (TextView) itemView.findViewById(R.id.date);
            this.orderTime = (TextView) itemView.findViewById(R.id.time);
            this.orderstatus = (TextView) itemView.findViewById(R.id.status);
            this.guest = (TextView) itemView.findViewById(R.id.guest);
            this.exp = (TextView) itemView.findViewById(R.id.expired);
        }
    }
}
