package com.codeleven.joomerchant.util;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.codeleven.joomerchant.R;
import com.google.android.material.tabs.TabLayout;

public class TabLayoutPlus extends TabLayout {

    static final int DEFAULT_COUNTCOLOR = Color.WHITE;

    float subTextSize;
    int countTextColor;
    float countTextSize;
    Drawable countTextBackground;

    public TabLayoutPlus(Context context) {
        super(context);
    }

    public TabLayoutPlus(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(attrs, 0);

    }

    public TabLayoutPlus(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(attrs, defStyleAttr);
    }

    private void init(AttributeSet attrs, int defStyleAttr) {
        TypedArray typedArray = getContext().obtainStyledAttributes(attrs,
                R.styleable.TabLayoutPlus,
                defStyleAttr,
                R.style.TabLayoutPlus_DAFULT
        );

        subTextSize = typedArray.getDimensionPixelSize(R.styleable.TabLayoutPlus_subTextSize, 0);
        countTextColor = typedArray.getColor(R.styleable.TabLayoutPlus_countTextColor, DEFAULT_COUNTCOLOR);
        countTextSize = typedArray.getDimensionPixelSize(R.styleable.TabLayoutPlus_subTextSize, 0);
        countTextBackground = typedArray.getDrawable(R.styleable.TabLayoutPlus_countTextBackground);

        typedArray.recycle();
    }

    @Override
    public final void setupWithViewPager(@Nullable ViewPager viewPager) {

//        this.setupWithViewPager(viewPager, true);
        super.setupWithViewPager(viewPager);

        if (viewPager == null || viewPager.getAdapter() == null) {
            return;
        }
        PagerAdapter adapter = viewPager.getAdapter();
        for (int i = 0; i < adapter.getCount(); i++) {
            Tab tab = getTabAt(i);
            if (tab != null) {
                BadgedTabCustomView view = initTab(tab);
                view.setSelected(i == 0);
            }
        }

    }


    public final BadgedTabCustomView initTab(Tab tab) {
        BadgedTabCustomView customView = new BadgedTabCustomView(getContext());
        customView.tvTabText.setTextColor(getTabTextColors());
        customView.tvTabSubText.setTextColor(getTabTextColors());
        if (subTextSize > 0) {
            customView.tvTabSubText.setTextSize(TypedValue.COMPLEX_UNIT_PX, subTextSize);
        }
        customView.tvTabCount.setTextColor(countTextColor);
        if (countTextSize > 0) {
            customView.tvTabCount.setTextSize(TypedValue.COMPLEX_UNIT_PX, countTextSize);
        }
        customView.tvTabCount.setBackgroundDrawable(countTextBackground);
        customView.setTabText(tab.getText());

        tab.setCustomView(customView);

        return customView;
    }

    public Tab newTabPlus() {
        Tab tab = super.newTab();
        return tab;
    }

    @Nullable
    public final BadgedTabCustomView getTabCustomViewAt(int index) {
        Tab tab = getTabAt(index);
        if (tab != null && tab.getCustomView() instanceof BadgedTabCustomView) {
            return (BadgedTabCustomView) tab.getCustomView();
        }
        return null;
    }
}