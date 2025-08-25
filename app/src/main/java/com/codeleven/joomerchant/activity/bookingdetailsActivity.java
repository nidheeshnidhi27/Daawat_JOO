package com.codeleven.joomerchant.activity;

import static com.codeleven.joomerchant.util.Session.PREF_NAME;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.text.Html;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.codeleven.joomerchant.Model.bookingdata;
import com.codeleven.joomerchant.Model.bookingdetaildatamodel;
import com.codeleven.joomerchant.Model.bookingdetailmodel;
import com.codeleven.joomerchant.Model.bookingstatus;
import com.codeleven.joomerchant.Model.endofreportmodelData;
import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.database.Databasesql;
import com.codeleven.joomerchant.http.httprequest;
import com.codeleven.joomerchant.util.Constants;
import com.codeleven.joomerchant.util.Session;
import com.codeleven.joomerchant.util.SunmiPrintHelper;
import com.codeleven.joomerchant.util.sessionUrl;
import com.google.gson.Gson;
import com.telpo.tps550.api.TelpoException;
import com.telpo.tps550.api.printer.UsbThermalPrinter;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class bookingdetailsActivity extends AppCompatActivity {

    TextView mstatus,mname,memail,mphone,mnotes,mdate,mdob,mtime,mcouponcount,mcouponname
            ,mcoupontotal,mbookingid,mbooktype, mNote,mbookexp,noofgut;
    RelativeLayout reNote;
    LinearLayout copondetails,coupondata;
    Button accept,reject,edit,save,cancel;
    Toolbar toolbar;
    String id,token;
    Session session;
    bookingdetailmodel databooking;
    public List<bookingdetaildatamodel> detaildatabooking = new ArrayList<>();
    bookingdata bookingst;
    ImageView print,back;
    String bok;
    private String printVersion;
    private final int NOPAPER = 3;
    private final int LOWBATTERY = 4;
    private final int PRINTVERSION = 5;
    private final int PRINTCONTENT = 9;
    private final int CANCELPROMPT = 10;
    private final int PRINTERR = 11;
    private final int OVERHEAT = 12;
    private final int NOBLACKBLOCK = 15;
    private Boolean nopaper = false, isPrint = false;
    MyHandler handler;
    public static String printContent;
    private final int leftDistance = 0;
    private int lineDistance;
    private int wordFont;
    private int printGray;
    private ProgressDialog progressDialog;
    private final static int MAX_LEFT_DISTANCE = 255;
    ProgressDialog dialog;
    private String Result;
    UsbThermalPrinter mUsbThermalPrinter = new UsbThermalPrinter(bookingdetailsActivity.this);
    String resaddr, reaname, resphno,b_per;
    MediaPlayer mp;
    int noofprint,fontsize;
     ProgressDialog progressDoalog;
    List<com.codeleven.joomerchant.Model.url_model> url_model;
    String baseurll;
    Databasesql db;
    String  fontsizee;
    int urlid;
    private static final String DATABASE_NAME = "JOOAPP";
    private static final int DATABASE_VERSION = 2;
    int smaltxt,mediumtxt,largetxt;
    FrameLayout progressOverlay;

    public static final int PRINT_REQUEST_CODE = 1001;

    private class MyHandler extends Handler {
        @Override
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case NOPAPER:
                    noPaperDlg();
                    break;
                case LOWBATTERY:
                    AlertDialog.Builder alertDialog = new AlertDialog.Builder(bookingdetailsActivity.this);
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
                    Toast.makeText(bookingdetailsActivity.this, R.string.maker_not_find, Toast.LENGTH_SHORT).show();
                    break;
                case PRINTCONTENT:
                    new contentPrintThread().start();
                    break;
                case PRINTVERSION:
                case CANCELPROMPT:
                    if (progressDialog != null && !bookingdetailsActivity.this.isFinishing()) {
                        progressDialog.dismiss();
                        progressDialog = null;
                    }
                    break;
                case OVERHEAT:
                    AlertDialog.Builder overHeatDialog = new AlertDialog.Builder(bookingdetailsActivity.this);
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
                    Toast.makeText(bookingdetailsActivity.this, "Print Error!", Toast.LENGTH_LONG).show();
                    break;
            }
        }
    }

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bookingdetails);

        SunmiPrintHelper.getInstance().initSunmiPrinterService(this);

        Constants.alramstart=true;
        handler = new MyHandler();
        toolbar = (Toolbar) findViewById(R.id.toolbar);
        mstatus = findViewById(R.id.status);
        mname = findViewById(R.id.name);
        memail= findViewById(R.id.email);
        mphone= findViewById(R.id.phone);
        mnotes= findViewById(R.id.notes);
        mdate= findViewById(R.id.date);
        mdob= findViewById(R.id.dateodbkk);
        mtime= findViewById(R.id.timee);
        accept=findViewById(R.id.acceptorder);
        reject=findViewById(R.id.rejectorder);
        noofgut=findViewById(R.id.noofguest);
        mcouponcount=findViewById(R.id.couponcount);
        mcouponname=findViewById(R.id.txt_countname);
        mcoupontotal=findViewById(R.id.txt_coupon_total);
        copondetails=findViewById(R.id.coupondetails);
        coupondata=findViewById(R.id.coupon_layput);
        mbookingid=findViewById(R.id.heading);
        mbooktype=findViewById(R.id.bkyype);
        reNote = findViewById(R.id.reNote);
        mNote = findViewById(R.id.bkNote);
        mbookexp=findViewById(R.id.bookingidexp);
        back=findViewById(R.id.ivBack);
        edit=findViewById(R.id.editguest);
        save=findViewById(R.id.guestsave);
        cancel=findViewById(R.id.cancelorder);
        db = new Databasesql(bookingdetailsActivity.this, DATABASE_NAME, null, DATABASE_VERSION);
        Log.d("Reading: ", "Reading all contacts..");
        url_model = db.geturlll();
        Log.d("qwe", url_model.toString());
        if(url_model.size()==0){
        }else {
            urlid = url_model.get(0).getId();
            baseurll  = url_model.get(0).getBaseurl();

            Log.d("baseurll",baseurll);
        }

        token=sessionUrl.getString("token","");
        progressDoalog = new ProgressDialog(bookingdetailsActivity.this);
        progressDoalog.setMax(100);
        progressDoalog.setMessage("Loading");
        progressDoalog.setTitle("");
        progressDoalog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        // show it

        noofprint = Integer.parseInt(sessionUrl.getString("noofprint",""));
        smaltxt = Integer.parseInt(sessionUrl.getString("small",""));
        mediumtxt = Integer.parseInt(sessionUrl.getString("medium",""));
        largetxt = Integer.parseInt(sessionUrl.getString("large",""));

        print = findViewById(R.id.print);

        progressOverlay = findViewById(R.id.progress_overlay);
        progressOverlay.setVisibility(View.VISIBLE);

        session = new Session(com.codeleven.joomerchant.activity.bookingdetailsActivity.this);
        HashMap<String, String> user = session.getEmployeeDetails();

        resaddr = user.get(Session.RES_ADDRESS);
        resphno = user.get(Session.RES_PHONENUMBER);
        reaname = user.get(Session.RES_NAME);

        id= getIntent().getExtras().getString("bookingorderid");

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(getApplicationContext(), com.codeleven.joomerchant.activity.Homenewactivity.class);
                startActivity(i);
            }
        });

        accept.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (Homenewactivity.mediaBookingPlayer != null && Homenewactivity.mediaBookingPlayer.isPlaying()) {
                    Homenewactivity.mediaBookingPlayer.stop();
                    Homenewactivity.mediaBookingPlayer.release();
                    Homenewactivity.mediaBookingPlayer = null;
                }
                new getbookingaccept().execute();
            }
        });

        reject.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (Homenewactivity.mediaBookingPlayer != null && Homenewactivity.mediaBookingPlayer.isPlaying()) {
                    Homenewactivity.mediaBookingPlayer.stop();
                    Homenewactivity.mediaBookingPlayer.release();
                    Homenewactivity.mediaBookingPlayer = null;
                }
                new getbookingreject().execute();
            }
        });
        print.setOnClickListener(view -> {
            try {
                printtestst();
            } catch (Exception e) {
                throw new RuntimeException(e);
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
            String url =baseurll+"merchant/"+"merbookdetails"+"?bookid="+id;
            final String jsonStr = sh.makeServiceCall(url,token);


            if (jsonStr != null) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (jsonStr.equals("error")) {
                        } else {
                            progressOverlay.setVisibility(View.GONE);
                            databooking = new Gson().fromJson(jsonStr, bookingdetailmodel.class);
                            detaildatabooking = databooking.getData();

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

            try {
                mstatus.setText(detaildatabooking.get(0).getStatus());
                mname.setText(detaildatabooking.get(0).getBookingName());
                memail.setText(detaildatabooking.get(0).getEmail());
                mphone.setText(detaildatabooking.get(0).getMobile());
                mnotes.setText(detaildatabooking.get(0).getBookingNotes());
//                mdate.setText(detaildatabooking.get(0).getDateCreated());
                mdate.setText(detaildatabooking.get(0).getDateBooking() + " "+ detaildatabooking.get(0).getBookingTime());
                mdob.setText(detaildatabooking.get(0).getDateBooking());
                mtime.setText(detaildatabooking.get(0).getBookingTime());
                noofgut.setText(detaildatabooking.get(0).getNumberGuest());
                mbooktype.setText(detaildatabooking.get(0).getBook_type());
                if(detaildatabooking.get(0).getBookingNotes() == null) {
                    reNote.setVisibility(View.GONE);
                }
                else {
                    reNote.setVisibility(View.VISIBLE);
                    mNote.setText(detaildatabooking.get(0).getBookingNotes());
                }

                String stat = detaildatabooking.get(0).getStatus();
                String couponstatus = detaildatabooking.get(0).getCouponstatus();
                String booktype = detaildatabooking.get(0).getBook_type();
                int bookexp = detaildatabooking.get(0).getExpired();

                if (couponstatus.equals("1")) {
                    mcouponcount.setText(detaildatabooking.get(0).getCouponcount());
                    mcouponname.setText(detaildatabooking.get(0).getCouponname());
                    mcoupontotal.setText(detaildatabooking.get(0).getTotal());
                } else {
                    copondetails.setVisibility(View.GONE);
                    coupondata.setVisibility(View.GONE);
                }
                if (booktype.equals("2")) {
                    String first = "Booking ID :" + id;
                    String next = "<font color='#F86E49'>***</font>";
                    mbookingid.setText(Html.fromHtml(first + next));
                } else {
                    mbookingid.setText("Booking No #" + detaildatabooking.get(0).getBookingId());
                }

                if (bookexp == 1) {
                    mbookexp.setText("Expired");
                    accept.setVisibility(View.GONE);
                    reject.setVisibility(View.GONE);
                }

                if (stat.equals("pending")) {
//                mstatus.setBackgroundColor(Color.parseColor("#F7B900"));
//                mstatus.setBackgroundResource(R.drawable.bg_pending);
                    mstatus.setTextColor(getResources().getColor(R.color.pending_txt));
                    print.setVisibility(View.GONE);
                    if (bookexp == 1) {
                        mbookexp.setText("Expired");
                        accept.setVisibility(View.GONE);
                        reject.setVisibility(View.VISIBLE);
                    } else {
                        accept.setVisibility(View.VISIBLE);
                        reject.setVisibility(View.VISIBLE);
                    }
                } else if (stat.equals("approved")) {
                    mstatus.setTextColor(getResources().getColor(R.color.green_color_2));
//                mstatus.setBackgroundResource(R.drawable.bg_accepted);
//                mstatus.setBackgroundColor(Color.parseColor("#4CAE91"));
                    accept.setVisibility(View.GONE);
                    reject.setVisibility(View.GONE);
                } else if (stat.equals("rejected")) {
                    mstatus.setTextColor(getResources().getColor(R.color.pending_txt));
//                mstatus.setBackgroundResource(R.drawable.bg_reject);
//                mstatus.setBackgroundColor(Color.parseColor("#4CAE91"));
                    accept.setVisibility(View.GONE);
                    reject.setVisibility(View.GONE);
                    print.setVisibility(View.GONE);
                } else if (stat.equals("cancelled")) {
                    mstatus.setTextColor(getResources().getColor(R.color.cancel_txt));
//                mstatus.setBackgroundResource(R.drawable.bg_cancel);
//                mstatus.setBackgroundColor(Color.parseColor("#4CAE91"));
                    accept.setVisibility(View.GONE);
                    reject.setVisibility(View.GONE);
//                cancel.setVisibility(View.GONE);
                }
            }catch (Exception e){
                Log.i("TAG", "onPostExecute: ");
            }
        }
    }
    @TargetApi(Build.VERSION_CODES.CUPCAKE)
    @RequiresApi(api = Build.VERSION_CODES.CUPCAKE)
    private class getedit extends AsyncTask<Void, Void, String> {
        protected void onProgressUpdate(Integer... progress) {
            progressDoalog.show();

        }
        @Override
        protected void onPreExecute() {
            progressDoalog.show();
            progressOverlay.setVisibility(View.VISIBLE);

            super.onPreExecute();

        }
        @RequiresApi(api = Build.VERSION_CODES.O)
        @Override
        protected String doInBackground(Void... params) {
            String jsonStr = "";
            String encodedAuth="" + new String(token);

            URL url = null;
            try {
                url = new URL(baseurll+"merchant/"+"merupdatebook");

                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setReadTimeout(10000);
                conn.setConnectTimeout(15000);
                conn.setRequestProperty ("Authorization", encodedAuth);

                conn.setRequestMethod("POST");
                conn.setDoInput(true);
                conn.setDoOutput(true);

                Uri.Builder builder = new Uri.Builder()
                        .appendQueryParameter("bookid", id)
                        .appendQueryParameter("guest", noofgut.getText().toString());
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

                if (responseCode == HttpURLConnection.HTTP_OK) {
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
            progressDoalog.dismiss();
            progressOverlay.setVisibility(View.GONE);

            if (result.equals("error")) {

                Toast.makeText(bookingdetailsActivity.this,
                        "server error",
                        Toast.LENGTH_LONG).show();

            } else {

                Toast.makeText(bookingdetailsActivity.this,
                        "updated",
                        Toast.LENGTH_LONG).show();
//                Intent i = new Intent(bookingdetailsActivity.this, Homenewactivity.class);
//                startActivity(i);
            }
        }
    }
    @TargetApi(Build.VERSION_CODES.CUPCAKE)
    @RequiresApi(api = Build.VERSION_CODES.CUPCAKE)
    private class getcancel extends AsyncTask<Void, Void, String> {
        protected void onProgressUpdate(Integer... progress) {
            progressDoalog.show();

        }
        @Override
        protected void onPreExecute() {
            progressDoalog.show();
            progressOverlay.setVisibility(View.VISIBLE);
            super.onPreExecute();

        }
        @RequiresApi(api = Build.VERSION_CODES.O)
        @Override
        protected String doInBackground(Void... params) {
            String jsonStr = "";
            String encodedAuth="" + new String(token);

            URL url = null;
            try {
                url = new URL(baseurll+"merchant/"+"merbookcancel");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setReadTimeout(10000);
                conn.setConnectTimeout(15000);
                conn.setRequestProperty ("Authorization", encodedAuth);

                conn.setRequestMethod("POST");
                conn.setDoInput(true);
                conn.setDoOutput(true);

                Uri.Builder builder = new Uri.Builder()
                        .appendQueryParameter("bookid", id);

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

                if (responseCode == HttpURLConnection.HTTP_OK) {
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
            progressDoalog.dismiss();
            progressOverlay.setVisibility(View.GONE);

            if (result.equals("error")) {

                Toast.makeText(bookingdetailsActivity.this,
                        "server error",
                        Toast.LENGTH_LONG).show();

            } else {

                Toast.makeText(bookingdetailsActivity.this,
                        "booking Canceled",
                        Toast.LENGTH_LONG).show();
                Intent i = new Intent(bookingdetailsActivity.this, Homenewactivity.class);
                startActivity(i);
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
            progressOverlay.setVisibility(View.VISIBLE);
            super.onPreExecute();

        }
        @RequiresApi(api = Build.VERSION_CODES.O)
        @Override
        protected Void doInBackground(Void... params) {
            httprequest sh = new httprequest();
            String url = baseurll+"merchant/"+"merbookaccept"+"?bookid="+id;
            final String jsonStr = sh.makeServiceCall(url,token);

            if (jsonStr != null) {
                runOnUiThread(() -> {
                    if (jsonStr.equals("error")) {
                        Toast.makeText(bookingdetailsActivity.this,
                                "Server error",
                                Toast.LENGTH_LONG).show();
                    } else {
                        bookingst = new Gson().fromJson(jsonStr, bookingdata.class);
                        bok = bookingst.getData().get(0).getStatus();
                        try {
                            isPrint = false;
                            printtestst(); // This will now wait for MainActivity to finish
                        } catch (Exception e) {
                            throw new RuntimeException(e);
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
            progressOverlay.setVisibility(View.GONE);

        }
    }



    private class getbookingreject extends AsyncTask<Void, Void, Void> {
        protected void onProgressUpdate(Integer... progress) {
        }

        @Override
        protected void onPreExecute() {

            super.onPreExecute();
            progressDoalog.show();
            progressOverlay.setVisibility(View.VISIBLE);

        }
        @RequiresApi(api = Build.VERSION_CODES.O)
        @Override
        protected Void doInBackground(Void... params) {
            httprequest sh = new httprequest();
            String url = baseurll+"merchant/"+"merbookrejects"+"?bookid="+id;
            final String jsonStr = sh.makeServiceCall(url,token);


            if (jsonStr != null) {
                runOnUiThread(new Runnable() {
                    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
                    @Override
                    public void run() {
                        if (jsonStr.equals("error")) {

                            Toast.makeText(bookingdetailsActivity.this,
                                    "server error",
                                    Toast.LENGTH_LONG).show();
                        } else {
//                            for(int i=0;i<noofprint;i++){
//                            printtest();
//                            }
                            /*Toast.makeText(com.codeleven.joomerchant.activity.bookingdetailsActivity.this,
                                    "Booking Rejected",
                                    Toast.LENGTH_LONG).show();*/
                            Intent i = new Intent(com.codeleven.joomerchant.activity.bookingdetailsActivity.this, Homenewactivity.class);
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
            progressOverlay.setVisibility(View.GONE);

        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PRINT_REQUEST_CODE) {
            Toast.makeText(this, "Booking Accepted", Toast.LENGTH_LONG).show();
            Intent i = new Intent(bookingdetailsActivity.this, Homenewactivity.class);
            startActivity(i);
        }
    }


    public void printtestst() {
        try {
            String bStatus = "";

            if (!isPrint && detaildatabooking != null && !detaildatabooking.isEmpty()) {
                bStatus = detaildatabooking.get(0).getStatus();
            } else if (bookingst != null && bookingst.getData() != null && !bookingst.getData().isEmpty()) {
                bStatus = bookingst.getData().get(0).getStatus();
            } else {
                Toast.makeText(this, "Booking data not available", Toast.LENGTH_SHORT).show();
                return;
            }

            if (detaildatabooking != null && !detaildatabooking.isEmpty()) {
                String formattedText = generateFormattedBookingText(detaildatabooking, bStatus, this);

                Intent intent = new Intent();
                intent.setComponent(new ComponentName("com.example.posprint", "com.example.posprint.MainActivity"));
                intent.putExtra("formattedText", formattedText);
                startActivityForResult(intent, PRINT_REQUEST_CODE);
            }

        } catch (Exception e) {
            Log.e("TAG", "Error in printtestst: " + e.getMessage(), e);
            Toast.makeText(this, "Error occurred while printing", Toast.LENGTH_SHORT).show();
        }
    }


    public String generateFormattedBookingText(List<bookingdetaildatamodel> model, String bookingStatus, Context context) {
        SharedPreferences pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String restaurantName = pref.getString("restaurant_name", "Restaurant").toUpperCase();
        String restaurantPhone = pref.getString("restaurant_phone", "Phone");
        String address = pref.getString("address", "Address");

        StringBuilder builder = new StringBuilder();

        builder.append("[C]<font size='big'><b>").append(restaurantName).append("</b></font>\n");
        builder.append("[C]").append(address).append("\n");
        builder.append("[C]").append(restaurantPhone).append("\n");
        builder.append("[C]==========================================\n");

        builder.append("[C]<b>BOOKING ID : #").append(model.get(0).getBookingId()).append("</b>\n");
//        builder.append("[C]<b>").append(bookingStatus.toUpperCase()).append("</b>\n");
        builder.append("[C]<b>").append("APPROVED").append("</b>\n");
//        builder.append("[C]==========================================\n");
        builder.append("[C]------------------------------------------\n");

        // Use wide format for fields
        builder.append("Name : ").append(model.get(0).getBookingName()).append("\n");
        builder.append("Email: ").append(model.get(0).getEmail()).append("\n");
        builder.append("Phone: ").append(model.get(0).getMobile()).append("\n");
        builder.append("Guests: ").append( model.get(0).getNumberGuest()).append("\n");
        builder.append("Date: ").append( model.get(0).getDateBooking()).append("\n");
        builder.append("Time: ").append( model.get(0).getBookingTime()).append("\n");

        // Handle booking notes separately for better layout
        if (model.get(0).getBookingNotes() != null && !model.get(0).getBookingNotes().trim().isEmpty()) {
            builder.append("[L]Booking Notes: ").append(model.get(0).getBookingNotes()).append("\n");
        }

//        builder.append("[C]==========================================\n");
        builder.append("[C]------------------------------------------\n");
        builder.append("[C]PLEASE RETAIN RECEIPT\n");
        builder.append("[C]THANK YOU\n");

        return builder.toString();
    }
    private String formatWideLine(String label, String value) {
        int totalWidth = 42; // Suitable for 80mm paper
        int rightLength = value != null ? value.length() : 0;
        int leftWidth = totalWidth - rightLength;

        if (label.length() > leftWidth - 2) { // truncate if needed
            label = label.substring(0, leftWidth - 2);
        }

        return "[L]" + String.format("%-" + leftWidth + "s%s", label + " :", value);
    }



    private void noPaperDlg() {
        AlertDialog.Builder dlg = new AlertDialog.Builder(bookingdetailsActivity.this);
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
                mUsbThermalPrinter.setLeftIndent(leftDistance);
                mUsbThermalPrinter.setLineSpace(lineDistance);
                mUsbThermalPrinter.setTextSize(fontsize);
                mUsbThermalPrinter.setBold(true);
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
        if (progressDialog != null && !com.codeleven.joomerchant.activity.bookingdetailsActivity.this.isFinishing()) {
            progressDialog.dismiss();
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
