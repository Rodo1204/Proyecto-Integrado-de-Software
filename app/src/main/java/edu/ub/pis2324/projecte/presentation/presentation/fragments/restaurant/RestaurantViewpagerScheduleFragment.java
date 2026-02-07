package edu.ub.pis2324.projecte.presentation.presentation.fragments.restaurant;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import edu.ub.pis2324.projecte.R;
import edu.ub.pis2324.projecte.databinding.FragmentRestaurantViewpagerScheduleBinding;
import edu.ub.pis2324.projecte.presentation.domain.model.Restaurant;
import edu.ub.pis2324.projecte.presentation.presentation.adapters.ScheduleAdapter;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.ViewRestaurantDetailsViewModel;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link RestaurantViewpagerScheduleFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class RestaurantViewpagerScheduleFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    private FragmentRestaurantViewpagerScheduleBinding binding;
    private Restaurant restaurant;

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public RestaurantViewpagerScheduleFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment HotelViewpagerServicesFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static RestaurantViewpagerScheduleFragment newInstance(String param1, String param2) {
        RestaurantViewpagerScheduleFragment fragment = new RestaurantViewpagerScheduleFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_restaurant_viewpager_schedule, container, false);
        binding = FragmentRestaurantViewpagerScheduleBinding.bind(view);
        ViewRestaurantDetailsViewModel viewModel = new ViewModelProvider(requireActivity()).get(ViewRestaurantDetailsViewModel.class);
        viewModel.getRestaurant().observe(getViewLifecycleOwner(), restaurantState -> {
            restaurant = restaurantState.getData();
            initSchedule();
        });
        return view;
    }

    private void initSchedule() {
        if (restaurant != null && restaurant.getHorarios() != null) {
            binding.rvRestaurantSchedule.setLayoutManager(new LinearLayoutManager(requireContext()));
            binding.rvRestaurantSchedule.setAdapter(new ScheduleAdapter(restaurant.getHorarios()));
        }
    }
}