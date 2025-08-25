package com.codeleven.joomerchant.activity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.text.method.DigitsKeyListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.util.sessionUrl;

import java.util.ArrayList;
import java.util.List;

public  class Settings_Activity1 extends AppCompatActivity {
    EditText editprints;
    ImageView ivback,delete;
    TextView save;
    Spinner fontspinner,spinner_ringsec;
    Spinner spinnernoofprint;
    Switch r_order,r_paynow,r_dinein,r_booking,r_voucher,r_bookingring;
    Context context;
    String item,itemnofoprint,itemnoofsecring;
    EditText startime,endtime;
    int pos;
    int minValue = 1;
    int maxValue = 24;
    public static final String PREFS_NAME = "MyPrefsFile";
    private sessionUrl UserSession = null;
    public static SharedPreferences.Editor editor;
    private SharedPreferences loginPreferences;
    String mnoofprint,mfontsize,smaltxt,mediumtxt,largetxt,mnoofsecring;
    String rorder,rdinein,rpaynow,rbooking,rvoucher,rbookingring;
//    TODO_ME
//    TickSeekBar msmalltxt,mmediumtxt,mlargetxt;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.settings_activity);
//        editprints = findViewById(R.id.noofprint);
        fontspinner = findViewById(R.id.spinnerfont);
        spinner_ringsec = findViewById(R.id.spinnerring);
        r_bookingring = findViewById(R.id.boking_ring);
        spinnernoofprint = findViewById(R.id.spinnernoofprint);
        save = findViewById(R.id.save);
        ivback = findViewById(R.id.ivBack);
        startime = findViewById(R.id.starttime);
        endtime = findViewById(R.id.endtime);
        r_order = findViewById(R.id.takeaway_rm);
        r_dinein = findViewById(R.id.dine_rm);
        r_paynow = findViewById(R.id.paynow_rm);
        r_booking = findViewById(R.id.booking_rm);
        r_voucher = findViewById(R.id.voucher_rm);

        List<String> fontsize = new ArrayList<String>();
        fontsize.add("Select font size");
        fontsize.add("26");
        fontsize.add("28");
        fontsize.add("30");

        final ArrayAdapter<String> spinnerArrayAdapter = new ArrayAdapter<String>(
                this, R.layout.test,fontsize){
            @Override
            public boolean isEnabled(int position){
                if(position == 0)
                {
                    return false;
                }
                else
                {
                    return true;
                }
            }
            @Override
            public View getDropDownView(int position, View convertView,
                                        ViewGroup parent) {
                View view = super.getDropDownView(position, convertView, parent);
                TextView tv = (TextView) view;
                if(position == 0){
                    // Set the hint text color gray
                    tv.setTextColor(Color.GRAY);
                }
                else {
                    tv.setTextColor(Color.BLACK);
                }
                return view;
            }
        };
        spinnerArrayAdapter.setDropDownViewResource(R.layout.test);
        fontspinner.setAdapter(spinnerArrayAdapter);

        List<String> noofprint = new ArrayList<String>();
        noofprint.add("Select no. of prints");
        noofprint.add("1");
        noofprint.add("2");
        noofprint.add("3");
        final ArrayAdapter<String> spinnernoofprintArrayAdapter = new ArrayAdapter<String>(
                this, R.layout.test,noofprint){
            @Override
            public boolean isEnabled(int position){
                if(position == 0)
                {
                    return false;
                }
                else
                {
                    return true;
                }
            }
            @Override
            public View getDropDownView(int position, View convertView,
                                        ViewGroup parent) {
                View view = super.getDropDownView(position, convertView, parent);
                TextView tvn = (TextView) view;
                if(position == 0){
                    tvn.setTextColor(Color.GRAY);
                }
                else {
                    tvn.setTextColor(Color.BLACK);
                }
                return view;
            }
        };
        spinnernoofprintArrayAdapter.setDropDownViewResource(R.layout.test);
        spinnernoofprint.setAdapter(spinnernoofprintArrayAdapter);
        List<String> noofsecring = new ArrayList<String>();
        noofsecring.add("Select no of sec to ring");
        noofsecring.add("2 sec");
        noofsecring.add("4 sec");
        noofsecring.add("8 sec");
        final ArrayAdapter<String> spinnernoofsecringArrayAdapter = new ArrayAdapter<String>(
                this, R.layout.test,noofsecring){
            @Override
            public boolean isEnabled(int position){
                if(position == 0)
                {
                    return false;
                }
                else
                {
                    return true;
                }
            }
            @Override
            public View getDropDownView(int position, View convertView,
                                        ViewGroup parent) {
                View view = super.getDropDownView(position, convertView, parent);
                TextView tvn = (TextView) view;
                if(position == 0){
                    tvn.setTextColor(Color.GRAY);
                }
                else {
                    tvn.setTextColor(Color.BLACK);
                }
                return view;
            }
        };
        spinnernoofsecringArrayAdapter.setDropDownViewResource(R.layout.test);
        spinner_ringsec.setAdapter(spinnernoofsecringArrayAdapter);
        String  mstarttime = sessionUrl.getString("starttime", "");
        String  mendtime = sessionUrl.getString("endtime", "");
        startime.setText(mstarttime);
        endtime.setText(mendtime);
        mnoofprint = sessionUrl.getString("noofprint","");
        smaltxt = sessionUrl.getString("small","");
        mediumtxt = sessionUrl.getString("medium","");
        largetxt = sessionUrl.getString("large","");
        rorder = sessionUrl.getString("takeaway", "");
        rdinein = sessionUrl.getString("dinein", "");
        rpaynow = sessionUrl.getString("paynow", "");
        rbooking = sessionUrl.getString("booking", "");
        rvoucher = sessionUrl.getString("voucher", "");
        mnoofsecring = sessionUrl.getString("noforingsec","");
        rbookingring = sessionUrl.getString("bookingring","");
        if(rbookingring.equals("1")){
            r_bookingring.setChecked(false);
        }else {
            r_bookingring.setChecked(true);
        }
        if(rvoucher.equals("1")){
            r_voucher.setChecked(false);
        }else {
            r_voucher.setChecked(true);
        }
        if(rbooking.equals("1")){
            r_booking.setChecked(false);
        }else {
            r_booking.setChecked(true);
        }
        if(rpaynow.equals("1")){
            r_paynow.setChecked(false);
        }else {
            r_paynow.setChecked(true);
        }
        if(rdinein.equals("1")){
            r_dinein.setChecked(false);
        }else {
            r_dinein.setChecked(true);
        }
        if(rorder.equals("1")){

            r_order.setChecked(false);
        }else {
            r_order.setChecked(true);
        }
        if(mnoofprint.equals("1"))  {
            spinnernoofprint.setSelection(1);
        }else if(mnoofprint.equals("2")) {
            spinnernoofprint.setSelection(2);
        }else {
            spinnernoofprint.setSelection(3);
        }

        if(mnoofsecring.equals("2000"))  {
            spinner_ringsec.setSelection(1);
        }else if(mnoofsecring.equals("4000")) {
            spinner_ringsec.setSelection(2);
        }else  if(mnoofsecring.equals("8000")) {
            spinner_ringsec.setSelection(3);
        }

        startime.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int st= Integer.parseInt(startime.getText().toString());
                int ed= Integer.parseInt(endtime.getText().toString());
                if(st>=25){
                    startime.setError( "Enter the time within 24" );

                }else if(ed>=25){
                    endtime.setError( "Enter the time within 24 " );
                }else if(ed<=st){
                    Toast.makeText(Settings_Activity1.this, "Starting time is greater than endtime", Toast.LENGTH_LONG).show();
                }
                else{
                    sessionUrl.putString("small",smaltxt);
                    sessionUrl.putString("medium",mediumtxt);
                    sessionUrl.putString("large",largetxt);
                    sessionUrl.putString("noofprint",itemnofoprint);
                    sessionUrl.putString("starttime",startime.getText().toString());
                    sessionUrl.putString("endtime",endtime.getText().toString());

                    sessionUrl.putString("takeaway",rorder);
                    sessionUrl.putString("paynow",rpaynow);
                    sessionUrl.putString("dinein",rdinein);
                    sessionUrl.putString("booking",rbooking);
                    sessionUrl.putString("voucher",rvoucher);
                    sessionUrl.putString("noforingsec",itemnoofsecring);
                    sessionUrl.putString("bookingring",rbookingring);
                    Toast.makeText(Settings_Activity1.this,
                            "saved",
                            Toast.LENGTH_LONG).show();
                    save.setText("DONE");
                    Intent intent = new Intent(Settings_Activity1.this, Homenewactivity.class);
                    startActivity(intent);
                }
            }
        });

        ivback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Settings_Activity1.this, Homenewactivity.class);
                startActivity(intent);
            }
        });

        fontspinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                pos =position;
                item = parent.getItemAtPosition(pos).toString();
                // Showing selected spinner item
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        spinnernoofprint.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                pos =position;
                itemnofoprint = parent.getItemAtPosition(pos).toString();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        spinner_ringsec.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                pos =position;

                String it=  parent.getItemAtPosition(pos).toString();
                if(pos==1){
                    itemnoofsecring= "2000";
                }else if(pos==2){
                    itemnoofsecring= "4000";
                }else if(pos==3){
                    itemnoofsecring= "8000";
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        r_bookingring.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    // The toggle is enabled
                    rbookingring="0";
                } else {
                    rbookingring="1";
                }
            }
        });

        r_order.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    // The toggle is enabled
                    rorder="0";
                } else {
                    rorder="1";
                }
            }
        });
        r_dinein.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    // The toggle is enabled
                    rdinein="0";
                } else {
                    rdinein="1";
                    // The toggle is disabled
                }
            }
        });
        r_paynow.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    // The toggle is enabled
                    rpaynow="0";
                } else {
                    rpaynow="1";
                    // The toggle is disabled
                }
            }
        });
        r_booking.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    // The toggle is enabled
                    rbooking="0";
                } else {
                    rbooking="1";
                    // The toggle is disabled
                }
            }
        });
        r_voucher.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    // The toggle is enabled
                    rvoucher="0";
                } else {
                    rvoucher="1";
                }
            }
        });
    }
}