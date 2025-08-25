package com.codeleven.joomerchant.Adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.codeleven.joomerchant.Model.Addon;
import com.codeleven.joomerchant.Model.orderdetailmodel;
import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.activity.Order_Detail_New_activity;

import java.util.ArrayList;
import java.util.List;

public class detailadpter extends  RecyclerView.Adapter<detailadpter.ViewHolder>{

    private final ArrayList<orderdetailmodel> OrderList;
    //    private final  ArrayList<List<popaddaon>>addonlist;
    private final Activity activity;
    private String catt,itenam,ammt,ttamt,qua;

    private final LayoutInflater inflater;
    String datasit,addonamttt;
    List<String[]> A = new ArrayList<String[]>();
    ppopadpter adapter;
    String a,test;
    double QuantyInt,subtotal,addonqua,addontotal,addonamt;

    public detailadpter(Order_Detail_New_activity order_detail_new_activity, ArrayList<orderdetailmodel> OrderList) {
        this.activity = order_detail_new_activity;
        this.inflater = LayoutInflater.from(activity.getApplicationContext());
        this.OrderList = OrderList;
//        this.addonlist = addonlist;


    }

//    public detailadpter(Order_Detail_New_activity order_detail_new_activity, ArrayList<orderdetailmodel> itemsorder,ArrayList<popaddaon> addonlist) {
//    }


    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View listItem= layoutInflater.inflate(R.layout.customorderdetail, parent, false);
        ViewHolder viewHolder = new ViewHolder(listItem);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        orderdetailmodel order = OrderList.get(position);

        String itemName = order.getItem();
        String otherInfo = order.getOther(); // assuming you have this
        String itemDisplay = itemName;


        double price = Double.parseDouble(order.getAmount());
        int qty = Integer.parseInt(order.getQuantity());
        double total = price * qty;

        holder.itemname.setText(qty + " x " + itemDisplay);
        holder.totalamt.setText("£" + price );

        // Addons
        List<Addon> addons = order.getAddon();
        if (addons != null && !addons.isEmpty() && !addons.get(0).getAdName().isEmpty()) {
            holder.addon.setVisibility(View.VISIBLE);
            holder.addonamt.setVisibility(View.VISIBLE);

            StringBuilder addonNames = new StringBuilder();
            StringBuilder addonAmounts = new StringBuilder();

            for (Addon ad : addons) {
                double adPrice = Double.parseDouble(ad.getAdPrice());
                int adQty = Integer.parseInt(ad.getAdQty());
                double adTotal = adPrice * adQty;

                // Left side: name
                addonNames.append(ad.getAdQty()).append("x ").append(ad.getAdName()).append("\n");

                // Right side: amount
                addonAmounts.append("£").append(adTotal).append("\n");
            }

            holder.addon.setText(addonNames.toString().trim());
            holder.addonamt.setText(addonAmounts.toString().trim());
        } else {
            holder.addon.setVisibility(View.GONE);
            holder.addonamt.setVisibility(View.GONE);
        }
        if (otherInfo != null && !otherInfo.isEmpty()) {
            holder.mNote.setText("Note : "+otherInfo);
        }

    }


    @Override
    public int getItemCount() {
        return OrderList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public TextView cat;
        public TextView itemname, mNote;
        public TextView amt;
        public TextView totalamt;
        public TextView addon;
        public TextView addonamt;
        private RecyclerView ordersListView;
        public ViewHolder(View itemView) {
            super(itemView);
            this.cat = (TextView) itemView.findViewById(R.id.catgs);
            this.itemname = (TextView) itemView.findViewById(R.id.itemna);
            this.amt = (TextView) itemView.findViewById(R.id.price);
            this.totalamt = (TextView) itemView.findViewById(R.id.totalamt);
            this.addon = (TextView) itemView.findViewById(R.id.maddonnn);
            this.addonamt = (TextView) itemView.findViewById(R.id.maddamt);
            this.ordersListView = (RecyclerView) itemView.findViewById(R.id.OrdersList);
            this.mNote = itemView.findViewById(R.id.mNote);
        }
    }
}
