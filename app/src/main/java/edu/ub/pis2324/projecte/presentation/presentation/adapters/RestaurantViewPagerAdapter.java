package edu.ub.pis2324.projecte.presentation.presentation.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import edu.ub.pis2324.projecte.presentation.presentation.fragments.restaurant.RestaurantViewpagerInformationFragment;
import edu.ub.pis2324.projecte.presentation.presentation.fragments.restaurant.RestaurantViewpagerScheduleFragment;


public class RestaurantViewPagerAdapter extends FragmentStateAdapter {
    public RestaurantViewPagerAdapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new RestaurantViewpagerInformationFragment();
            case 1:
                return new RestaurantViewpagerScheduleFragment();
        }
        return new RestaurantViewpagerInformationFragment();
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}
