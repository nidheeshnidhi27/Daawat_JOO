package com.codeleven.joomerchant.activity;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.codeleven.joomerchant.Model.voucherdetaildatamodel;
import com.codeleven.joomerchant.Model.voucherdetailmodel;
import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.database.Databasesql;
import com.codeleven.joomerchant.http.httprequest;
import com.codeleven.joomerchant.util.Constants;
import com.codeleven.joomerchant.util.Session;
import com.codeleven.joomerchant.util.sessionUrl;
import com.google.gson.Gson;
import com.telpo.tps550.api.TelpoException;
import com.telpo.tps550.api.printer.UsbThermalPrinter;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class voucher_Detail_activity extends AppCompatActivity {

    TextView morderno, mstatus,mname,memail,mphone,mdate,mvocherid,mvochername,mvocherdes,mvocheramt,mpurchase,mdatemodified;

    Button accept;

    Toolbar toolbar;

    RelativeLayout mre1_datea_modif;

    String id,resid;
    Session session;
    TextView heading;
    ImageView print,back;
    voucherdetailmodel datavoucher;
    public List<voucherdetaildatamodel> detaildatavoucher = new ArrayList<>();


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
    UsbThermalPrinter mUsbThermalPrinter = new UsbThermalPrinter(com.codeleven.joomerchant.activity.voucher_Detail_activity.this);
    String resaddr, reaname, resphno;
    List<com.codeleven.joomerchant.Model.url_model> url_model;
    String baseurll;
    Databasesql db;
    String  fontsizee,token;
    int urlid;
    private static final String DATABASE_NAME = "JOOAPP";
    private static final int DATABASE_VERSION = 2;
    MediaPlayer mp;
    int noofprint,fontsize;
    ProgressDialog progressDoalog;
    int smaltxt,mediumtxt,largetxt;

    private class MyHandler extends Handler {
        @Override
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case NOPAPER:
                    noPaperDlg();
                    break;
                case LOWBATTERY:
                    AlertDialog.Builder alertDialog = new AlertDialog.Builder(com.codeleven.joomerchant.activity.voucher_Detail_activity.this);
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
                    Toast.makeText(com.codeleven.joomerchant.activity.voucher_Detail_activity.this, R.string.maker_not_find, Toast.LENGTH_SHORT).show();
                    break;
                case PRINTCONTENT:
                    new contentPrintThread().start();
                    break;
                case PRINTVERSION:


                case CANCELPROMPT:
                    if (progressDialog != null && !com.codeleven.joomerchant.activity.voucher_Detail_activity.this.isFinishing()) {
                        progressDialog.dismiss();
                        progressDialog = null;
                    }
                    break;
                case OVERHEAT:
                    AlertDialog.Builder overHeatDialog = new AlertDialog.Builder(com.codeleven.joomerchant.activity.voucher_Detail_activity.this);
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
                    Toast.makeText(com.codeleven.joomerchant.activity.voucher_Detail_activity.this, "Print Error!", Toast.LENGTH_LONG).show();
                    break;
            }
        }
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.voucher_details);
        handler = new MyHandler();
        Constants.alramstart=true;
        token=sessionUrl.getString("token","");
        IntentFilter pIntentFilter = new IntentFilter();
        pIntentFilter.addAction(Intent.ACTION_BATTERY_CHANGED);
        pIntentFilter.addAction("android.intent.action.BATTERY_CAPACITY_EVENT");
        db = new Databasesql(voucher_Detail_activity.this, DATABASE_NAME, null, DATABASE_VERSION);
        Log.d("Reading: ", "Reading all contacts..");
        url_model = db.geturlll();
        Log.d("qwe", url_model.toString());
        if (url_model.size() == 0) {
        } else {
            urlid = url_model.get(0).getId();
            baseurll = url_model.get(0).getBaseurl();
        }
        toolbar = (Toolbar) findViewById(R.id.toolbar);
        morderno = findViewById(R.id.orderno);
        mstatus = findViewById(R.id.status);
        mname = findViewById(R.id.name);
        memail= findViewById(R.id.email);
        mphone= findViewById(R.id.phone);
        mdate= findViewById(R.id.date);
        print = findViewById(R.id.print);
        back = findViewById(R.id.ivBack);

        mvocherid= findViewById(R.id.voucherid_name);
        mvochername= findViewById(R.id.Voucher_name);
        mvocherdes=findViewById(R.id.description);
        mvocheramt=findViewById(R.id.amount);
        mpurchase = findViewById(R.id.purchase);
        mdatemodified = findViewById(R.id.date_modified);

        accept=findViewById(R.id.acceptorder);
        mre1_datea_modif = (RelativeLayout) findViewById(R.id.re1_datea_modif);

        progressDoalog = new ProgressDialog(voucher_Detail_activity.this);
        progressDoalog.setMax(100);
        progressDoalog.setMessage("Loading");
        progressDoalog.setTitle("");
        progressDoalog.setProgressStyle(ProgressDialog.STYLE_SPINNER);

        session = new Session(com.codeleven.joomerchant.activity.voucher_Detail_activity.this);
        HashMap<String, String> user = session.getEmployeeDetails();
        resaddr = user.get(Session.RES_ADDRESS);
        resphno = user.get(Session.RES_PHONENUMBER);
        reaname = user.get(Session.RES_NAME);
        noofprint = Integer.parseInt(sessionUrl.getString("noofprint",""));
        smaltxt = Integer.parseInt(sessionUrl.getString("small",""));
        mediumtxt = Integer.parseInt(sessionUrl.getString("medium",""));
        largetxt = Integer.parseInt(sessionUrl.getString("large",""));
        id= getIntent().getExtras().getString("Voucherorderid");



        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(getApplicationContext(), Homenewactivity.class);
                startActivity(i);
            }
        });
        accept.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new getbookingaccept().execute();
            }
        });


        print.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
            @Override
            public void onClick(View view) {
                printtest();
            }
        });

        new getdeatils().execute();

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
            String url = baseurll+"merchant/"+"mervoucherdetails"+"?bookid="+id;

            final String jsonStr = sh.makeServiceCall(url,token);

            if (jsonStr != null) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (jsonStr.equals("error")) {
                        } else {
                            datavoucher = new Gson().fromJson(jsonStr, voucherdetailmodel.class);
                            detaildatavoucher = datavoucher.getData();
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


            morderno.setText("Voucher No : "+detaildatavoucher.get(0).getBookingId());

            mname.setText(detaildatavoucher.get(0).getBookingName());
            memail.setText(detaildatavoucher.get(0).getEmail());
            mphone.setText(detaildatavoucher.get(0).getMobile());
            mdate.setText(detaildatavoucher.get(0).getDateCreated());
            mvocherid.setText(detaildatavoucher.get(0).getVoucherId());
            mvochername.setText(detaildatavoucher.get(0).getVoucherName());
            mpurchase.setText(detaildatavoucher.get(0).getPurchasecode());
            String mdes = detaildatavoucher.get(0).getDescription();
//            String des =   mdes.replaceAll("\n","").replaceAll("</{0,1}.+?>", "");
            mvocherdes.setText(mdes);
            String ammt=detaildatavoucher.get(0).getAmount();
            double num1 = Double.valueOf(ammt);
            double roundOff = (double) Math.round(num1 * 100) / 100;
            mvocheramt.setText("$ " +roundOff);

            String stat = detaildatavoucher.get(0).getStatus();

            Calendar c = Calendar.getInstance();
            SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String formattedDate = df.format(c.getTime());

            Date dateBefore = null;
            Date dateAfter=null;
            try {
                dateBefore = df.parse(detaildatavoucher.get(0).getDateCreated());
                dateAfter= df.parse(formattedDate);
            } catch (ParseException e) {
                e.printStackTrace();
            }


            long difference = dateAfter.getTime() - dateBefore.getTime();
            float daysBetween = (difference / (1000*60*60*24));

            if(daysBetween > 60){
                mstatus.setText("Expired");
                mstatus.setBackgroundColor(Color.parseColor("#F86E49"));
            }else {

                mstatus.setText(detaildatavoucher.get(0).getStatus());
            }


            if(stat.equals("Pending")){
                mstatus.setBackgroundResource(R.drawable.bg_pending);
                accept.setVisibility(View.VISIBLE);
                mre1_datea_modif.setVisibility(View.GONE);
            }else{
                mre1_datea_modif.setVisibility(View.GONE);
                mdatemodified.setText(detaildatavoucher.get(0).getDate_modified());
                mstatus.setBackgroundResource(R.drawable.bg_accepted);
                accept.setVisibility(View.GONE);
            }



        }
    }


    private class getbookingaccept extends AsyncTask<Void, Void, Void> {
        protected void onProgressUpdate(Integer... progress) {
            progressDoalog.show();

        }

        @Override
        protected void onPreExecute() {
            progressDoalog.show();

            super.onPreExecute();

        }
        @RequiresApi(api = Build.VERSION_CODES.O)
        @Override
        protected Void doInBackground(Void... params) {
            httprequest sh = new httprequest();
            String url = baseurll+"merchant/"+"mervoucheraccept"+"?bookid="+id;
            final String jsonStr = sh.makeServiceCall(url,token);


            if (jsonStr != null) {
                runOnUiThread(new Runnable() {
                    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
                    @Override
                    public void run() {
                        if (jsonStr.equals("error")) {

                            Toast.makeText(com.codeleven.joomerchant.activity.voucher_Detail_activity.this,
                                    "server error",
                                    Toast.LENGTH_LONG).show();
                        } else {

                            printtest();
                            Toast.makeText(com.codeleven.joomerchant.activity.voucher_Detail_activity.this,
                                    "Voucher Accepted",
                                    Toast.LENGTH_LONG).show();
                            Intent i = new Intent(com.codeleven.joomerchant.activity.voucher_Detail_activity.this, Homenewactivity.class);
                            startActivity(i);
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
            progressDoalog.dismiss();




        }
    }




    public void printerdetail() {

        printContent =
                "      " + reaname + "\n" +
                        ""+resaddr + "\n" +
                        "      " + resphno + "\n" +
                        "-------------------------\n";
        printContent  = printContent +
                " VOUCHER ID : " + detaildatavoucher.get(0).getVoucherId().toUpperCase() + "\n" +
                " VOUCHER NAME :" + detaildatavoucher.get(0).getVoucherName().toUpperCase() + "\n" +
                " DESCRIPTION  :" + detaildatavoucher.get(0).getDescription().toUpperCase() + "\n" +
                " DATE & TIME :" + detaildatavoucher.get(0).getDateCreated().toUpperCase() + "\n" +
                " TOTAL : $ " + detaildatavoucher.get(0).getAmount() + "\n"+
                "-------------------------\n"+
                " VOUCHER NO :" + detaildatavoucher.get(0).getBookingId().toUpperCase() + "\n" +
                " PURCHASE CODE :" + detaildatavoucher.get(0).getPurchasecode().toString()+ "\n" +
                " NAME :" + detaildatavoucher.get(0).getBookingName().toUpperCase() + "\n" +
                " EMAIL :" + detaildatavoucher.get(0).getEmail().toUpperCase() + "\n" +
                " PH NUMBER :" + detaildatavoucher.get(0).getMobile().toUpperCase() + "\n";

        printContent = printContent +
                "-------------------------\n"+
                " PLEASE RETAIN RECEIPT\n" +
                " THANK YOU\n";



        printGray = 1;
        if (!nopaper) {
            handler.sendMessage(handler.obtainMessage(PRINTCONTENT, 1, 0, null));
        } else {
            Toast.makeText(com.codeleven.joomerchant.activity.voucher_Detail_activity.this, getString(R.string.ptintInit), Toast.LENGTH_LONG).show();
        }

    }



    public void printtest(){


        printline(reaname.toUpperCase(),largetxt,6,1,true,1,1);
        printline(resaddr,smaltxt,5,1,true,1,1);
        printline(resphno,smaltxt,5,1,true,1,1);

        printline( "------------------------",smaltxt,4,1,true,1,1);

        printline( "VOUCHER ID : " + detaildatavoucher.get(0).getVoucherId(),mediumtxt,4,0,true,1,1);
        printline( "VOUCHER NAME :" + detaildatavoucher.get(0).getVoucherName(),mediumtxt,4,0,true,1,1);
        if(detaildatavoucher.get(0).getDescription()==null){

        }else {
            printline( "DESCRIPTION  :" + detaildatavoucher.get(0).getDescription(),mediumtxt,4,0,true,1,1);
        }

        printline( "DATE & TIME :" + detaildatavoucher.get(0).getDateCreated(),mediumtxt,4,0,true,1,1);
        printline( "TOTAL : $ " + detaildatavoucher.get(0).getAmount(),mediumtxt,4,0,true,1,1);
        printline( "------------------------",smaltxt,4,0,true,1,1);

        printline(  "VOUCHER NO :" + detaildatavoucher.get(0).getBookingId(),mediumtxt,4,0,true,1,1);
        printline(  "PURCHASE CODE :" + detaildatavoucher.get(0).getPurchasecode(),mediumtxt,4,0,true,1,1);
        printline(  "NAME :" + detaildatavoucher.get(0).getBookingName(),mediumtxt,4,0,true,1,1);
        printline(  "EMAIL :" + detaildatavoucher.get(0).getEmail(),mediumtxt,4,0,true,1,1);
        printline(  "PH NUMBER :" + detaildatavoucher.get(0).getMobile(),mediumtxt,4,0,true,1,1);
        printline( "------------------------",smaltxt,4,0,true,1,1);




        printline( "PLEASE RETAIN RECEIPT" ,mediumtxt,4,1,true,1,1);
        printline( "THANK YOU" ,mediumtxt,4,1,true,1,1);
        printline( "www.joopium.com" ,smaltxt,4,1,true,1,1);


        paperfeed();


        if (!nopaper) {
            handler.sendMessage(handler.obtainMessage(PRINTCONTENT, 1, 0, null));
        } else {
            Toast.makeText(com.codeleven.joomerchant.activity.voucher_Detail_activity.this, getString(R.string.ptintInit), Toast.LENGTH_LONG).show();
        }
    }



    private void noPaperDlg() {
        AlertDialog.Builder dlg = new AlertDialog.Builder(com.codeleven.joomerchant.activity.voucher_Detail_activity.this);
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
                mUsbThermalPrinter.setAlgin(UsbThermalPrinter.ALGIN_LEFT);
                mUsbThermalPrinter.setLeftIndent(leftDistance);
                mUsbThermalPrinter.setLineSpace(lineDistance);
                mUsbThermalPrinter.setBold(true);

                mUsbThermalPrinter.setTextSize(fontsize);
                mUsbThermalPrinter.setGray(printGray);
                mUsbThermalPrinter.addString(printContent);
                mUsbThermalPrinter.printString();
                mUsbThermalPrinter.walkPaper(20);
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
        if (progressDialog != null && !com.codeleven.joomerchant.activity.voucher_Detail_activity.this.isFinishing()) {
            progressDialog.dismiss();
            progressDialog = null;
        }
//        unregisterReceiver(printReceive);
//        mUsbThermalPrinter.stop();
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
