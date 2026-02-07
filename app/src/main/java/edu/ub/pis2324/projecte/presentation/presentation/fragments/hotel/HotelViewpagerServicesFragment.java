package edu.ub.pis2324.projecte.presentation.presentation.fragments.hotel;

import android.app.DatePickerDialog;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.DatePicker;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import edu.ub.pis2324.projecte.R;
import edu.ub.pis2324.projecte.databinding.FragmentHotelViewpagerInformationBinding;
import edu.ub.pis2324.projecte.databinding.FragmentHotelViewpagerServicesBinding;
import edu.ub.pis2324.projecte.presentation.domain.model.Hotel;
import edu.ub.pis2324.projecte.presentation.domain.model.Reserva;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.ViewHotelDetailsViewModel;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link HotelViewpagerServicesFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class HotelViewpagerServicesFragment extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    private FragmentHotelViewpagerServicesBinding binding;
    private Hotel hotel;
    private ViewHotelDetailsViewModel viewModel;

    private SharedPreferences sharedPreferences;

    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public HotelViewpagerServicesFragment() {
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
    public static HotelViewpagerServicesFragment newInstance(String param1, String param2) {
        HotelViewpagerServicesFragment fragment = new HotelViewpagerServicesFragment();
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
        View view = inflater.inflate(R.layout.fragment_hotel_viewpager_services, container, false);
        binding = FragmentHotelViewpagerServicesBinding.bind(view);
        sharedPreferences = requireActivity().getSharedPreferences("USER", requireActivity().MODE_PRIVATE);

        viewModel = new ViewModelProvider(requireActivity()).get(ViewHotelDetailsViewModel.class);
        viewModel.getHotel().observe(getViewLifecycleOwner(), hotelState -> {
            hotel = hotelState.getData();
            initSpinner();
            binding.btnHotelServices.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try{
                        Date checkIn = sdf.parse(binding.etHotelReservaFechaInicio.getText().toString());
                        Date checkOut = sdf.parse(binding.etHotelReservaFechaSalida.getText().toString());
                        String tipusHabitacio = binding.sprHabitaciones.getSelectedItem().toString();

                        Map<String, String> clientData = new HashMap<>();
                        clientData.put("nom", binding.etHotelReservaNombre.getText().toString());
                        clientData.put("correo", binding.etHotelReservaCorreo.getText().toString());
                        clientData.put("telefono", binding.etHotelReservaTelefono.getText().toString());
                        clientData.put("numPersonas", binding.tvPersonsQuantity.getText().toString());
                        Reserva reserva = new Reserva(clientData, checkIn, checkOut, tipusHabitacio, hotel);
                        viewModel.addReserva(sharedPreferences.getString("CLIENT_EMAIL", ""), reserva);

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        });
        initWidgetListeners();
        initObservers();

        return view;
    }
    private void initSpinner(){
        ArrayList<String> habitacions = new ArrayList<>();
        habitacions.add("Seleccione habitación");
        if(hotel.getHabitacions() != null) {
            for (Map.Entry<String, String> entry : hotel.getHabitacions().entrySet()) {
                habitacions.add(entry.getKey());
            }
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, habitacions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.sprHabitaciones.setAdapter(adapter);
    }
    private void initWidgetListeners() {
        binding.btnHotelReservaSeleccionarInicio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new DatePickerDialog(getContext(), new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        binding.etHotelReservaFechaInicio.setText(dayOfMonth + "/" + (month + 1) + "/" + year);
                        binding.btnHotelReservaSeleccionarInicio.setText("Fecha de inicio");
                    }
                }, 2024, 5, 21).show();

            }
        });
        binding.btnHotelReservaSeleccionarSalida.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new DatePickerDialog(getContext(), new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        binding.etHotelReservaFechaSalida.setText(dayOfMonth + "/" + (month + 1) + "/" + year);
                        binding.btnHotelReservaSeleccionarSalida.setText("Fecha de salida");
                    }
                }, 2024, 5, 22).show();

            }
        });

        // Set listener of the "+" button
        binding.ibtnIncreasePersonsQuantity.setOnClickListener(v ->
                viewModel.incrementQuantity()
        );

        // Set listener of the "-" button
        binding.ibtnDecreasePersonsQuantity.setOnClickListener(v ->
                viewModel.decrementQuantity()
        );
    }
    private void initObservers(){
        viewModel.getQuantity().observe(getViewLifecycleOwner(), persons -> {
            binding.tvPersonsQuantity.setText(String.valueOf(persons));
        });
        viewModel.getClientState().observe(getViewLifecycleOwner(), clientState -> {
            switch (clientState.getStatus()) {
                case LOADING:
                    binding.btnHotelServices.setEnabled(false);
                    break;
                case SUCCESS:
                    Toast.makeText(getContext(), "Reserva realizada con exito", Toast.LENGTH_SHORT).show();
                    binding.btnHotelServices.setEnabled(true);
                    break;
                case ERROR:
                    binding.btnHotelServices.setEnabled(true);
                    break;
            }
        });
    }
}