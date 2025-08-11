package com.example.tab_viewpager;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.adapter.FragmentStateAdapter;
//The ViewPager2 adapter is used to provide data to a ViewPager2 widget
// in Android. The ViewPager2 widget is a user interface component
// that allows users to swipe left or right to navigate between
// different fragments or views. The adapter is responsible for
// managing the data and creating the individual views that
// are displayed in the ViewPager2.

public class Wa_adapter extends FragmentStateAdapter {
    public Wa_adapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }
    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: {
                Chat chatFragment = new Chat();
                return chatFragment;
            }
            case 1: {
                Status statusFragment = new Status();
                return statusFragment;
            }
            case 2: {
                Call callFragment = new Call();
                return callFragment;
            }
            default: {
                return null;
            }
        }
    }
    @Override
    public int getItemCount() {
        return 3;
    }
}
