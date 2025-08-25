package com.codeleven.joomerchant.activity;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.codeleven.joomerchant.R;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.Toolbar;

import com.codeleven.joomerchant.Adapter.orderdetailadpter;
import com.codeleven.joomerchant.Model.Addon;
import com.codeleven.joomerchant.Model.orderdatamodel;
import com.codeleven.joomerchant.Model.orderdetailmodel;
import com.codeleven.joomerchant.Model.ordermodel;

import com.codeleven.joomerchant.database.Databasesql;
import com.codeleven.joomerchant.http.httprequest;
import com.codeleven.joomerchant.util.Constants;
import com.codeleven.joomerchant.util.Session;
import com.codeleven.joomerchant.util.sessionUrl;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.koushikdutta.async.future.FutureCallback;
import com.koushikdutta.ion.Ion;
import com.telpo.tps550.api.TelpoException;
import com.telpo.tps550.api.printer.UsbThermalPrinter;
import com.telpo.tps550.api.util.StringUtil;
import com.telpo.tps550.api.util.SystemUtil;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

public class Dine_order_detail_activity extends Activity {

    private static final String TAG = "printer";
    TextView mstatus, morderno, mordername, mtrntypemode, mtrntype, mpaymenttypemode, mpaymenttype, mdatemode, mdate, mtimemode, mtime, minstrmode, minstr, subtotal, total, mtablemode, mtable,
            memailmaode, memail, madrrmode, madrr, mphoneno, mphno,mdel_fee,deliveryfee;

    private ListView ordersListView;
    Toolbar toolbar;
    Button accept;
    ImageView print,back;
    public orderdatamodel dataorder;
    public List<orderdetailmodel> itemsorder = new ArrayList<>();
    public ordermodel ordermodell;
    RelativeLayout rel1, rel2, rel3, rel4,rel5,relphno,retyy;
    String datasit;
    String id, order_value,memberid;
    MediaPlayer mp;

    String resid, resaddr, reaname, resphno;
    String deliverytime;
    EditText editText_delverytime;

    Session session;
    private String printVersion;
    private final int NOPAPER = 3;
    private final int LOWBATTERY = 4;
    private final int PRINTVERSION = 5;
    private final int PRINTCONTENT = 9;
    private final int CANCELPROMPT = 10;
    private final int PRINTERR = 11;
    private final int OVERHEAT = 12;
    private final int NOBLACKBLOCK = 15;

    private Boolean nopaper = false;
    private final boolean LowBattery = false;
    MyHandler handler;
    public static String barcodeStr;
    public static String qrcodeStr;
    public static int paperWalk;
    public static String printContent;
    private final int leftDistance = 0;
    private int lineDistance;
    private int wordFont;
    private int printGray;
    private ProgressDialog progressDialog;
    private final static int MAX_LEFT_DISTANCE = 255;
    ProgressDialog dialog;
    private String Result;
    ListView listView;

    Context mctxt;
    int noofprint,fontsize;
    List<com.codeleven.joomerchant.Model.url_model> url_model;
    String baseurll;
    Databasesql db;
    String  fontsizee,token;
    int urlid;
    private static final String DATABASE_NAME = "JOOAPP";
    private static final int DATABASE_VERSION = 2;
    String[] values = new String[] {"15 mins" ,"30 mins","45 mins","1 hour","1.15 mins","1.30 mins" };
    UsbThermalPrinter mUsbThermalPrinter = new UsbThermalPrinter(Dine_order_detail_activity.this);
    int smaltxt,mediumtxt,largetxt;

    private class MyHandler extends Handler {
        @Override
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case NOPAPER:
                    noPaperDlg();
                    break;
                case LOWBATTERY:
                    AlertDialog.Builder alertDialog = new AlertDialog.Builder(Dine_order_detail_activity.this);
                    alertDialog.setTitle(R.string.operation_result);
                    alertDialog.setMessage(getString(R.string.LowBattery));
                    alertDialog.setPositiveButton(getString(R.string.dialog_comfirm), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i) {
                        }
                    });
                    alertDialog.show();
                    break;
                case NOBLACKBLOCK:
                    Toast.makeText(Dine_order_detail_activity.this, R.string.maker_not_find, Toast.LENGTH_SHORT).show();
                    break;
                case PRINTCONTENT:
                    new contentPrintThread().start();
                    break;
                case PRINTVERSION:

                case CANCELPROMPT:
                    if (progressDialog != null && !com.codeleven.joomerchant.activity.Dine_order_detail_activity.this.isFinishing()) {
                        progressDialog.dismiss();
                        progressDialog = null;
                    }
                    break;
                case OVERHEAT:
                    AlertDialog.Builder overHeatDialog = new AlertDialog.Builder(com.codeleven.joomerchant.activity.Dine_order_detail_activity.this);
                    overHeatDialog.setTitle(R.string.operation_result);
                    overHeatDialog.setMessage(getString(R.string.overTemp));
                    overHeatDialog.setPositiveButton(getString(R.string.dialog_comfirm), new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int i) {
                        }
                    });
                    overHeatDialog.show();
                    break;
                default:
                    Toast.makeText(com.codeleven.joomerchant.activity.Dine_order_detail_activity.this, "Print Error!", Toast.LENGTH_LONG).show();
                    break;
            }
        }
    }

    @TargetApi(Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dine_detail_activity);
        Constants.alramstart=true;
        handler = new MyHandler();
        IntentFilter pIntentFilter = new IntentFilter();
        pIntentFilter.addAction(Intent.ACTION_BATTERY_CHANGED);
        pIntentFilter.addAction("android.intent.action.BATTERY_CAPACITY_EVENT");
        session = new Session(com.codeleven.joomerchant.activity.Dine_order_detail_activity.this);
        HashMap<String, String> user = session.getEmployeeDetails();
//        resid = user.get(Session.RES_ID);
        resaddr = user.get(Session.RES_ADDRESS);
        resphno = user.get(Session.RES_PHONENUMBER);
        reaname = user.get(Session.RES_NAME);
        token=sessionUrl.getString("token","");
        noofprint = Integer.parseInt(sessionUrl.getString("noofprint",""));
        smaltxt = Integer.parseInt(sessionUrl.getString("small",""));
        mediumtxt = Integer.parseInt(sessionUrl.getString("medium",""));
        largetxt = Integer.parseInt(sessionUrl.getString("large",""));
        db = new Databasesql(Dine_order_detail_activity.this, DATABASE_NAME, null, DATABASE_VERSION);
        Log.d("Reading: ", "Reading all contacts..");
        url_model = db.geturlll();
        Log.d("qwe", url_model.toString());
        if(url_model.size()==0){
        }else {
            urlid = url_model.get(0).getId();
            baseurll  = url_model.get(0).getBaseurl();
            Log.d("baseurll",baseurll);
        }

        toolbar = (Toolbar) findViewById(R.id.toolbar);
        mstatus = findViewById(R.id.status);
        morderno = findViewById(R.id.orderno);
        mordername = findViewById(R.id.name);
        mtrntypemode = findViewById(R.id.trntype);
        mtrntype = findViewById(R.id.trntype1);
        mpaymenttypemode = findViewById(R.id.paytype);
        mpaymenttype = findViewById(R.id.paytype1);
        mdatemode = findViewById(R.id.pickuptype);
        mdate = findViewById(R.id.picuptype1);
        mtimemode = findViewById(R.id.pickuptimetype);
        mtime = findViewById(R.id.pickuptimetype1);
        minstrmode = findViewById(R.id.instrtype);
        minstr = findViewById(R.id.instrtype1);
        subtotal = findViewById(R.id.subtotal);
        total = findViewById(R.id.total);
        mtablemode = findViewById(R.id.dinetype);
        mtable = findViewById(R.id.dinetype1);
        memailmaode = findViewById(R.id.email);
        memail = findViewById(R.id.eamili);
        madrrmode = findViewById(R.id.addr);
        madrr = findViewById(R.id.adrrss);
        mphoneno = findViewById(R.id.phnumbermode);
        mphno = findViewById(R.id.phnumber);
        accept = findViewById(R.id.acceptorder);
        back = findViewById(R.id.ivBack);
        print = findViewById(R.id.print);
        ordersListView = findViewById(R.id.OrdersList);
        editText_delverytime=findViewById(R.id.editText_deliverytime);
        listView = findViewById(R.id.listview);
        id = getIntent().getExtras().getString("orderid");

        rel1 = findViewById(R.id.rell);
        rel2 = findViewById(R.id.relat);
        rel3 = findViewById(R.id.re6);
        rel4 = findViewById(R.id.relatfg);
        rel5 = findViewById(R.id.re77);
        relphno=findViewById(R.id.relatfg);
        retyy=findViewById(R.id.retyy);

        final ArrayList<String> list = new ArrayList<String>();
        for (int i = 0; i < values.length; ++i) {
            list.add(values[i]);
        }
        final ArrayAdapter<String> adapter=new ArrayAdapter<String>(
                this, android.R.layout.simple_list_item_1, list){

            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                View view =super.getView(position, convertView, parent);

                TextView textView=(TextView) view.findViewById(android.R.id.text1);

                textView.setTextColor(Color.RED);

                return view;
            }
        };

        listView.setAdapter(adapter);

        if(SystemUtil.getDeviceType() == StringUtil.DeviceModelEnum.TPS900.ordinal()){
        }
        new getdeatils().execute();

        accept.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
            @Override
            public void onClick(View v) {
                retyy.setVisibility(View.GONE);
                new getapprovve().execute();


            }
        });
        back.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
            @Override
            public void onClick(View v) {
                Intent i = new Intent(getApplicationContext(), Homenewactivity.class);
                startActivity(i);
            }
        });

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {

                String valuemin=adapter.getItem(position);
                TextView textView=(TextView) view.findViewById(android.R.id.text1);
                textView.setTextColor(Color.BLACK);

                if(valuemin.equals("15 mins")){
                    deliverytime= "15";
                } else  if(valuemin.equals("30 mins")){
                    deliverytime= "30";
                } else if(valuemin.equals("45 mins")){
                    deliverytime= "45";
                }else if(valuemin.equals("1 hour")){
                    deliverytime= "60";
                }else if(valuemin.equals("1.15 mins")){
                    deliverytime= "75";
                }else if(valuemin.equals("1.30 mins")){
                    deliverytime= "90";
                }
                new getapprovve().execute();


            }
        });

        print.setOnClickListener(new View.OnClickListener() {

            @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
            @Override
            public void onClick(View v) {
                printtest();

            }

        });

        new Thread(new Runnable() {

            @Override
            public void run() {
                try {
                    mUsbThermalPrinter.start(0);
                    mUsbThermalPrinter.reset();
                    printVersion = mUsbThermalPrinter.getVersion();
                    int st=mUsbThermalPrinter.checkStatus();
                    Log.e("yw","status"+" "+st);
                } catch (TelpoException e) {
                    Log.e("yw","status  111"+" "+e.toString());
                    e.printStackTrace();
                } finally {
                    if (printVersion != null) {
                        Message message = new Message();
                        message.what = PRINTVERSION;
                        message.obj = "1";
                        handler.sendMessage(message);
                    } else {
                        Message message = new Message();
                        message.what = PRINTVERSION;
                        message.obj = "0";
                        handler.sendMessage(message);
                    }
                }
            }
        }).start();
    }

    @TargetApi(Build.VERSION_CODES.CUPCAKE)
    @RequiresApi(api = Build.VERSION_CODES.CUPCAKE)
    private class getdeatils extends AsyncTask<Void, Void, Void> {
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
            String url = baseurll+"merchant/"+"merdorderdetails?orderid=" + id;
            final String jsonStr = sh.makeServiceCall(url,token);

            if (jsonStr != null) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (jsonStr.equals("error")) {
                        } else {
                            ordermodell = new Gson().fromJson(jsonStr, ordermodel.class);
                            dataorder = ordermodell.getData();
                            itemsorder = ordermodell.getDetails();
                        }
                    }
                });
            } else {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                    }
                });
            }

            return null;
        }

        @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);


            morderno.setText("Orderno : " + dataorder.getId());

            String trn = dataorder.getOrderType();
            String stat = dataorder.getStatus();

            if (stat.equals("0")) {
                mstatus.setText("Pending");
                accept.setVisibility(View.VISIBLE);
                mstatus.setBackgroundResource(R.drawable.bg_pending);
            } else {
                mstatus.setText("Accepted");
                mstatus.setBackgroundResource(R.drawable.bg_accepted);
                accept.setVisibility(View.GONE);
            }
            rel3.setVisibility(View.VISIBLE);
            mtable.setText(dataorder.getTableno());
            String del_fef= dataorder.getTotal();
            double num = Double.valueOf(del_fef);
            double roundOff = (double) Math.round(num * 100) / 100;
            mordername.setText(dataorder.getCustomer_name());
            mdatemode.setText("Order Date & time");
            minstr.setText(dataorder.getOther_info());
            rel5.setVisibility(View.GONE);

                rel1.setVisibility(View.GONE);
                rel2.setVisibility(View.GONE);
                rel4.setVisibility(View.GONE);


            if (dataorder.getPaymentMethod().equals("cashondelivery")) {
                mpaymenttype.setText("Cash Payment");
            } else if (dataorder.getPaymentMethod().equals("Card Payment Method")) {
                mpaymenttype.setText("Order Paid");
            }
            else if (dataorder.getPaymentMethod().equals("instapay")) {
                mpaymenttype.setText("instapay");
            }

            mdate.setText(dataorder.getOrderTime());
            mtime.setText(dataorder.getOrderTime());
            mtrntype.setText(dataorder.getOrderType());

            subtotal.setText("$ " + dataorder.getGrandtotal());
            total.setText("$ " + dataorder.getGrandtotal());
            if( dataorder.getPaymentMethod().equals("instapay")){
                rel5.setVisibility(View.GONE);

                minstr.setVisibility(View.GONE);
                ordersListView.setVisibility(View.GONE);
            }else {
            ordersListView.setVisibility(View.VISIBLE);
            ordersListView.setAdapter(new orderdetailadpter(com.codeleven.joomerchant.activity.Dine_order_detail_activity.this, (ArrayList<orderdetailmodel>) itemsorder));
            }
            setListViewHeightBasedOnChildren(ordersListView);

        }
    }

    public void setListViewHeightBasedOnChildren(ListView listView) {
        ListAdapter listAdapter = listView.getAdapter();
        if (listAdapter == null) {
            return;
        }

        int totalHeight = listView.getPaddingTop() + listView.getPaddingBottom();
        int desiredWidth = View.MeasureSpec.makeMeasureSpec(listView.getWidth(), View.MeasureSpec.AT_MOST);
        for (int i = 0; i < listAdapter.getCount(); i++) {
            View listItem = listAdapter.getView(i, null, listView);

            if (listItem != null) {
                // This next line is needed before you call measure or else you won't get measured height at all. The listitem needs to be drawn first to know the height.
                listItem.setLayoutParams(new RelativeLayout.LayoutParams(RelativeLayout.LayoutParams.WRAP_CONTENT, RelativeLayout.LayoutParams.WRAP_CONTENT));
                listItem.measure(desiredWidth, View.MeasureSpec.UNSPECIFIED);
                totalHeight += listItem.getMeasuredHeight();

            }
        }

        ViewGroup.LayoutParams params = listView.getLayoutParams();
        params.height = totalHeight + (listView.getDividerHeight() * (listAdapter.getCount() - 1));
        listView.setLayoutParams(params);
        listView.requestLayout();
    }

    @TargetApi(Build.VERSION_CODES.CUPCAKE)
    @RequiresApi(api = Build.VERSION_CODES.CUPCAKE)
    private class getapprovve extends AsyncTask<Void, Void, String> {
        protected void onProgressUpdate(Integer... progress) {
        }

        @RequiresApi(api = Build.VERSION_CODES.O)
        @Override
        protected String doInBackground(Void... params) {
            String jsonStr = "";
            String encodedAuth="Bearer "+  token;

            URL url = null;
            try {
                url = new URL(baseurll+"merchant/"+"merdaccept");

                HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
                conn.setReadTimeout(10000);
                conn.setConnectTimeout(15000);
                conn.setRequestProperty ("Authorization", encodedAuth);
                conn.setRequestMethod("POST");
                conn.setDoInput(true);
                conn.setDoOutput(true);

                Uri.Builder builder = new Uri.Builder()
                        .appendQueryParameter("orderid", id);

                String query = builder.build().getEncodedQuery();

                OutputStream os = conn.getOutputStream();
                BufferedWriter writer = new BufferedWriter(
                        new OutputStreamWriter(os, "UTF-8"));
                writer.write(query);
                writer.flush();
                writer.close();
                os.close();

                conn.connect();
                int responseCode=conn.getResponseCode();

                if (responseCode == HttpsURLConnection.HTTP_OK) {
                    String line;
                    BufferedReader br=new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    while ((line=br.readLine()) != null) {
                        jsonStr +=line;
                    }
                }
                else {
                    jsonStr="";
                }
            } catch (MalformedURLException e) {
                e.printStackTrace();
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            } catch (ProtocolException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            }

            return jsonStr;
        }

        @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
        protected void onPostExecute(String result) {
            super.onPostExecute(result);

            if (result.equals("error")) {

                Toast.makeText(Dine_order_detail_activity.this,
                        "server error",
                        Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(Dine_order_detail_activity.this,
                        "accepted",
                        Toast.LENGTH_LONG).show();
                for (int i = 0; i < noofprint; i++) {
                    printtest();
                }
                Intent i = new Intent(Dine_order_detail_activity.this, Homenewactivity.class);
                startActivity(i);
            }
        }
    }

    public void getstatus() {
        Ion.with(com.codeleven.joomerchant.activity.Dine_order_detail_activity.this)
                .load("POST", baseurll+"merchant/"+"merdaccept")
                .setTimeout(12000)
                .setMultipartParameter("orderid", id)
                .asJsonObject()
                .setCallback(new FutureCallback<JsonObject>() {
                    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
                    @Override
                    public void onCompleted(Exception error, JsonObject result) {

                        if (error == null) {
                            try {
                                JSONObject resObj = new JSONObject(result.toString());
                                String res = resObj.optString("status");


                                if (res.equals("error")) {

                                    Toast.makeText(com.codeleven.joomerchant.activity.Dine_order_detail_activity.this,
                                            "server error",
                                            Toast.LENGTH_LONG).show();

                                } else {

                                    Toast.makeText(com.codeleven.joomerchant.activity.Dine_order_detail_activity.this,
                                            "accepted",
                                            Toast.LENGTH_LONG).show();

                                    printtest();

                                    Intent i = new Intent(com.codeleven.joomerchant.activity.Dine_order_detail_activity.this, Homenewactivity.class);
                                    startActivity(i);
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }

                        } else {

                        }
                    }
                });
    }

    public String datevalu() {
        datasit = "";

        for (int i = 0; i < itemsorder.size(); i++) {
            double qty = Double.valueOf(itemsorder.get(i).getQuantity());
            double amtt = Double.parseDouble(itemsorder.get(i).getAmount());
            double total = qty * amtt;
            double roundOff1 = (double) Math.round(total * 100) / 100;
            String items = itemsorder.get(i).getItem();
            String a=items.replaceAll("-","\n"+"#");
            datasit += "\n" + "" + itemsorder.get(i).getQuantity() + " " + "X" + " "
                    + a
                    + "-" + "$" + roundOff1+"\n" ;
        }


        return datasit;
    }




    public void printtest(){

        printline(reaname.toUpperCase(),largetxt,6,1,true,1,1);
        printline(resaddr,smaltxt,5,1,true,1,1);
        printline(resphno,smaltxt,5,1,true,1,1);


        if (dataorder.getPaymentMethod().equals("cashondelivery")) {
            printline("**"+ dataorder.getOrderType().toUpperCase()+"**",largetxt,4,1,true,1,1);
            printline( "cash payment",largetxt,4,1,true,1,1);
        } else if (dataorder.getPaymentMethod().equals("Card Payment Method")) {
            printline( dataorder.getOrderType().toUpperCase(),largetxt,4,1,true,1,1);
            printline( "**"+"Order paid"+"**",largetxt,4,1,true,1,1);
        } else if (dataorder.getPaymentMethod().equals("instapay")) {
            printline( dataorder.getOrderType().toUpperCase(),largetxt,4,1,true,1,1);
            printline( "**"+"Dine-in Order Paid"+"**",largetxt,4,1,true,1,1);
        }
        printline(  "TIME : " + dataorder.getOrderTime() ,smaltxt,4,1,true,1,1);

        printline( "------------------------",smaltxt,4,1,true,1,1);


        if (dataorder.getOrderType().equals("nulldata")) {

        } else if (dataorder.getOrderType().equals("delivery")) {
            printline( "NAME  : " + dataorder.getFirstname(),mediumtxt,4,0,true,1,1);
            printline(  "DELIVERY TO : " + dataorder.getAddress()+" , "+dataorder.getPostcode(),mediumtxt,4,0,true,1,1);
            printline( "TEL : " + dataorder.getContactno() ,mediumtxt,4,0,true,1,1);
            printline(  "DELIVERY FEE : " + dataorder.getDeliveryfee() ,mediumtxt,4,0,true,1,1);

        } else if (dataorder.getOrderType().equals("collection")) {
            printline( "NAME  : " + dataorder.getFirstname(),mediumtxt,4,0,true,1,1);
            printline( "TEL : " + dataorder.getContactno() ,mediumtxt,4,0,true,1,1);
        }
        if (dataorder.getPaymentMethod().equals("instapay")) {
            printline(  "TABLE NO : " + dataorder.getTableno() ,mediumtxt,4,0,true,1,1);

        }



        if (dataorder.getInstruction().equals("")) {

        }else {
            printline("Comment :" + dataorder.getInstruction(), mediumtxt, 4, 0, true, 1, 1);
        }
        printline( "------------------------",smaltxt,4,1,true,1,1);

        if (dataorder.getPaymentMethod().equals("instapay")) {
        } else {
            for (int i = 0; i < itemsorder.size(); i++) {

                double qty = Double.valueOf(itemsorder.get(i).getQuantity());
                double amtt = Double.parseDouble(itemsorder.get(i).getAmount());
                double total = qty * amtt;
                double roundOffdtot = (double) Math.round(total * 100) / 100;
                String ammt= "-" +"$"+String.valueOf(roundOffdtot);
                String items = itemsorder.get(i).getQuantity()+"x"+itemsorder.get(i).getItem();
                int itemlength = items.length();
                String other = itemsorder.get(i).getOther();


                if(itemlength>24){
                    printline(items.substring(0,24), mediumtxt, 4, 0, true,1,1);
                    printline("-"+items.substring(24,items.length())+ammt , 26, 4, 0, true,1,1);
                    if(other.equals("")){

                    }else {
                        printline("  " +other , mediumtxt, 4, 0, true,1,1);


                    }

                    for (Addon c : itemsorder.get(i).getAddon()) {

                        if(c.getAdName().equals("")){}else{
                            double addonqty = Double.valueOf(c.getAdQty());
                            double addonamtt = Double.parseDouble(c.getAdPrice());
                            double addontotal = addonqty * addonamtt;
                            double addonroundOffdtot = (double) Math.round(addontotal * 100) / 100;
                            printline("   "+c.getAdQty() + " X " + c.getAdName() + "-- $ " + addonroundOffdtot, 26, 4, 0, true, 1, 2);

                        }
                    }
                }else {
                    printline(items.substring(0,items.length())+ammt , mediumtxt, 4, 0, true,1,1);
                    if(other.equals("")){

                    }else {
                        printline("  " +other , mediumtxt, 4, 0, true,1,1);

                    }
                    for (Addon c : itemsorder.get(i).getAddon()) {

                        if(c.getAdName().equals("")){}else{
                            double addonqty = Double.valueOf(c.getAdQty());
                            double addonamtt = Double.parseDouble(c.getAdPrice());
                            double addontotal = addonqty * addonamtt;
                            double addonroundOffdtot = (double) Math.round(addontotal * 100) / 100;
                            printline("   "+c.getAdQty() + " X " + c.getAdName() + "-- $ " + addonroundOffdtot, 26, 4, 0, true, 1, 2);

                        }

                    }


                }
            }
        }
        printline( "------------------------",smaltxt,4,1,true,1,1);

        printline(  "Total with Discount if any : $ " + dataorder.getGrandtotal().toLowerCase() ,mediumtxt,4,1,true,1,1);
        printline( "------------------------",smaltxt,4,1,true,1,1);

        printline( "PLEASE RETAIN RECEIPT" ,mediumtxt,4,1,true,1,1);
        printline( "THANK YOU" ,mediumtxt,4,1,true,1,1);
        printline( "www.joopium.com" ,smaltxt,4,1,true,1,1);


        paperfeed();


        if (!nopaper) {
            handler.sendMessage(handler.obtainMessage(PRINTCONTENT, 1, 0, null));
        } else {
            Toast.makeText(com.codeleven.joomerchant.activity.Dine_order_detail_activity.this, getString(R.string.ptintInit), Toast.LENGTH_LONG).show();
        }
    }

    private void noPaperDlg() {
        AlertDialog.Builder dlg = new AlertDialog.Builder(com.codeleven.joomerchant.activity.Dine_order_detail_activity.this);
        dlg.setTitle(getString(R.string.noPaper));
        dlg.setMessage(getString(R.string.noPaperNotice));
        dlg.setCancelable(false);
        dlg.setPositiveButton(R.string.sure, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        });
        dlg.show();
    }

    public int printline(String data,int fontsizee,int grayscale,int align, boolean bold,int enlargewidthfont,int enlargeheightfont){
        try {

            mUsbThermalPrinter.reset();
            mUsbThermalPrinter.setAlgin(align);
            mUsbThermalPrinter.setBold(bold);
            mUsbThermalPrinter.setLeftIndent(leftDistance);
            mUsbThermalPrinter.setLineSpace(lineDistance);
            mUsbThermalPrinter.setTextSize(fontsizee);
            mUsbThermalPrinter.setGray(grayscale);
            mUsbThermalPrinter.addString(data);
            mUsbThermalPrinter.printString();
            mUsbThermalPrinter.enlargeFontSize(enlargewidthfont,enlargeheightfont);

//            mUsbThermalPrinter.walkPaper(20);

        } catch (Exception e) {
            e.printStackTrace();
            Result = e.toString();
            if (Result.equals("com.telpo.tps550.api.printer.NoPaperException")) {
                nopaper = true;
            } else if (Result.equals("com.telpo.tps550.api.printer.OverHeatException")) {
                handler.sendMessage(handler.obtainMessage(OVERHEAT, 1, 0, null));
            } else {
                handler.sendMessage(handler.obtainMessage(PRINTERR, 1, 0, null));
            }
        } finally {

            handler.sendMessage(handler.obtainMessage(CANCELPROMPT, 1, 0, null));
            if (nopaper){
                handler.sendMessage(handler.obtainMessage(NOPAPER, 1, 0, null));
                nopaper = false;
                return 0;
            }
        }

        return 0;

    }

    public void linefeed(){
        printline("\n",10,3,1,true,0,0);

    }
    public void paperfeed(){
        linefeed();
        linefeed();
        linefeed();
        linefeed();
        linefeed();
        linefeed();
        linefeed();
    }

    private class contentPrintThread extends Thread {
        @Override
        public void run() {
            super.run();
            try {
                mUsbThermalPrinter.reset();
                mUsbThermalPrinter.setAlgin(UsbThermalPrinter.ALGIN_MIDDLE);
                mUsbThermalPrinter.setBold(true);
                mUsbThermalPrinter.setLeftIndent(leftDistance);
                mUsbThermalPrinter.setLineSpace(lineDistance);

                mUsbThermalPrinter.setTextSize(fontsize);
                mUsbThermalPrinter.setGray(printGray);
                mUsbThermalPrinter.addString(printContent);
                mUsbThermalPrinter.printString();
                mUsbThermalPrinter.walkPaper(20);
//                Toast.makeText(Order_Detail_New_activity.this, printContent, Toast.LENGTH_LONG).show();

            } catch (Exception e) {
                e.printStackTrace();
                Result = e.toString();
                if (Result.equals("com.telpo.tps550.api.printer.NoPaperException")) {
                    nopaper = true;
                } else if (Result.equals("com.telpo.tps550.api.printer.OverHeatException")) {
                    handler.sendMessage(handler.obtainMessage(OVERHEAT, 1, 0, null));
                } else {
                    handler.sendMessage(handler.obtainMessage(PRINTERR, 1, 0, null));
                }
            } finally {
                handler.sendMessage(handler.obtainMessage(CANCELPROMPT, 1, 0, null));
                if (nopaper){
                    handler.sendMessage(handler.obtainMessage(NOPAPER, 1, 0, null));
                    nopaper = false;
                    return;
                }
            }
        }
    }


    @Override
    protected void onDestroy() {
        if (progressDialog != null && !Dine_order_detail_activity.this.isFinishing()) {
//            progressDialog.dismiss();
            progressDialog = null;
        }
        super.onDestroy();
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK) {
            finish();
        }
        return super.onKeyDown(keyCode, event);
    }

}
