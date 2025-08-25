package com.codeleven.joomerchant.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.airbnb.lottie.LottieAnimationView;
import com.codeleven.joomerchant.fragment.PendingOrderFragment;
import com.codeleven.joomerchant.fragment.VoucherAllFragment;
import com.codeleven.joomerchant.fragment.voucher_Fragment;
import com.codeleven.joomerchant.R;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

public class Voucher_Model_Activity extends AppCompatActivity {

    private TabLayout tabLayout;
    private ViewPager viewPager;

    ImageView back;


    TextView heading;
    public TextView tvNoVoucher;
    LottieAnimationView pBarVoucher;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(com.codeleven.joomerchant.R.layout.bookingmodeldetail);

        Toolbar toolbar = (Toolbar) findViewById(com.codeleven.joomerchant.R.id.toolbar);
        viewPager = (ViewPager) findViewById(com.codeleven.joomerchant.R.id.viewpager);
        setupViewPager(viewPager);

        pBarVoucher = findViewById(R.id.progress_bar_book);
        tvNoVoucher = findViewById(R.id.tvNoVoucher);
        tabLayout = (TabLayout) findViewById(com.codeleven.joomerchant.R.id.tabs);

        tabLayout.setupWithViewPager(viewPager);

        heading = (TextView) findViewById(R.id.heading);
        back = (ImageView) findViewById(R.id.ivBack);

        heading.setText("Voucher");

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(), Homenewactivity.class);
                startActivity(i);
            }
        });

    }


    private void setupViewPager(ViewPager viewPager) {
        PendingOrderFragment pending = new PendingOrderFragment();

        ViewPagerAdapter adapter = new ViewPagerAdapter(getSupportFragmentManager());
        adapter.addFragment(new VoucherAllFragment(), "Voucher");
        adapter.addFragment(new voucher_Fragment(), "Pending Voucher");
        viewPager.setAdapter(adapter);

    }

    class ViewPagerAdapter extends FragmentPagerAdapter {
        private final List<Fragment> mFragmentList = new ArrayList<>();
        private final List<String> mFragmentTitleList = new ArrayList<>();

        public ViewPagerAdapter(FragmentManager manager) {
            super(manager);
        }

        @Override
        public Fragment getItem(int position) {
            return mFragmentList.get(position);
        }

        @Override
        public int getCount() {
            return mFragmentList.size();
        }

        public void addFragment(Fragment fragment, String title) {
            mFragmentList.add(fragment);
            mFragmentTitleList.add(title);
        }

        @Override
        public CharSequence getPageTitle(int position) {
            return mFragmentTitleList.get(position);
        }
    }

    public void hideProgressBar() {
        if (pBarVoucher != null) {
            pBarVoucher.setVisibility(View.GONE);
        }
    }

}
