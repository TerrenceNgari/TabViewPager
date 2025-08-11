package com.example.tab_viewpager;

import android.os.Bundle;
import android.widget.FrameLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;

public class MainActivity extends AppCompatActivity {
    TabLayout tabLayout;
    ViewPager2 viewPager2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // Initialize TabLayout and ViewPager2
        tabLayout = findViewById(R.id.tab1);
        viewPager2 = findViewById(R.id.viewpager2);
        // Create and add tabs to TabLayout
        //first tab
        TabLayout.Tab firstTab = tabLayout.newTab();
        firstTab.setText("chat");
        tabLayout.addTab(firstTab);
        // Second Tab
        TabLayout.Tab secondTab = tabLayout.newTab();
        secondTab.setText("status");
        tabLayout.addTab(secondTab);
        //Third Tab
        TabLayout.Tab thirdTab = tabLayout.newTab();
        thirdTab.setText("call");
        tabLayout.addTab(thirdTab);
        // Create an adapter and set it for ViewPager2
        Wa_adapter wa_adapter = new Wa_adapter(getSupportFragmentManager(), getLifecycle());
        viewPager2.setAdapter(wa_adapter);

        // Set up a listener to switch between tabs and pages
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager2.setCurrentItem(tab.getPosition());
            }
            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
                // Unused, but can be used for additional functionality
            }
            @Override
            public void onTabReselected(TabLayout.Tab tab) {
                // Unused, but can be used for additional functionality
            }
        });

        // Add a callback for ViewPager2 page changes
        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                super.onPageScrolled(position, positionOffset, positionOffsetPixels);
                // This method is called when a page is scrolled
            }

            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                // Select the corresponding tab when a page is selected
                tabLayout.selectTab(tabLayout.getTabAt(position));
            }

            @Override
            public void onPageScrollStateChanged(int state) {
                super.onPageScrollStateChanged(state);
                // This method is called when the page scroll state changes
            }
        });
    }
}
