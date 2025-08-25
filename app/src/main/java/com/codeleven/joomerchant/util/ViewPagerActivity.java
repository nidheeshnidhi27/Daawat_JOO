package com.codeleven.joomerchant.util;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.codeleven.joomerchant.R;
import com.codeleven.joomerchant.activity.MainActivity;
import com.codeleven.joomerchant.activity.bookingModelActivity;
import com.codeleven.joomerchant.fragment.BookingOrderFragment;
import com.codeleven.joomerchant.fragment.PendingOrderFragment;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static com.codeleven.joomerchant.util.Session.PREF_NAME;

public class ViewPagerActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener{

    NavigationView navigationView;
    TabLayoutPlus tabLayout;
    Session session;
    ViewPager viewPager;
    private String resid;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        session = new Session(ViewPagerActivity.this);
        HashMap<String, String> user = session.getEmployeeDetails();
//        resid = user.get(Session.RES_ID);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);
        setupViewPager(viewPager);


        tabLayout.setupWithViewPager(viewPager);
        tabLayout.setTabMode(TabLayout.MODE_FIXED);

        for (int i = 0; i < tabLayout.getTabCount(); i++) {
            BadgedTabCustomView customView = tabLayout.getTabCustomViewAt(i);
            if (customView != null) {
//                customView.setTabSubText("SubTitle");
                customView.setTabCount(i);
            }
        }



        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();
        navigationView = (NavigationView) findViewById(R.id.nav_view);
        View headerView = navigationView.getHeaderView(0);
        navigationView.setNavigationItemSelectedListener(ViewPagerActivity.this);
    }

    private void setupViewPager(ViewPager viewPager) {
//        OrdernewFragment neworder = new OrdernewFragment();
        PendingOrderFragment pending = new PendingOrderFragment();
//        AllorderFragment allorder = new AllorderFragment();
        BookingOrderFragment booking = new BookingOrderFragment();
        ViewPagerAdapter adapter = new ViewPagerAdapter(getSupportFragmentManager());
//        adapter.addFragment(new OrdernewFragment(), "New");
        adapter.addFragment(new PendingOrderFragment(), "Pending");
//        adapter.addFragment(new AllorderFragment(), "Takeaway history");
//        adapter.addFragment(new Dine_Fragment(), "Dinein");
//        adapter.addFragment(new Dinein_history_fragment(), "Dinein History");

        adapter.addFragment(new BookingOrderFragment(), "booking");
        viewPager.setAdapter(adapter);

    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.logout) {
//            stopService(new Intent(Homenewactivity.this, BackgroundService.class));

            SharedPreferences pref = ViewPagerActivity.this.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = pref.edit();
            editor.clear();
            editor.commit();
            Intent i = new Intent(ViewPagerActivity.this, MainActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
            System.exit(0);
        }
        else if (id == R.id.bookinggg) {

            Intent intent = new Intent(ViewPagerActivity.this, bookingModelActivity.class);
            startActivity(intent);
        }



        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;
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

}