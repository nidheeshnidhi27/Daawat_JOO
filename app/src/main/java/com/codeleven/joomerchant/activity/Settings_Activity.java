package com.codeleven.joomerchant.activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.text.method.DigitsKeyListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.util.sessionUrl;

import java.util.Arrays;
import java.util.List;

public class Settings_Activity extends AppCompatActivity {

    private SeekBar seekBarPrint;

    private EditText etStartTime, etEndTime;
    private Spinner spinnerFontSize, spinnerPrintCount, spinnerRingSeconds;
    private Switch switchTakeaway, switchDineIn, switchPayNow, switchBooking, switchVoucher, switchBookingRing;
    private TextView btnSave, tvPrintCount;
    private ImageView btnBack;

    private String selectedFontSize = "", selectedPrintCount = "", selectedRingSeconds = "";

    private final String[] ringSeconds = {"Select no of sec to ring", "2 sec", "4 sec", "8 sec"};

    Button btnIncPrint, btnDescPrint;
    int noOfPrints;
    private int printCount = 1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.settings_activity);

        initViews();
        setupSpinners();
        loadSeekBarValue();
        loadSessionData();
        setupSwitches();
        setupListeners();
    }

    private void initViews() {

        etStartTime = findViewById(R.id.starttime);
        etEndTime = findViewById(R.id.endtime);
        spinnerFontSize = findViewById(R.id.spinnerfont);
        spinnerPrintCount = findViewById(R.id.spinnernoofprint);
        spinnerRingSeconds = findViewById(R.id.spinnerring);
        switchTakeaway = findViewById(R.id.takeaway_rm);
        switchDineIn = findViewById(R.id.dine_rm);
        switchPayNow = findViewById(R.id.paynow_rm);
        switchBooking = findViewById(R.id.booking_rm);
        switchVoucher = findViewById(R.id.voucher_rm);
        switchBookingRing = findViewById(R.id.boking_ring);
        btnSave = findViewById(R.id.save);
        btnBack = findViewById(R.id.ivBack);

        etStartTime.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
        etEndTime.setKeyListener(DigitsKeyListener.getInstance("0123456789"));

        btnIncPrint = findViewById(R.id.btnIncrease);
        btnDescPrint = findViewById(R.id.btnDecrease);
        tvPrintCount = findViewById(R.id.tvPrintCount);
        seekBarPrint = findViewById(R.id.seekBarSmallText);
        seekBarPrint.setMax(2); // values: 1 to 3 prints

    }

    private int getFontSizeFromSeekBar(int progress) {
        switch (progress) {
            case 0: return 24;
            case 1: return 28;
            case 2: return 32;
            default: return 28; // Default to medium
        }
    }
    private void loadSeekBarValue() {
        int storedFontSize = Integer.parseInt(sessionUrl.getString("text_font_size", "12"));
        int progress = 1; // Default for size 30
        if (storedFontSize == 24) progress = 0;
        else if (storedFontSize == 32) progress = 2;

        seekBarPrint.setProgress(progress);
    }

    private void setupSpinners() {
        setupSpinner(spinnerPrintCount, Arrays.asList("Select no. of prints", "1", "2", "3"), sessionUrl.getString("noofprint", ""), value -> selectedPrintCount = value);
        setupSpinner(spinnerRingSeconds, Arrays.asList("Select no of sec to ring", "2 sec", "4 sec", "8 sec"), mapRingValue(sessionUrl.getString("noforingsec", "")), value -> selectedRingSeconds = mapRingInput(value));
    }

    private void setupSpinner(Spinner spinner, List<String> items, String selectedValue, Settings_Activity.SpinnerCallback callback) {
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, R.layout.test, items) {
            @Override
            public boolean isEnabled(int position) {
                return position != 0;
            }

            @Override
            public View getDropDownView(int position, View convertView, ViewGroup parent) {
                View view = super.getDropDownView(position, convertView, parent);
                TextView tv = (TextView) view;
                tv.setTextColor(position == 0 ? Color.GRAY : Color.BLACK);
                return view;
            }
        };

        adapter.setDropDownViewResource(R.layout.test);
        spinner.setAdapter(adapter);

        if (!selectedValue.isEmpty()) {
            int index = items.indexOf(selectedValue);
            if (index >= 0) {
                spinner.setSelection(index);
            }
        }

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> parent, View view, int pos, long id) {
                if (pos > 0) callback.onSelected(items.get(pos));
            }

            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setupSwitches() {
        CompoundButton.OnCheckedChangeListener listener = (buttonView, isChecked) -> {};
        switchTakeaway.setOnCheckedChangeListener(listener);
        switchDineIn.setOnCheckedChangeListener(listener);
        switchPayNow.setOnCheckedChangeListener(listener);
        switchBooking.setOnCheckedChangeListener(listener);
        switchVoucher.setOnCheckedChangeListener(listener);
        switchBookingRing.setOnCheckedChangeListener(listener);
    }

    private void loadSessionData() {
        etStartTime.setText(sessionUrl.getString("starttime", ""));
        etEndTime.setText(sessionUrl.getString("endtime", ""));

        switchTakeaway.setChecked(!"1".equals(sessionUrl.getString("takeaway", "0")));
        switchDineIn.setChecked(!"1".equals(sessionUrl.getString("dinein", "0")));
        switchPayNow.setChecked(!"1".equals(sessionUrl.getString("paynow", "0")));
        switchBooking.setChecked(!"1".equals(sessionUrl.getString("booking", "0")));
        switchVoucher.setChecked(!"1".equals(sessionUrl.getString("voucher", "0")));
        switchBookingRing.setChecked(!"1".equals(sessionUrl.getString("bookingring", "0")));

        noOfPrints = Integer.parseInt(sessionUrl.getString("noofprint", "1"));
        seekBarPrint.setProgress(noOfPrints - 1);
//        tvPrintCount.setText(""+noOfPrints);

        printCount = Math.max(1, Math.min(noOfPrints, 3)); // Clamp between 1 and 3
        tvPrintCount.setText(String.valueOf(printCount));
    }

    private void setupListeners() {
        btnSave.setOnClickListener(v -> saveSettings());
        btnBack.setOnClickListener(v -> finish());

        btnIncPrint.setOnClickListener(v -> {
            if (printCount < 3) {
                printCount++;
                tvPrintCount.setText(String.valueOf(printCount));
            } else {
                Toast.makeText(this, "Maximum print count is 3", Toast.LENGTH_SHORT).show();
            }
        });

        btnDescPrint.setOnClickListener(v -> {
            if (printCount > 1) {
                printCount--;
                tvPrintCount.setText(String.valueOf(printCount));
            } else {
                Toast.makeText(this, "Minimum print count is 1", Toast.LENGTH_SHORT).show();
            }
        });

        /*seekBarPrint.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                int displayValue = progress + 1;
                tvPrintCount.setText("" + displayValue);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) { }
        });*/
    }

    private void saveSettings() {

        int seekBarProgress = seekBarPrint.getProgress(); // 0, 1, 2
        int textFontSize = getFontSizeFromSeekBar(seekBarProgress);
//        sessionUrl.putString("text_font_size", String.valueOf(textFontSize));

        SharedPreferences sharedPreferences = getSharedPreferences("MyPrefsFont", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("text_font_size", String.valueOf(textFontSize));
        editor.apply();

        String start = etStartTime.getText().toString();
        String end = etEndTime.getText().toString();

        if (start.isEmpty() || end.isEmpty()) {
            Toast.makeText(this, "Please enter start and end time", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int st = Integer.parseInt(start);
            int ed = Integer.parseInt(end);

            if (st >= 25 || ed >= 25) {
                Toast.makeText(this, "Time should be within 0-24", Toast.LENGTH_SHORT).show();
                return;
            }

            if (ed <= st) {
                Toast.makeText(this, "End time must be greater than start time", Toast.LENGTH_SHORT).show();
                return;
            }

            int noOfPrints = seekBarPrint.getProgress() + 1;

            sessionUrl.putString("starttime", start);
            sessionUrl.putString("endtime", end);
            sessionUrl.putString("fontsize", selectedFontSize);
//            sessionUrl.putString("noofprint", selectedPrintCount);
            sessionUrl.putString("noofprint", String.valueOf(printCount));
//            sessionUrl.putString("noofprint", String.valueOf(noOfPrints));
            sessionUrl.putString("noforingsec", selectedRingSeconds);
            sessionUrl.putString("takeaway", switchTakeaway.isChecked() ? "0" : "1");
            sessionUrl.putString("dinein", switchDineIn.isChecked() ? "0" : "1");
            sessionUrl.putString("paynow", switchPayNow.isChecked() ? "0" : "1");
            sessionUrl.putString("booking", switchBooking.isChecked() ? "0" : "1");
            sessionUrl.putString("voucher", switchVoucher.isChecked() ? "0" : "1");
            sessionUrl.putString("bookingring", switchBookingRing.isChecked() ? "0" : "1");

            Toast.makeText(this, "Settings saved", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, Homenewactivity.class));
            finish();

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid time format", Toast.LENGTH_SHORT).show();
        }
    }

    private String mapRingValue(String value) {
        switch (value) {
            case "2000": return "2 sec";
            case "4000": return "4 sec";
            case "8000": return "8 sec";
            default: return "";
        }
    }

    private String mapRingInput(String input) {
        switch (input) {
            case "2 sec": return "2000";
            case "4 sec": return "4000";
            case "8 sec": return "8000";
            default: return "";
        }
    }


    private interface SpinnerCallback {
        void onSelected(String value);
    }
}
