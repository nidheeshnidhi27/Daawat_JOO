package com.codeleven.joomerchant.activity;

import static com.codeleven.joomerchant.util.Session.PREF_NAME;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.MediaPlayer;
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
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.codeleven.joomerchant.Adapter.detailadpter;
import com.codeleven.joomerchant.Model.Addon;
import com.codeleven.joomerchant.Model.orderdatamodel;
import com.codeleven.joomerchant.Model.orderdetailmodel;
import com.codeleven.joomerchant.Model.ordermodel;
import com.codeleven.joomerchant.Model.popaddaon;
import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.database.Databasesql;
import com.codeleven.joomerchant.http.httprequest;
import com.codeleven.joomerchant.smartdialogbox.SmartDialog;
import com.codeleven.joomerchant.smartdialogbox.SmartDialogBuilder;
import com.codeleven.joomerchant.smartdialogbox.SmartDialogClickListener;
import com.codeleven.joomerchant.util.Constants;
import com.codeleven.joomerchant.util.Session;
import com.codeleven.joomerchant.util.sessionUrl;
import com.google.gson.Gson;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.telpo.tps550.api.TelpoException;
import com.telpo.tps550.api.printer.UsbThermalPrinter;
import com.telpo.tps550.api.util.StringUtil;
import com.telpo.tps550.api.util.SystemUtil;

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
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;

import javax.net.ssl.HttpsURLConnection;

import com.codeleven.joomerchant.util.SunmiPrintHelper;

public class Order_Detail_New_activity extends Activity implements View.OnClickListener {

    private static final String TAG = "printer";
    TextView mstatus, morderno, mordername, mtrntypemode, mtrntype, mpaymenttypemode, mpaymenttype, mdatemode, mdate, mtimemode, mtime, minstrmode, minstr, subtotal, total, mtablemode, mtable,
              memailmaode, memail, madrrmode, madrr, mphoneno, mphno,  mPreorder, deliveryfee ,mdiscount,mgrandtotal,mdeltime;

    private RecyclerView ordersListView;
    Toolbar toolbar;
    Button time15mins, time30mins, time45mins, time60mins, time75mins, time90mins,rejectorder;
    ImageView print,back;
    public orderdatamodel dataorder;
    public List<orderdetailmodel> itemsorder = new ArrayList<>();
    public List<popaddaon> itemsaddonorder = new ArrayList<>();

    public ArrayList<List<popaddaon>> list = new ArrayList<List<popaddaon>>();
    public ordermodel ordermodell;
    public orderdetailmodel orderdetailmodelmodell;
    RelativeLayout rel1, rel2, rel3, rel4, rel5, relphno, retyy,reldel,relpreorder,rel_acceptpopup;

    String datasit;
    String datasit1[];
    String id, order_value, memberid;
    MediaPlayer mp;

    String resid, resaddr, reaname, resphno;
    String deliverytime;
    String deliverytimeinprint;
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
    MyHandler handler;
    public static String barcodeStr;
    public static String qrcodeStr,rejectbutton;
    public static int paperWalk;
    public static String printContent;
    public static String printContent1;
    public static String printContent2;
    public static String printContent3;
    public static String printContent4;
    public static String printContent5;
    private final int leftDistance = 0;
    private int lineDistance;
    private int wordFont;
    private int printGray;
    private ProgressDialog progressDialog;
    private final static int MAX_LEFT_DISTANCE = 255;
    ProgressDialog dialog;
    private String Result;
//    ListView listView;
    String valuemin;
    detailadpter adapter;
    Context mctxt;
    View view_adr,view_preorder,view_delfee;
    List<com.codeleven.joomerchant.Model.url_model> url_model;
    String baseurll;
    Databasesql db;
    String  fontsizee,token;
    int urlid;
    private static final String DATABASE_NAME = "JOOAPP";
    private static final int DATABASE_VERSION = 2;
    int noofprint, fontsize,txtsize,align,grayscale,ftwidth,ftheight;
    int smaltxt,mediumtxt,largetxt;

    ProgressBar pBar;

    FrameLayout progressOverlay;
    Boolean bold;
    popaddaon popaddaon$ia;
    ProgressDialog progressDoalog;
    UsbThermalPrinter mUsbThermalPrinter = new UsbThermalPrinter(com.codeleven.joomerchant.activity.Order_Detail_New_activity.this);

    private boolean shouldPrintAfterDetails = false;
    private static final int PRINT_REQUEST_CODE = 2001;

    private class MyHandler extends Handler {
        @Override
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case NOPAPER:
                    noPaperDlg();
                    break;
                case LOWBATTERY:
                    AlertDialog.Builder alertDialog = new AlertDialog.Builder(com.codeleven.joomerchant.activity.Order_Detail_New_activity.this);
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
                    Toast.makeText(com.codeleven.joomerchant.activity.Order_Detail_New_activity.this, R.string.maker_not_find, Toast.LENGTH_SHORT).show();
                    break;
                case PRINTCONTENT:
                    new contentPrintThread().start();
                    break;

                case PRINTVERSION:


                case CANCELPROMPT:
                    if (progressDialog != null && !com.codeleven.joomerchant.activity.Order_Detail_New_activity.this.isFinishing()) {
                        progressDialog.dismiss();
                        progressDialog = null;
                    }
                    break;
                case OVERHEAT:
                    AlertDialog.Builder overHeatDialog = new AlertDialog.Builder(com.codeleven.joomerchant.activity.Order_Detail_New_activity.this);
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
                    Log.d("Print Error!", "Print Error!");
                    break;
            }
        }
    }

    @SuppressLint("MissingInflatedId")
    @TargetApi(Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.details_new_activity);

//        TODO_NIDHI
        SunmiPrintHelper.getInstance().initSunmiPrinterService(this);

        handler = new MyHandler();
        Constants.alramstart=true;
        token=sessionUrl.getString("token","");
        IntentFilter pIntentFilter = new IntentFilter();
        pIntentFilter.addAction(Intent.ACTION_BATTERY_CHANGED);
        pIntentFilter.addAction("android.intent.action.BATTERY_CAPACITY_EVENT");
        session = new Session(Order_Detail_New_activity.this);
        HashMap<String, String> user = session.getEmployeeDetails();
        resaddr = user.get(Session.RES_ADDRESS);
        resphno = user.get(Session.RES_PHONENUMBER);
        reaname = user.get(Session.RES_NAME);
        db = new Databasesql(Order_Detail_New_activity.this, DATABASE_NAME, null, DATABASE_VERSION);
        Log.d("Reading: ", "Reading all contacts..");
        url_model = db.geturlll();
        Log.d("qwe", url_model.toString());
        if(url_model.size()==0){
        }else {
            urlid = url_model.get(0).getId();
            baseurll  = url_model.get(0).getBaseurl();
            Log.d("baseurll",baseurll);
        }

        noofprint = Integer.parseInt(sessionUrl.getString("noofprint", ""));
        smaltxt = Integer.parseInt(sessionUrl.getString("small",""));
        mediumtxt = Integer.parseInt(sessionUrl.getString("medium",""));
        largetxt = Integer.parseInt(sessionUrl.getString("large",""));

        toolbar = (Toolbar) findViewById(R.id.toolbar);
        mstatus = findViewById(R.id.status);
        morderno = findViewById(R.id.heading);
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
        mtablemode = findViewById(R.id.dinetype);
        mtable = findViewById(R.id.dinetype1);
        memailmaode = findViewById(R.id.email);
        memail = findViewById(R.id.eamili);
        madrrmode = findViewById(R.id.addr);
        madrr = findViewById(R.id.adrrss);
        mphoneno = findViewById(R.id.phnumbermode);
        mphno = findViewById(R.id.phnumber);
        back = findViewById(R.id.ivBack);
        view_adr=findViewById(R.id.view_adr);
        view_preorder=findViewById(R.id.view_preorder);
        view_delfee=findViewById(R.id.views_delfee);
        back.setVisibility(View.VISIBLE);
//        accept = findViewById(R.id.acceptorder);
        print = findViewById(R.id.print);
        ordersListView = findViewById(R.id.OrdersList);
//        toolbar.setNavigationIcon(R.drawable.back);
        editText_delverytime = findViewById(R.id.editText_deliverytime);
//        listView = findViewById(R.id.listview);
        rejectorder = findViewById(R.id.rejectorder);


        progressDoalog = new ProgressDialog(Order_Detail_New_activity.this);
        progressDoalog.setMax(100);
        progressDoalog.setMessage("Loading");
        progressDoalog.setTitle("");
        progressDoalog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        time15mins  = findViewById(R.id.time15mins);
        time30mins = findViewById(R.id.time35mins);
        time45mins = findViewById(R.id.time45mins);
        time60mins = findViewById(R.id.time60mins);
        time75mins = findViewById(R.id.time75mins);
        time90mins= findViewById(R.id.time90mins);

        time15mins.setOnClickListener(this);
        time30mins.setOnClickListener(this);
        time45mins.setOnClickListener(this);
        time60mins.setOnClickListener(this);
        time75mins.setOnClickListener(this);
        time90mins.setOnClickListener(this);
        back.setOnClickListener(this);

        mdiscount = findViewById(R.id.mdiscount);
        subtotal = findViewById(R.id.msubtotal);
        total = findViewById(R.id.mtotal);
        deliveryfee = findViewById(R.id.mdelivery);
        mgrandtotal = findViewById(R.id.mgrandtotal);
        mPreorder = findViewById(R.id.mpreorder);
        mdeltime = findViewById(R.id.mdeltime);
        id = getIntent().getExtras().getString("orderid");

        rel1 = findViewById(R.id.rell);
        rel2 = findViewById(R.id.relat);
        rel3 = findViewById(R.id.re6);
        rel4 = findViewById(R.id.relatfg);
        rel5 = findViewById(R.id.rel_delivery);
        relphno = findViewById(R.id.relatfg);
        retyy = findViewById(R.id.retyy);
        reldel = findViewById(R.id.rel_deliverytime);
        relpreorder = findViewById(R.id.re77);
        rel_acceptpopup = findViewById(R.id.acceptpopup);

        pBar = findViewById(R.id.pBar);
        progressOverlay = findViewById(R.id.progress_overlay);
        progressOverlay.setVisibility(View.VISIBLE);

        ordersListView.setHasFixedSize(true);
        ordersListView.addItemDecoration(new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));

        ordersListView.setLayoutManager(new LinearLayoutManager(this));
        ordersListView.setAdapter(adapter);

        if (SystemUtil.getDeviceType() == StringUtil.DeviceModelEnum.TPS900.ordinal()) {
        }
        if (SystemUtil.getDeviceType() == StringUtil.DeviceModelEnum.TPS900.ordinal()) {
        }
        new getdeatils().execute();

        rejectorder.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
            @Override
            public void onClick(View v) {
                new SmartDialogBuilder(Order_Detail_New_activity.this)
                        .setSubTitle("Are you sure you want to Reject?")
                        .setCancalable(false)
                        .setNegativeButtonHide(false)
                        .setPositiveButton("Yes", new SmartDialogClickListener() {
                            @Override
                            public void onClick(SmartDialog smartDialog) {

                                if (Homenewactivity.mediaPlayer != null && Homenewactivity.mediaPlayer.isPlaying()) {
                                    Homenewactivity.mediaPlayer.stop();
                                    Homenewactivity.mediaPlayer.release();
                                    Homenewactivity.mediaPlayer = null;
                                }
//                                progressDialog.show();
                                progressOverlay.setVisibility(View.VISIBLE);
                                new getreject().execute();
                            }
                        }).setNegativeButton("No", new SmartDialogClickListener() {
                    @Override
                    public void onClick(SmartDialog smartDialog) {
                        smartDialog.dismiss();
                        progressOverlay.setVisibility(View.GONE);
                    }
                }).build().show();
            }
        });

        print.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    String formattedText = generateFormattedOrderText(ordermodell, Order_Detail_New_activity.this); // new method

                    Intent intent = new Intent();
                    intent.setComponent(new ComponentName("com.example.posprint", "com.example.posprint.MainActivity"));
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    intent.putExtra("formattedText", formattedText);
//                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(Order_Detail_New_activity.this, "Error during printing", Toast.LENGTH_SHORT).show();
                }
            }
        });

        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    mUsbThermalPrinter.start(0);
                    mUsbThermalPrinter.reset();
                    printVersion = mUsbThermalPrinter.getVersion();
                    int st = mUsbThermalPrinter.checkStatus();
                    Log.e("yw", "status" + " " + st);
                } catch (TelpoException e) {
                    Log.e("yw", "status  111" + " " + e.toString());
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

    public static String generateFormattedOrderText(ordermodel orderDetail, Context context) {
        SharedPreferences pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String restaurantName = pref.getString("restaurant_name", "Restaurant").toUpperCase();
        String restaurantPhone = pref.getString("restaurant_phone", "Phone");
        String address = pref.getString("address", "Address");

        StringBuilder sb = new StringBuilder();

        sb.append("[C]<font size='big'><b>").append(restaurantName).append("</b></font>\n");
        sb.append("[C]").append(address).append("\n");
        sb.append("[C]").append(restaurantPhone).append("\n");
        sb.append("[C]==========================================\n");

        sb.append("[C]<b>ORDER ID : #").append(orderDetail.getData().getId()).append("</b>\n");
        sb.append("[C]** ").append(orderDetail.getData().getOrderType().toUpperCase()).append(" **\n");

        String paymentMethod = orderDetail.getData().getPaymentMethod();
        String paymentStatus = paymentMethod.equalsIgnoreCase("cashondelivery") ? "** NOT PAID **" : "** PAID **";
        sb.append("[C]").append(paymentStatus).append("\n");

        try {
            SimpleDateFormat apiFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
            Date date = apiFormat.parse(orderDetail.getData().getOrderTime());
            SimpleDateFormat displayFormat = new SimpleDateFormat("dd-MM-yyyy hh:mm a", Locale.getDefault());
            String formattedOrderTime = displayFormat.format(date).replace("AM", "am").replace("PM", "pm");
            sb.append("[C]").append(formattedOrderTime).append("\n");
        } catch (ParseException e) {
            sb.append("[C]").append(orderDetail.getData().getOrderTime()).append("\n");
        }

        sb.append("------------------------------------------\n");

        sb.append("[L]Name  : ").append(orderDetail.getData().getFirstname()).append(" ").append(orderDetail.getData().getLastname()).append("\n");
        sb.append("[L]Phone  : ").append(orderDetail.getData().getContactno()).append("\n");

        if (orderDetail.getData().getOrderType().trim().equalsIgnoreCase("delivery")) {
            sb.append("[L]Address  : ").append(orderDetail.getData().getAddress()).append("\n");
            sb.append("[L]Postal Code  : ").append(orderDetail.getData().getPostcode()).append("\n");
            sb.append("[L]Instruction  : ").append(orderDetail.getData().getInstruction()).append("\n");
        }

        sb.append("------------------------------------------\n");
        sb.append(String.format("[L]%-6s %-28s %6s\n", "Qty", "Item", "Amt"));
        sb.append("------------------------------------------\n");

        for (orderdetailmodel item : orderDetail.getDetails()) {
            sb.append(String.format("[L]%-6s %-28s %6s\n", item.getQuantity(), truncateString(item.getItem().toUpperCase(), 28), item.getAmount()));

            for (Addon addon : item.getAddon()) {
                if (!addon.getAdName().isBlank()) {
                    sb.append(String.format("[L]   + %s x %s (%s)\n", addon.getAdQty(), addon.getAdName(), addon.getAdPrice()));
                }
            }

            if (!item.getOther().isEmpty()) {
                sb.append("[L]   Note: ").append(item.getOther()).append("\n");
            }
        }

        sb.append("------------------------------------------\n");

        sb.append(formatWideLine("SUB TOTAL", orderDetail.getData().getSubTotal(), false,false, true)).append("\n");
        sb.append(formatWideLine("DISCOUNT", orderDetail.getData().getDiscount(), false,false, true)).append("\n");

        if (!orderDetail.getData().getDeliveryfee().isEmpty()) {
            sb.append(formatWideLine("DELIVERY FEE", orderDetail.getData().getDeliveryfee(), false,false, true)).append("\n");
        }

        sb.append(formatWideLine("GRAND TOTAL", orderDetail.getData().getGrandtotal(), true,true, true)).append("\n");
        sb.append(formatWideLine("Accepted for", orderDetail.getData().getDeliverytime(), false,false,false)).append("\n");

        sb.append("------------------------------------------\n");
        sb.append("[C]PLEASE RETAIN RECEIPT\n");
        sb.append("[C]THANK YOU\n");

        return sb.toString();
    }


    private static String formatWideLine(String label, String value, boolean bold, boolean largeFont, boolean isCurrency) {
        int totalWidth = 42;

//        String visibleValue = value != null ? (isCurrency ? "\u00A3" + value : value) : "";
        String visibleValue = value != null ? (isCurrency ? "$" + value : value) : "";

        int rightLength = visibleValue.length();
        int leftWidth = totalWidth - rightLength;

        if (label.length() > leftWidth - 2) {
            label = label.substring(0, leftWidth - 2);
        }

        String text = String.format("%-" + leftWidth + "s%s", label + " :", visibleValue);

        if (bold && largeFont) {
            return "[L]<font size='medium'><b>" + text + "</b></font>";
        } else if (bold) {
            return "[L]<b>" + text + "</b>";
        } else if (largeFont) {
            return "[L]<font size='medium'>" + text + "</font>";
        } else {
            return "[L]" + text;
        }
    }




    private static String truncateString(String input, int maxLength) {
        if (input.length() <= maxLength) return input;
        return input.substring(0, maxLength - 1) + "…";
    }



    public static String centerText(String text) {
        int totalWidth = 50; // adjust based on your paper width
        if (text.length() >= totalWidth) return text;

        int padding = (totalWidth - text.length()) / 2;
        return String.format("%" + (padding + text.length()) + "s", text);
    }



    @Override
    public void onClick(View view) {
        int id=view.getId();
        if (id == R.id.time15mins) {
            deliverytime = "15";
            deliverytimeinprint = "00:15:00";
            valuemin = time15mins.getText().toString();
            new getapprovve().execute();
        } else if (id == R.id.time35mins) {
            deliverytime = "30";
            deliverytimeinprint = "00:30:00";
            valuemin = time30mins.getText().toString();
            new getapprovve().execute();
        } else if (id == R.id.time45mins) {
            deliverytime = "45";
            deliverytimeinprint = "00:45:00";
            valuemin = time45mins.getText().toString();
            new getapprovve().execute();
        } else if (id == R.id.time60mins) {
            deliverytime = "60";
            deliverytimeinprint = "01:00:00";
            valuemin = time60mins.getText().toString();
            new getapprovve().execute();
        } else if (id == R.id.time75mins) {
            deliverytime = "75";
            deliverytimeinprint = "01:15:00";
            valuemin = time75mins.getText().toString();
            new getapprovve().execute();
        } else if (id == R.id.time90mins) {
            deliverytime = "90";
            deliverytimeinprint = "01:30:00";
            valuemin = time90mins.getText().toString();
            new getapprovve().execute();
        } else if (id == R.id.ivBack) {
            Intent i = new Intent(getApplicationContext(), Homenewactivity.class);
            startActivity(i);
        }
        if (Homenewactivity.mediaPlayer != null && Homenewactivity.mediaPlayer.isPlaying()) {
            Homenewactivity.mediaPlayer.stop();
            Homenewactivity.mediaPlayer.release();
            Homenewactivity.mediaPlayer = null;
        }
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
            String url = baseurll+"merchant/"+"merorderdetails?orderid=" + id;

            final String jsonStr = sh.makeServiceCall(url,token);

            if (jsonStr != null) {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        if (!jsonStr.equals("error")) {

                            ordermodell = new Gson().fromJson(jsonStr, ordermodel.class);
                            dataorder = ordermodell.getData();
                            itemsorder = ordermodell.getDetails();
//                            itemsorder.get(0).getAddon();
                        }else{
                            dataorder = null;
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
        @SuppressLint("SetTextI18n")
        @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
        protected void onPostExecute(Void result) {
            super.onPostExecute(result);
            progressOverlay.setVisibility(View.GONE);
            if (dataorder == null) {
                Toast.makeText(Order_Detail_New_activity.this, "Failed to load order details", Toast.LENGTH_SHORT).show();
                return;
            }
            morderno.setText("Order No " + dataorder.getId());
             String trn = dataorder.getOrderType();
             String stat = String.valueOf(dataorder.getStatus());
             rejectbutton = String.valueOf(dataorder.getReject());
             qrcodeStr = dataorder.getQurl();


            if (rejectbutton.equals("1")) {
                rejectorder.setVisibility(View.VISIBLE);
            }else {
                rejectorder.setVisibility(View.GONE);
            }
            if (stat.equals("0")) {
                mstatus.setText("Pending");
                print.setVisibility(View.GONE);
                rel_acceptpopup.setVisibility(View.VISIBLE);
                mtrntype.setTextColor(Color.parseColor("#F86E49"));
                mstatus.setTextColor(getResources().getColor(R.color.pending_txt));
//                mstatus.setBackgroundResource(R.drawable.bg_pending);
            } else if(stat.equals("1")) {
                mstatus.setText("Accepted");
                mtrntype.setTextColor(Color.parseColor("#4CAE91"));
                mstatus.setTextColor(getResources().getColor(R.color.green_color_2));
//                mstatus.setBackgroundResource(R.drawable.bg_accepted);
                rel_acceptpopup.setVisibility(View.GONE);
            }
             else if(stat.equals("3")) {
                mstatus.setText("Rejected");
                mtrntype.setTextColor(Color.parseColor("#4CAE91"));
//                mstatus.setBackgroundResource(R.drawable.bg_reject);
                mstatus.setTextColor(getResources().getColor(R.color.reject_txt));
                rel_acceptpopup.setVisibility(View.GONE);
                print.setVisibility(View.GONE);
            }
            if (trn.equals("collection")) {
                mordername.setText(dataorder.getFirstname());
                memail.setText(dataorder.getEmail());
                mphno.setText(dataorder.getContactno());
                minstr.setText(dataorder.getInstruction());
                mdatemode.setText("Order time");
                rel2.setVisibility(View.GONE);
                rel3.setVisibility(View.GONE);
                rel5.setVisibility(View.GONE);
                view_adr.setVisibility(View.GONE);
                view_delfee.setVisibility(View.GONE);
            } else if (trn.equals("delivery")) {
                String del_fef = dataorder.getGrandtotal();
                double num = Double.valueOf(del_fef);
                double roundOff = (double) Math.round(num * 100) / 100;
                mordername.setText(dataorder.getFirstname());
                mphno.setText(dataorder.getContactno());
                mdatemode.setText("Order time");
                deliveryfee.setText("Delivery Fee");
                minstr.setText(dataorder.getInstruction());
                rel5.setVisibility(View.VISIBLE);
                rel3.setVisibility(View.GONE);
                deliveryfee.setText("$" +dataorder.getDeliveryfee());
                memail.setText(dataorder.getEmail());
                madrr.setText(dataorder.getAddress() + "," + dataorder.getPostcode());
            } else if (trn.equals("dinein")) {
                rel3.setVisibility(View.VISIBLE);
                mtable.setText(dataorder.getTableno());
                String del_fef = dataorder.getGrandtotal();
                double num = Double.valueOf(del_fef);
                double roundOff = (double) Math.round(num * 100) / 100;
                mordername.setText(dataorder.getFirstname());
                mdatemode.setText("Order time");
                minstr.setText(dataorder.getInstruction());
                rel5.setVisibility(View.GONE);
                rel1.setVisibility(View.GONE);
                rel2.setVisibility(View.GONE);
                rel4.setVisibility(View.GONE);
            }
            if (dataorder.getPaymentMethod().equals("cashondelivery")) {
                mpaymenttype.setText("Cash Payment");
            } else if (dataorder.getPaymentMethod().equals("Card Payment Method")) {
                mpaymenttype.setText("Order Paid");
            }

            String time = dataorder.getOrderTime();

            try {
                SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
                SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMM-yyyy", Locale.getDefault());
                SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm a", Locale.getDefault());
                Date date = inputFormat.parse(time);
                String formattedDate = dateFormat.format(date);
//                String formattedTime = timeFormat.format(new Date()).toUpperCase(Locale.getDefault());
                String formattedTime = timeFormat.format(date);
                mdate.setText(formattedDate +" "+ formattedTime);

            } catch (Exception e) {
                mdate.setText("test");
                // fallback if parsing fails
            }
            mtime.setText(dataorder.getOrderTime());
            mtrntype.setText(dataorder.getOrderType());

            double subtotall = Double.parseDouble(dataorder.getSubTotal());
            double totall = Double.parseDouble(dataorder.getGrandtotal());
            double grandtotall = Double.parseDouble(dataorder.getGrandtotal());
            double mdis = Double.parseDouble(dataorder.getDiscount());

            double roundOffsubtotal = (double) Math.round(subtotall * 100) / 100;
            double roundOfftotal = (double) Math.round(totall * 100) / 100;
            double roundOffgrandtotal = (double) Math.round(grandtotall * 100) / 100;
            double roundOffdis = (double) Math.round(mdis * 100) / 100;

            subtotal.setText("$" + roundOffsubtotal);
            total.setText("$" + roundOfftotal);
            mdiscount.setText("$" + roundOffdis);
            mgrandtotal.setText("$" + roundOffgrandtotal);

            if (dataorder.getPreorder().equals("yes")) {
                relpreorder.setVisibility(View.VISIBLE);
                mdeltime.setText(dataorder.getDeliverytime());
                mPreorder.setText(dataorder.getPreorder());
                view_preorder.setVisibility(View.VISIBLE);
            } else {
                relpreorder.setVisibility(View.GONE);
                reldel.setVisibility(View.GONE);
                view_preorder.setVisibility(View.GONE);
            }
            ordersListView.setVisibility(View.VISIBLE);
            ordersListView.setAdapter(new detailadpter(Order_Detail_New_activity.this, (ArrayList<orderdetailmodel>) itemsorder));

            if (shouldPrintAfterDetails) {
                shouldPrintAfterDetails = false; // reset flag
                for (int i = 0; i < noofprint; i++) {
                    try {

                        String formattedText = generateFormattedOrderText(ordermodell, Order_Detail_New_activity.this); // new method

                        Intent intent = new Intent();
                        intent.setComponent(new ComponentName("com.example.posprint", "com.example.posprint.MainActivity"));
                        intent.putExtra("formattedText", formattedText);
                        startActivityForResult(intent, PRINT_REQUEST_CODE); // wait for print result



//                        SunmiPrintHelper.getInstance().printAcceptedOrders(ordermodell, Order_Detail_New_activity.this, 0);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                /*Intent i = new Intent(Order_Detail_New_activity.this, Homenewactivity.class);
                startActivity(i);*/
            }

        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PRINT_REQUEST_CODE) {
            Toast.makeText(this, "Booking Accepted", Toast.LENGTH_LONG).show();
            Intent i = new Intent(Order_Detail_New_activity.this, Homenewactivity.class);
            startActivity(i);
        }
        /*if (requestCode == PRINT_REQUEST_CODE) {
            if (resultCode == RESULT_OK) {
                // Only move to home after successful printing
                Intent i = new Intent(Order_Detail_New_activity.this, Homenewactivity.class);
                startActivity(i);
            } else {
                Toast.makeText(this, "Printing failed or canceled.", Toast.LENGTH_SHORT).show();
            }
        }*/
    }


    @TargetApi(Build.VERSION_CODES.CUPCAKE)
    @RequiresApi(api = Build.VERSION_CODES.CUPCAKE)
    private class getreject extends AsyncTask<Void, Void, String> {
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
            String encodedAuth="Bearer "+  token;

            URL url = null;
            try {
                url = new URL(baseurll+"merchant/"+"merreject");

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
            progressDoalog.dismiss();
            progressOverlay.setVisibility(View.GONE);

            if (result.equals("error")) {

                Toast.makeText(com.codeleven.joomerchant.activity.Order_Detail_New_activity.this,
                        "server error",
                        Toast.LENGTH_LONG).show();

            } else {

                Toast.makeText(com.codeleven.joomerchant.activity.Order_Detail_New_activity.this,
                        "Order Rejected",
                        Toast.LENGTH_LONG).show();
                Intent i = new Intent(com.codeleven.joomerchant.activity.Order_Detail_New_activity.this, Homenewactivity.class);
                startActivity(i);
            }
        }
    }
    @TargetApi(Build.VERSION_CODES.CUPCAKE)
    @RequiresApi(api = Build.VERSION_CODES.CUPCAKE)
    private class getapprovve extends AsyncTask<Void, Void, String> {
        protected void onProgressUpdate(Integer... progress) {
            progressDoalog.show();
        }
        @Override
        protected void onPreExecute() {
//            pBar.setVisibility(View.VISIBLE);
            progressOverlay.setVisibility(View.VISIBLE);
            progressDoalog.show();
            super.onPreExecute();

        }
        @RequiresApi(api = Build.VERSION_CODES.O)
        @Override
        protected String doInBackground(Void... params) {
            String jsonStr = "";
            String encodedAuth="Bearer "+  token;

            URL url = null;
            try {
                url = new URL(baseurll+"merchant/"+"meraccept");

                HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
                conn.setReadTimeout(10000);
                conn.setConnectTimeout(15000);
                conn.setRequestProperty ("Authorization", encodedAuth);
                conn.setRequestMethod("POST");
                conn.setDoInput(true);
                conn.setDoOutput(true);

                Uri.Builder builder = new Uri.Builder()
                        .appendQueryParameter("orderid", id)
                        .appendQueryParameter("time", deliverytime);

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
            progressDoalog.dismiss();
            progressOverlay.setVisibility(View.GONE);
            if (result.equals("error")) {
                Toast.makeText(com.codeleven.joomerchant.activity.Order_Detail_New_activity.this,
                        "server error",
                        Toast.LENGTH_LONG).show();
            } else {
                shouldPrintAfterDetails = true;

                // Now fetch latest order details before printing
                new getdeatils().execute();
//                Toast.makeText(com.codeleven.joomerchant.activity.Order_Detail_New_activity.this,
//                        "accepted",
//                        Toast.LENGTH_LONG).show();

                /*for (int i = 0; i < noofprint; i++) {
                    try {
                        SunmiPrintHelper.getInstance().printAcceptedOrders(ordermodell, Order_Detail_New_activity.this, 0);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                }
                Intent i = new Intent(com.codeleven.joomerchant.activity.Order_Detail_New_activity.this, Homenewactivity.class);
                startActivity(i);*/
            }
        }
    }
    @SuppressLint("SuspiciousIndentation")
    public void printtest(){
        printline(reaname.toUpperCase(),largetxt,6,1,true,1,1);
        printline(resaddr,smaltxt,5,1,true,1,1);
        printline(resphno,smaltxt,5,1,true,1,1);
        printline( "ORDER NO : #"+dataorder.getId(),largetxt,4,1,true,1,1);
        if (dataorder.getPaymentMethod().equals("cashondelivery")) {
            printline("**"+ dataorder.getOrderType().toUpperCase()+"**",mediumtxt,4,1,true,1,1);
            printline( "cash payment",mediumtxt,4,1,true,1,1);
        } else if (dataorder.getPaymentMethod().equals("Card Payment Method")) {
            printline( dataorder.getOrderType().toUpperCase(),mediumtxt,4,1,true,1,1);
            printline( "**"+"Order paid"+"**",mediumtxt,4,1,true,1,1);
        }
        if (dataorder.getPreorder().equals("1")) {
            printline( "PRE ORDER :"+dataorder.getPreorder(),mediumtxt,4,1,true,1,1);
            printline( "DELIVERY TIME :"+dataorder.getDeliverytime(),mediumtxt,4,1,true,1,1);
        } else if (dataorder.getPreorder().equals("0")) {
        }
        printline("TIME : " + dataorder.getOrderTime(),smaltxt,4,0,true,1,1);

        printline( "------------------------",smaltxt,4,1,true,1,1);
        if (dataorder.getOrderType().equals("nulldata")) {
            printline( "",0,0,0,false,1,1);
        } else if (dataorder.getOrderType().equals("delivery")) {
            printline( "NAME  : " + dataorder.getFirstname(),mediumtxt,4,0,true,1,1);
            printline(  "DELIVERY TO : " + "\n"+dataorder.getAddress()+" , "+dataorder.getPostcode(),mediumtxt,4,0,true,1,1);
            printline( "TEL : " + dataorder.getContactno() ,mediumtxt,4,0,true,1,1);
        } else if (dataorder.getOrderType().equals("collection")) {
            printline( "NAME  : " + dataorder.getFirstname() ,mediumtxt,4,0,true,1,1);
            printline( "TEL : " + dataorder.getContactno() ,mediumtxt,4,0,true,1,1);
        }
        if (dataorder.getInstruction().equals("")) {
        }else {
            printline("Comment :" + dataorder.getInstruction(), mediumtxt, 4, 0, true, 1, 1);
        }
        printline( "------------------------",24,4,1,true,1,1);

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
                printline("-"+items.substring(24,items.length())+ammt , mediumtxt, 4, 0, true,1,1);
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
        printline( "------------------------",smaltxt,4,1,true,1,2);
        double subtotall1 = Double.parseDouble(dataorder.getSubTotal());
        double mdis1 = Double.parseDouble(dataorder.getDiscount());
        double mcoupondis1 = Double.parseDouble(dataorder.getCouponDiscount());
        double grandtotall1 = Double.parseDouble(dataorder.getGrandtotal());
        double roundOffsubtotal1 = (double) Math.round(subtotall1 * 100) / 100;
        double roundOffgrandtotal1 = (double) Math.round(grandtotall1 * 100) / 100;
        double roundOffdis1 = (double) Math.round(mdis1 * 100) / 100;
        double roundOffcopondis1 = (double) Math.round(mcoupondis1 * 100) / 100;
        printline("Sub Total :$ " + roundOffsubtotal1,mediumtxt,4,0,true,1,1);
        if(dataorder.getDiscount().equals("0.00")){}else
        printline( "Discount : $ " + roundOffdis1,mediumtxt,4,0,true,1,1);
        if(dataorder.getCouponDiscount().equals("0.00")){}else
            printline( "Coupon Discount : $ " + roundOffcopondis1,mediumtxt,4,0,true,1,1);
        if (dataorder.getOrderType().equals("delivery")) {
            printline("DELIVERY FEE : $ " + dataorder.getDeliveryfee(), mediumtxt, 4, 0, true,1,1);
        }
        printline(  "Total to Pay : $ " + roundOffgrandtotal1,largetxt,4,0,true,1,1);

        if (valuemin==null) {
            String deliverytimeaa = dataorder.getDeliverytime();
            printline( "Accepted For :" +deliverytimeaa ,28,4,0,true,1,1);

        } else {
            String date = dataorder.getOrderTime();
            StringTokenizer tk = new StringTokenizer(date);
            String date1 = tk.nextToken();  // <---  yyyy-mm-dd
            String time = tk.nextToken();
            DateTimeFormatter df = null;
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                df = DateTimeFormatter.ofPattern("hh:mm a");
                LocalTime lt = LocalTime.parse(time);
                System.out.println(df.format(lt.plusMinutes(90)));
                Log.d("sfdfg",df.format(lt.plusMinutes(Long.parseLong(deliverytime))));
                printline( "Accepted For :" + df.format(lt.plusMinutes(Long.parseLong(deliverytime))),28,4,0,true,1,1);
            }
        }
        printline( "------------------------",smaltxt,4,1,true,1,1);
        printline( "PLEASE RETAIN RECEIPT" ,mediumtxt,4,1,true,1,1);
        printline( "THANK YOU" ,mediumtxt,4,1,true,1,1);
        printline( "www.joopium.com" ,smaltxt,4,1,true,1,1);
        paperfeed();
        if (!nopaper) {
            handler.sendMessage(handler.obtainMessage(PRINTCONTENT, 1, 0, null));
        } else {
            Toast.makeText(com.codeleven.joomerchant.activity.Order_Detail_New_activity.this, getString(R.string.ptintInit), Toast.LENGTH_LONG).show();
        }
    }
    private void noPaperDlg() {
        AlertDialog.Builder dlg = new AlertDialog.Builder(com.codeleven.joomerchant.activity.Order_Detail_New_activity.this);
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
                mUsbThermalPrinter.setBold(true);
                mUsbThermalPrinter.setLeftIndent(leftDistance);
                mUsbThermalPrinter.setLineSpace(lineDistance);
                mUsbThermalPrinter.setTextSize(fontsize);
                mUsbThermalPrinter.setGray(printGray);
                mUsbThermalPrinter.addString(printContent1);
                mUsbThermalPrinter.printString();

                Bitmap bitmap = CreateCode(qrcodeStr, BarcodeFormat.QR_CODE, 256, 256);
                if(bitmap != null){
                    mUsbThermalPrinter.printLogo(bitmap, true);
                }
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
    public Bitmap CreateCode(String str, com.google.zxing.BarcodeFormat type, int bmpWidth, int bmpHeight) throws WriterException {
        Hashtable<EncodeHintType, String> mHashtable = new Hashtable<EncodeHintType, String>();
        mHashtable.put(EncodeHintType.CHARACTER_SET, "UTF-8");
        // 生成二维矩阵,编码时要指定大小,不要生成了图片以后再进行缩放,以防模糊导致识别失败
        BitMatrix matrix = new MultiFormatWriter().encode(str, type, bmpWidth, bmpHeight, mHashtable);
        int width = matrix.getWidth();
        int height = matrix.getHeight();
        // 二维矩阵转为一维像素数组（一直横着排）
        int[] pixels = new int[width * height];
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                if (matrix.get(x, y)) {
                    pixels[y * width + x] = 0xff000000;
                } else {
                    pixels[y * width + x] = 0xffffffff;
                }
            }
        }
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmap.setPixels(pixels, 0, width, 0, 0, width, height);
        return bitmap;
    }

    @Override
    protected void onDestroy() {
        if (progressDialog != null && !com.codeleven.joomerchant.activity.Order_Detail_New_activity.this.isFinishing()) {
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