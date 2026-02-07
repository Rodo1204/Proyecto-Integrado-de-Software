package edu.ub.pis2324.projecte.presentation.presentation.fragments.Activitat;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import edu.ub.pis2324.projecte.R;
import edu.ub.pis2324.projecte.databinding.FragmentActivitatViewpagerInformationBinding;
import edu.ub.pis2324.projecte.databinding.FragmentHotelViewpagerInformationBinding;
import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import edu.ub.pis2324.projecte.presentation.domain.model.Hotel;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.ViewActivitatDetailsViewModel;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.ViewHotelDetailsViewModel;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ActivitatViewpagerInformationFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ActivitatViewpagerInformationFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private Activitat activitat;
    private FragmentActivitatViewpagerInformationBinding binding;
    private String mParam1;
    private String mParam2;

    public ActivitatViewpagerInformationFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment ActivitatViewpagerInformationFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static ActivitatViewpagerInformationFragment newInstance(String param1, String param2) {
        ActivitatViewpagerInformationFragment fragment = new ActivitatViewpagerInformationFragment();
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
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_activitat_viewpager_information, container, false);
        binding = FragmentActivitatViewpagerInformationBinding.bind(view);
        ViewActivitatDetailsViewModel viewModel = new ViewModelProvider(requireActivity()).get(ViewActivitatDetailsViewModel.class);
        viewModel.getActivitat().observe(getViewLifecycleOwner(), activitatState -> {
            activitat = activitatState.getData();

            binding.tvActivitatInformationFragment.setText("Descripción: " + activitat.getDescripcio());
            binding.tvActivitatDataIni.setText("Fecha de inicio: " + activitat.getDataIni());
            binding.tvActivitatDataFi.setText("Fecha de fin: " + activitat.getDataFi());
            binding.tvActivitatHoraIni.setText("Hora de inicio: " + activitat.getHoraIni());
            binding.tvActivitatHoraFi.setText("Hora de fin: " + activitat.getHoraFi());
            binding.tvActivitatPlacesAvailable.setText("Plazas disponibles: " + activitat.getPlacesDisponibles());
        });
        return view;
    }
}