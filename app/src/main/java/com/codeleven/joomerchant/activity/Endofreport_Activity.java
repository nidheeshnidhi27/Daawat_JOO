package com.codeleven.joomerchant.activity;

import static com.codeleven.joomerchant.util.Session.PREF_NAME;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.codeleven.joomerchant.Model.endofreportmodel;
import com.codeleven.joomerchant.Model.endofreportmodelData;
import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.database.Databasesql;
import com.codeleven.joomerchant.http.httprequest;
import com.codeleven.joomerchant.util.Constants;
import com.codeleven.joomerchant.util.NetworkUtil;
import com.codeleven.joomerchant.util.Session;
import com.codeleven.joomerchant.util.SunmiPrintHelper;
import com.codeleven.joomerchant.util.sessionUrl;
import com.google.gson.Gson;
import com.telpo.tps550.api.TelpoException;
import com.telpo.tps550.api.printer.UsbThermalPrinter;

import java.io.IOException;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.List;

public class Endofreport_Activity extends AppCompatActivity {
    TextView mtotalorders,mTotalcardorders,mtotalcashorders,mtotalcashpayments,mtotalcardpayments,mtotalamount;
    double totalcash;
    double totalcard;
    double totalamt;
    double roundOfftotalcash;
    double roundOfftotalcard;
    double roundOfftotalamt;
    ImageView print,back;
    Toolbar toolbar;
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
    MyHandler handler;
    public static String printContent;
    private final int leftDistance = 0;
    private int lineDistance;
    private int wordFont;
    private int printGray;
    private ProgressDialog progressDialog;
    private String Result;
    UsbThermalPrinter mUsbThermalPrinter = new UsbThermalPrinter(com.codeleven.joomerchant.activity.Endofreport_Activity.this);
    public endofreportmodelData dataorder;
    public endofreportmodel ordermodell;
    List<com.codeleven.joomerchant.Model.url_model> url_model;
    String baseurll,token;
    Databasesql db;
    String  fontsizee;
    int urlid;
    private static final String DATABASE_NAME = "JOOAPP";
    private static final int DATABASE_VERSION = 2;
    String resid, resaddr, reaname, resphno;
    Session session;
    private class MyHandler extends Handler {
        @Override
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case NOPAPER:
                    noPaperDlg();
                    break;
                case LOWBATTERY:
                    AlertDialog.Builder alertDialog = new AlertDialog.Builder(com.codeleven.joomerchant.activity.Endofreport_Activity.this);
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
                    Toast.makeText(com.codeleven.joomerchant.activity.Endofreport_Activity.this, R.string.maker_not_find, Toast.LENGTH_SHORT).show();
                    break;
                case PRINTCONTENT:
                    new contentPrintThread().start();
                    break;
                case PRINTVERSION:

                case CANCELPROMPT:
                    if (progressDialog != null && !com.codeleven.joomerchant.activity.Endofreport_Activity.this.isFinishing()) {
                        progressDialog.dismiss();
                        progressDialog = null;
                    }
                    break;
                case OVERHEAT:
                    AlertDialog.Builder overHeatDialog = new AlertDialog.Builder(com.codeleven.joomerchant.activity.Endofreport_Activity.this);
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
                    Toast.makeText(com.codeleven.joomerchant.activity.Endofreport_Activity.this, "Print Error!", Toast.LENGTH_LONG).show();
                    break;
            }
        }
    }
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.endofreport_activity);
        Constants.alramstart=true;
        handler = new MyHandler();
        mtotalorders = findViewById(R.id.totalorders);
        mTotalcardorders = findViewById(R.id.totalcardorders);
        mtotalcashorders = findViewById(R.id.totalcashorders);
        mtotalcashpayments = findViewById(R.id.totalcashpa);
        mtotalcardpayments = findViewById(R.id.totalcardpayments);
        mtotalamount = findViewById(R.id.totalamount);
        print = findViewById(R.id.print);
        back = findViewById(R.id.ivBack);
        toolbar = (Toolbar) findViewById(R.id.toolbar);
        session = new Session(com.codeleven.joomerchant.activity.Endofreport_Activity.this);
        HashMap<String, String> user = session.getEmployeeDetails();
        resaddr = user.get(Session.RES_ADDRESS);
        resphno = user.get(Session.RES_PHONENUMBER);
        reaname = user.get(Session.RES_NAME);
        token= sessionUrl.getString("token","");
        db = new Databasesql(Endofreport_Activity.this, DATABASE_NAME, null, DATABASE_VERSION);
        Log.d("Reading: ", "Reading all contacts..");
        url_model = db.geturlll();
        Log.d("qwe", url_model.toString());
        if(url_model.size()==0){
        }else {
            urlid = url_model.get(0).getId();
            baseurll  = url_model.get(0).getBaseurl();
            Log.d("baseurll",baseurll);
        }
        new getdeatils().execute();
        SunmiPrintHelper.getInstance().initSunmiPrinterService(this);

        print.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
            @Override
            public void onClick(View v) {
                if (!NetworkUtil.isInternetAvailable(Endofreport_Activity.this)) {
                    runOnUiThread(() -> Toast.makeText(Endofreport_Activity.this, "No Internet", Toast.LENGTH_SHORT).show());
                }else {
                    try {

                        double totalcash = Double.parseDouble(dataorder.getTotalcash());
                        double totalcard = Double.parseDouble(dataorder.getTotalcard());
                        double totalamt = Double.parseDouble(dataorder.getTotalamount());
                        String formattedCash = String.format("%.2f", totalcash);
                        String formattedCard = String.format("%.2f", totalcard);
                        String formattedAmt = String.format("%.2f", totalamt);
                        endofreportmodelData todayReport = new endofreportmodelData();
                        todayReport.setTotalcashorders(dataorder.getTotalcashorders());
                        todayReport.setTotalcash(formattedCash);
                        todayReport.setTotalcardorders(dataorder.getTotalcardorders());
                        todayReport.setTotalcard(formattedCard);
                        todayReport.setTotalamount(formattedAmt);
                        // Now call your Sunmi Print Helper
//                        SunmiPrintHelper.getInstance().printTodayReport(todayReport, Endofreport_Activity.this);
                        String formattedText = generateFormattedReportText(todayReport, Endofreport_Activity.this);
                        // ✅ Send to Wi-Fi printer

                        Intent intent = new Intent();
                        intent.setComponent(new ComponentName("com.example.posprint", "com.example.posprint.MainActivity"));
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        intent.putExtra("formattedText", formattedText);
                        startActivity(intent);

                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        });



        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(getApplicationContext(), Homenewactivity.class);
                startActivity(i);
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

    private String generateFormattedReportText(endofreportmodelData model, Context context) {
        SharedPreferences pref = context.getSharedPreferences("MyPrefsFont", Context.MODE_PRIVATE);
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String restaurantName = prefs.getString("restaurant_name", "Restaurant").toUpperCase();
        String restaurantPhone = prefs.getString("restaurant_phone", "Phone");
        String address = prefs.getString("address", "Address");

        StringBuilder text = new StringBuilder();

        text.append("[C]<font size='big'><b>").append(restaurantName).append("</b></font>\n");
        text.append("[C]").append(address).append("\n");
        text.append("[C]").append(restaurantPhone).append("\n");
        text.append("[C]==========================================\n");
        text.append("[C]<b>TODAY'S REPORT</b>\n");
        text.append("\n");

        // Use padded columns to utilize full width
        text.append(formatWideLine("Total cash orders", String.valueOf(model.getTotalcashorders()))).append("\n");
        text.append(formatWideLine("Total cash", "$" + model.getTotalcash())).append("\n");
        text.append(formatWideLine("Total card orders", String.valueOf(model.getTotalcardorders()))).append("\n");
        text.append(formatWideLine("Total card payment", "$" + model.getTotalcard())).append("\n");
        text.append(formatWideLine("Total Amount", "$" + model.getTotalamount())).append("\n");

//        text.append("[C]==========================================\n");
        text.append("\n\n");

        return text.toString();
    }
    private String formatWideLine(String left, String right) {
        int totalWidth = 42; // Width in characters for 80mm paper
        int leftWidth = totalWidth - right.length();
        if (left.length() > leftWidth) {
            left = left.substring(0, leftWidth - 1); // Truncate if needed
        }
        return "[L]" + String.format("%-" + leftWidth + "s%s", left, right);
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
            String url=  baseurll+"merchant/" +"merreport";
            final String jsonStr = sh.makeServiceCall(url,token);
            if (jsonStr != null) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (jsonStr.equals("error")) {
                        } else {
                            ordermodell = new Gson().fromJson(jsonStr, endofreportmodel.class);
                            dataorder = ordermodell.getData();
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
            if (!NetworkUtil.isInternetAvailable(Endofreport_Activity.this)) {
                runOnUiThread(() -> Toast.makeText(Endofreport_Activity.this, "No Internet", Toast.LENGTH_SHORT).show());
            }else {
                try {
                    mtotalorders.setText(dataorder.getTotalorders());
                    mTotalcardorders.setText(dataorder.getTotalcardorders());
                    mtotalcashorders.setText(dataorder.getTotalcashorders());
                    totalcash = Double.parseDouble(dataorder.getTotalcash());
                    totalcard = Double.parseDouble(dataorder.getTotalcard());
                    totalamt = Double.parseDouble(dataorder.getTotalamount());
                    roundOfftotalcash = (double) Math.round(totalcash * 100) / 100;
                    roundOfftotalcard = (double) Math.round(totalcard * 100) / 100;
                    roundOfftotalamt = (double) Math.round(totalamt * 100) / 100;
                    String formattedCash = String.format("%.2f", totalcash);
                    String formattedCard = String.format("%.2f", totalcard);
                    String formattedAmt = String.format("%.2f", totalamt);
                    mtotalcashpayments.setText("$ " + formattedCash);
                    mtotalcardpayments.setText("$ " + formattedCard);
                    mtotalamount.setText("$ " + formattedAmt);
                }catch (Exception e) {
                    throw new RuntimeException(e);
                }

            }
        }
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
    private void noPaperDlg() {
        AlertDialog.Builder dlg = new AlertDialog.Builder(com.codeleven.joomerchant.activity.Endofreport_Activity.this);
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
                mUsbThermalPrinter.setTextSize(26);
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
        if (progressDialog != null && !com.codeleven.joomerchant.activity.Endofreport_Activity.this.isFinishing()) {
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
