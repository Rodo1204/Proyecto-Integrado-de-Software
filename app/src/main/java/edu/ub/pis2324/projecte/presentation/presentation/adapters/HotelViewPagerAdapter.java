package edu.ub.pis2324.projecte.presentation.presentation.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import edu.ub.pis2324.projecte.presentation.presentation.fragments.hotel.HotelViewpagerInformationFragment;
import edu.ub.pis2324.projecte.presentation.presentation.fragments.hotel.HotelViewpagerReviewsFragment;
import edu.ub.pis2324.projecte.presentation.presentation.fragments.hotel.HotelViewpagerServicesFragment;

public class HotelViewPagerAdapter extends FragmentStateAdapter {
    public HotelViewPagerAdapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new HotelViewpagerInformationFragment();
            case 1:
                return new HotelViewpagerServicesFragment();
            case 2:
                return new HotelViewpagerReviewsFragment();
        }
        return new HotelViewpagerInformationFragment();
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
