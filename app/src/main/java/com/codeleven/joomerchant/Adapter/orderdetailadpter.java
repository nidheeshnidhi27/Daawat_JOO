package com.codeleven.joomerchant.Adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.codeleven.joomerchant.Model.Addon;
import com.codeleven.joomerchant.Model.orderdetailmodel;
import com.codeleven.joomerchant.R;

import java.util.ArrayList;

public class orderdetailadpter extends ArrayAdapter<orderdetailmodel> {

    private final LayoutInflater inflater;
    private final ArrayList<orderdetailmodel> OrderList;
    private final Activity activity;
    private String catt,itenam,ammt,ttamt,qua;


    String datasit,addonamttt;


    String a,test;
    double QuantyInt,subtotal,addonqua,addontotal,addonamt;

    public orderdetailadpter(Activity activity, ArrayList<orderdetailmodel> OrderList) {
        super(activity, R.layout.customorderdetail);
        this.activity = activity;
        this.inflater = LayoutInflater.from(activity.getApplicationContext());
        this.OrderList = OrderList;
    }

    @SuppressLint("CutPasteId")

    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder row;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.customorderdetail, null);
            row = new ViewHolder();
            row.cat = (TextView) convertView.findViewById(R.id.catgs);
            row.itemname = (TextView) convertView.findViewById(R.id.itemna);
            row.amt = (TextView) convertView.findViewById(R.id.price);
            row.totalamt = (TextView) convertView.findViewById(R.id.totalamt);
            row.addon = (TextView) convertView.findViewById(R.id.maddonnn);
            row.addonamt = (TextView) convertView.findViewById(R.id.maddamt);
            convertView.setTag(row);
        }
        else {
            row = (ViewHolder) convertView.getTag();
        }

        orderdetailmodel orderlist = OrderList.get(position);
        String data="";



        itenam=orderlist.getName();
        ammt=orderlist.getPrice();
        qua=orderlist.getQuantity();
        double num = Double.valueOf(ammt);
        double roundOff = (double) Math.round(num * 100) / 100;

        QuantyInt = Double.parseDouble(qua);
        subtotal =QuantyInt*roundOff;
        double subtotalroundOff = (double) Math.round(subtotal * 100) / 100;
        String s1 = itenam.substring(itenam.indexOf("#")+1);
        s1.trim();
        String ashlrxsa = s1.replaceAll("#","");
        String a=ashlrxsa.replaceAll("-","\n"+"#");

        row.itemname.setText(qua +" * "+ a);
        row.amt.setText("$ " +roundOff);
        row.totalamt.setText("$ " + subtotalroundOff);

        for (Addon c : orderlist.getAddon()) {
            System.out.println(c.getAdName());
//                 data+= ""+c.getAdName();

            if(c.getAdName().equals("")){

            }else {
                data += "" + "" + c.getAdQty() + " X " + c.getAdName() + "-- $ " + c.getAdPrice() + "\n";
            }

            row.addon.setText(data);


        }

        return convertView;
    }

    @Override
    public int getCount() {
        return OrderList.size();
    }

    private static class ViewHolder {
        public TextView cat;
        public TextView itemname;
        public TextView amt;
        public TextView totalamt;
        public TextView addon;
        public TextView addonamt;
    }

}
