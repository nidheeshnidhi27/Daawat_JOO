package com.codeleven.joomerchant.activity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager.widget.ViewPager;

import com.airbnb.lottie.LottieAnimationView;
import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.fragment.BookingOrderFragment;
import com.codeleven.joomerchant.fragment.PendingOrderFragment;
import com.codeleven.joomerchant.fragment.allbookingfragment;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

public class bookingModelActivity extends AppCompatActivity {

    private TabLayout tabLayout;
    private ViewPager viewPager;
    ImageView back;
    SwipeRefreshLayout swipeRefreshLayout;
    TextView heading;
    public TextView tvNoBookings;
    public LottieAnimationView pBarBooking;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.bookingmodeldetail);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        tvNoBookings = findViewById(R.id.tvNoBookings);
        viewPager = (ViewPager) findViewById(R.id.viewpager);
        setupViewPager(viewPager);
        pBarBooking = findViewById(R.id.progress_bar_book);
        pBarBooking.setVisibility(View.VISIBLE);
        tabLayout = (TabLayout) findViewById(R.id.tabs);
        back =  findViewById(R.id.ivBack);
        heading = (TextView) findViewById(R.id.heading);
        heading.setText("Booking");
        tabLayout.setupWithViewPager(viewPager);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(getApplicationContext(), Homenewactivity.class);
                startActivity(i);
            }
        });
        swipeRefreshLayout = findViewById(R.id.swipeRefresh);

        swipeRefreshLayout.setOnRefreshListener(() -> {
            // Reload all fragments or data
            reloadFragments();
        });
    }

    private void reloadFragments() {
        ViewPagerAdapter adapter = new ViewPagerAdapter(getSupportFragmentManager());

        // Re-create new instances of fragments to refresh them
        adapter.addFragment(new allbookingfragment(), "All Booking");
        adapter.addFragment(new BookingOrderFragment(), "Pending Booking");
        viewPager.setAdapter(adapter);
        tabLayout.setupWithViewPager(viewPager);
    }

    public void stopRefreshing() {
        if (swipeRefreshLayout != null && swipeRefreshLayout.isRefreshing()) {
            swipeRefreshLayout.setRefreshing(false);
        }
    }
    private void setupViewPager(ViewPager viewPager) {
        PendingOrderFragment pending = new PendingOrderFragment();

        ViewPagerAdapter adapter = new ViewPagerAdapter(getSupportFragmentManager());
        adapter.addFragment(new allbookingfragment(), "All Booking");
        adapter.addFragment(new BookingOrderFragment(), "Pending Booking");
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
        if (pBarBooking != null) {
            pBarBooking.setVisibility(View.GONE);
        }
    }
}
