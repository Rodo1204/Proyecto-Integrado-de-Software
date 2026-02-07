package edu.ub.pis2324.projecte.presentation.presentation.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import edu.ub.pis2324.projecte.presentation.presentation.fragments.Activitat.ActivitatViewpagerInformationFragment;

public class ActivitatViewPagerAdapter extends FragmentStateAdapter {

    public ActivitatViewPagerAdapter(@NonNull FragmentManager fragmentManager, @NonNull Lifecycle lifecycle) {
        super(fragmentManager, lifecycle);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {

        return new ActivitatViewpagerInformationFragment();
    }

    @Override
    public int getItemCount() {
        return 1;
    }
}
