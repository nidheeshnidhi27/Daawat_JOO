package com.codeleven.joomerchant.Adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.codeleven.joomerchant.Model.popaddaon;
import com.codeleven.joomerchant.R;

import java.util.ArrayList;
import java.util.List;

public class ppopadpter  extends  RecyclerView.Adapter<ppopadpter.ViewHolder>{

//    private final ArrayList<orderdetailmodel> OrderList;
    private final ArrayList<popaddaon> addonlist;
    private final Activity activity;
    private String catt,itenam,ammt,ttamt,qua;

    private final LayoutInflater inflater;
    String datasit,addonamttt;
    List<String[]> A = new ArrayList<String[]>();

    int pos=0;

    String a,test;
    double QuantyInt,subtotal,addonqua,addontotal,addonamt;

    public ppopadpter(Activity order_detail_new_activity, ArrayList<popaddaon> addonlist,int pos) {
        this.activity = order_detail_new_activity;
        this.inflater = LayoutInflater.from(activity.getApplicationContext());

        this.addonlist = addonlist;
        this.pos = pos;
    }

//    public detailadpter(Order_Detail_New_activity order_detail_new_activity, ArrayList<orderdetailmodel> itemsorder,ArrayList<popaddaon> addonlist) {
//    }


    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View listItem= layoutInflater.inflate(R.layout.customorderdetailnew, parent, false);
        ViewHolder viewHolder = new ViewHolder(listItem);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
//        orderdetailmodel orderlist = OrderList.get(position);

        popaddaon popaddaon = addonlist.get(pos);


        holder.addon.setText(popaddaon.getAddonqty() + " X " + popaddaon.getAddoname());
        holder.addonamt.setText(popaddaon.getAddonprice());


    }

    @Override
    public int getItemCount() {
        return addonlist.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        public TextView addon;
        public TextView addonamt;

        public ViewHolder(View itemView) {
            super(itemView);

            this.addon = (TextView) itemView.findViewById(R.id.maddonnn);
            this.addonamt = (TextView) itemView.findViewById(R.id.maddamt);
        }
    }
}

