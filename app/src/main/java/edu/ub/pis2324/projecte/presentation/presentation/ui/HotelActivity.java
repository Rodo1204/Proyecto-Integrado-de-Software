package edu.ub.pis2324.projecte.presentation.presentation.ui;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Toast;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import edu.ub.pis2324.projecte.R;
import edu.ub.pis2324.projecte.databinding.ActivityHotelBinding;
import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import edu.ub.pis2324.projecte.presentation.domain.model.Adreca;
import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import edu.ub.pis2324.projecte.presentation.domain.model.Hotel;
import edu.ub.pis2324.projecte.presentation.presentation.adapters.HotelRecyclerViewAdapter;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.HotelViewModel;

public class HotelActivity extends AppCompatActivity {

    private static final String RECYCLER_VIEW_STATE = "recycler_view_state";

    /* Attributes */
    private Client client;
    private HotelViewModel hotelViewModel;
    private HotelRecyclerViewAdapter rvHotelAdapter;
    private RecyclerView.LayoutManager rvLayoutManager;
    private Parcelable rvStateParcelable;
    private ActivityHotelBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHotelBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        client = (Client) getIntent().getParcelableExtra("CLIENT_OBJECT");


        initWidgetListener();
        initRecyclerView();
        initViewModel();

        hotelViewModel.fetchHotelsCatalog();

        inicialitzarFuncions();
    }

    private void inicialitzarFuncions(){
        if(client.isEsAdmin()){
            binding.fabAddH.setVisibility(View.VISIBLE);
            binding.fabDeleteH.setVisibility(View.VISIBLE);
            binding.fabAddH.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    showAddDialog();
                }
            });

            binding.fabDeleteH.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    showDeleteDialog();
                }
            });
        }else{
            binding.fabAddH.setVisibility(View.GONE);
            binding.fabDeleteH.setVisibility(View.GONE);
        }
    }

    private void showDeleteDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Eliminar Hotel");

        // Configurar el campo de entrada
        final EditText input = new EditText(this);
        input.setHint("Nombre del hotel");
        builder.setView(input);

        // Configurar los botones del diálogo
        builder.setPositiveButton("Eliminar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String hotelName = input.getText().toString().trim();
                if (!hotelName.isEmpty()) {
                    borrarHotel(hotelName.toLowerCase());
                    Toast.makeText(HotelActivity.this, "Eliminando: " + hotelName, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(HotelActivity.this, "Por favor, ingrese el nombre del hotel.", Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });

        builder.show();
    }

    private void showAddDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Añadir Hotel");

        // Crear un contenedor para los campos de entrada
        ScrollView scrollView = new ScrollView(this);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        scrollView.addView(layout);

        // Campos de entrada
        final EditText inputName = new EditText(this);
        inputName.setHint("Nombre del hotel");
        layout.addView(inputName);

        final EditText inputDescription = new EditText(this);
        inputDescription.setHint("Descripción del hotel");
        layout.addView(inputDescription);

        final EditText inputAddress = new EditText(this);
        inputAddress.setHint("Dirección");
        layout.addView(inputAddress);

        final EditText inputNumero = new EditText(this);
        inputNumero.setHint("Numero");
        layout.addView(inputNumero);

        final EditText inputPostalCode = new EditText(this);
        inputPostalCode.setHint("Código Postal");
        layout.addView(inputPostalCode);

        final EditText inputCity = new EditText(this);
        inputCity.setHint("Población");
        layout.addView(inputCity);

        final EditText inputProvince = new EditText(this);
        inputProvince.setHint("Provincia");
        layout.addView(inputProvince);

        final EditText inputStars = new EditText(this);
        inputStars.setHint("Estrellas");
        layout.addView(inputStars);

        final EditText inputPhotoUrl = new EditText(this);
        inputPhotoUrl.setHint("URL de la foto");
        layout.addView(inputPhotoUrl);


        // Añadir el contenedor al diálogo
        builder.setView(scrollView);

        // Configurar los botones del diálogo
        builder.setPositiveButton("Añadir", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String hotelName = inputName.getText().toString().trim();
                String hotelNameLowerCase = hotelName.toLowerCase();
                String hotelDescription = inputDescription.getText().toString().trim();

                String hotelAddress = inputAddress.getText().toString().trim();
                String hotelNumero = inputNumero.getText().toString().trim();
                String hotelPostalCode = inputPostalCode.getText().toString().trim();
                String hotelCity = inputCity.getText().toString().trim();
                String hotelProvince = inputProvince.getText().toString().trim();

                String hotelStars = inputStars.getText().toString().trim();
                String hotelPhotoUrl = inputPhotoUrl.getText().toString().trim();

                if (verificarCamposCompletos(hotelName, hotelDescription, hotelAddress, hotelProvince, hotelPostalCode, hotelCity, hotelStars, hotelPhotoUrl, hotelNumero)) {

                    float hotelStarsF = Float.parseFloat(hotelStars);
                    Adreca adreca = new Adreca(hotelAddress, hotelNumero,hotelPostalCode, hotelCity, hotelProvince);
                    Map<String, String> habitacions = new HashMap<>();
                    habitacions.put("Doble", "10");
                    habitacions.put("Sencilla", "30");

                    afegirHotel(hotelName, hotelNameLowerCase, adreca, hotelStarsF,  hotelDescription, hotelPhotoUrl, habitacions);

                    Toast.makeText(HotelActivity.this, "Añadiendo: " + hotelName, Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });

        builder.show();
    }

    private boolean verificarCamposCompletos(String name, String description, String address, String province, String postalCode, String city, String stars, String photoUrl, String hotelNumero) {
        // Verificar si algún campo está vacío
        if (name.isEmpty() || description.isEmpty() || address.isEmpty() || province.isEmpty() || postalCode.isEmpty() || city.isEmpty() || stars.isEmpty() || photoUrl.isEmpty() || hotelNumero.isEmpty()) {
            Toast.makeText(HotelActivity.this, "Por favor, ingrese todas las casillas.", Toast.LENGTH_SHORT).show();
            return false;
        }

        // Verificar tipo de dato correcto para ciertos campos
        try {
            float starsFloat = Float.parseFloat(stars);
            if (starsFloat < 1 || starsFloat > 5) {
                Toast.makeText(HotelActivity.this, "Por favor, el campo Estrellas debe estar entre 1 y 5.", Toast.LENGTH_SHORT).show();
                return false;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(HotelActivity.this, "Por favor, " +
                    "el campo Estrellas tiene que ser un numero", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }

    protected void onResume() {
        super.onResume();
        if (rvStateParcelable != null) {
            rvLayoutManager.onRestoreInstanceState(rvStateParcelable);
        }
    }

    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        rvStateParcelable = rvLayoutManager.onSaveInstanceState();
        outState.putParcelable(RECYCLER_VIEW_STATE, rvStateParcelable);
    }

    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        if (savedInstanceState != null) {
            rvStateParcelable = savedInstanceState.getParcelable(RECYCLER_VIEW_STATE);
        }
    }

    private void initWidgetListener(){
        binding.svHotel.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                hotelViewModel.fetchHotelsByName(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String query) {
                if (!query.isEmpty()) return false;
                hotelViewModel.fetchHotelsCatalog();
                return false;
            }
        });
    }

    private void initRecyclerView() {
        rvLayoutManager = new LinearLayoutManager(this);
        binding.rvHotel.setLayoutManager(rvLayoutManager);

        initRecyclerViewAdapter();
    }

    private void initRecyclerViewAdapter() {
        rvHotelAdapter = new HotelRecyclerViewAdapter(
                hotel -> startViewHotelDetailsActivity(hotel)
        );
        binding.rvHotel.setAdapter(rvHotelAdapter);
    }

    private void initViewModel(){
        hotelViewModel = new ViewModelProvider(this).get(HotelViewModel.class);
        initObservers();
    }

    private void initObservers() {
        hotelViewModel.getHotelsState().observe(this, state ->{
            switch (state.getStatus()){
                case SUCCESS:
                    assert state.getData() != null;
                    showNoHotelsAvailable(state.getData().isEmpty());
                    rvHotelAdapter.setHotelList(state.getData());
                    break;
                case ERROR:
                    showNoHotelsAvailable(true);
                    break;
                default:
                    break;
        }
        });
    }

    private void showNoHotelsAvailable(boolean mustShow) {
        binding.clNoHotelsAvailable.setVisibility(
                mustShow ? android.view.View.VISIBLE : android.view.View.GONE
        );
    }
    private void startViewHotelDetailsActivity(Hotel hotel) {
        Intent intent = new Intent(this, ViewHotelDetailsActivity.class);
        intent.putExtra("HOTEL", hotel);
        startActivity(intent);
    }

    private void afegirHotel(String name, String nameLowerCase,Adreca adreca, float estrelles, String descripcio, String photoUrl, Map<String, String> habitacions){
        Hotel hotel = new Hotel(name, nameLowerCase, adreca, estrelles, descripcio, photoUrl, habitacions);
        hotelViewModel.getHotels().add(hotel);
        hotelViewModel.afegirHotelBaseDedades(hotel);

        rvHotelAdapter.notifyDataSetChanged();

    }

    private void borrarHotel(String hotelName){
        List<Hotel> hotels = hotelViewModel.getHotels();

        for(Hotel hotel: hotels){
            if(hotel.getNameLowerCase().equals(hotelName)) {
                hotelViewModel.getHotels().remove(hotel);
                hotelViewModel.borrarHotelBaseDedades(hotel.getId());
                break;
            }
        }

        rvHotelAdapter.notifyDataSetChanged();
    }



}