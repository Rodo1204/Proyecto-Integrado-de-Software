package edu.ub.pis2324.projecte.presentation.presentation.ui;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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
import edu.ub.pis2324.projecte.databinding.ActivityRestaurantBinding;
import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import edu.ub.pis2324.projecte.presentation.domain.model.Adreca;
import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import edu.ub.pis2324.projecte.presentation.domain.model.Hotel;
import edu.ub.pis2324.projecte.presentation.domain.model.Restaurant;
import edu.ub.pis2324.projecte.presentation.presentation.adapters.RestaurantRecyclerViewAdapter;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.RestaurantViewModel;


public class RestaurantActivity extends AppCompatActivity {

    private static final String RECYCLER_VIEW_STATE = "recycler_view_state";

    /* Attributes */
    private Client client;
    private RestaurantViewModel restaurantViewModel;
    private RestaurantRecyclerViewAdapter rvRestaurantAdapter;
    private RecyclerView.LayoutManager rvLayoutManager;
    private Parcelable rvStateParcelable;
    private ActivityRestaurantBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRestaurantBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        client = (Client) getIntent().getParcelableExtra("CLIENT_OBJECT");

        initWidgetListener();
        initRecyclerView();
        initViewModel();

        restaurantViewModel.fetchRestaurantsCatalog();

        inicialitzarFuncions();
    }

    private void inicialitzarFuncions(){
        if(client.isEsAdmin()){
            binding.fabAddR.setVisibility(View.VISIBLE);
            binding.fabDeleteR.setVisibility(View.VISIBLE);
            binding.fabAddR.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    showAddDialog();
                }
            });

            binding.fabDeleteR.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    showDeleteDialog();
                }
            });
        }else{
            binding.fabAddR.setVisibility(View.GONE);
            binding.fabDeleteR.setVisibility(View.GONE);
        }
    }

    private void showDeleteDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Eliminar Restaurante");

        // Configurar el campo de entrada
        final EditText input = new EditText(this);
        input.setHint("Nombre del restaurante");
        builder.setView(input);

        // Configurar los botones del diálogo
        builder.setPositiveButton("Eliminar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String activityName = input.getText().toString().trim();
                if (!activityName.isEmpty()) {
                    borrarRestaurante(activityName.toLowerCase());
                    Toast.makeText(RestaurantActivity.this, "Eliminando: " + activityName, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(RestaurantActivity.this, "Por favor, ingrese el nombre del restaurante.", Toast.LENGTH_SHORT).show();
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
        builder.setTitle("Añadir Restaurante");

        // Crear un contenedor para los campos de entrada
        ScrollView scrollView = new ScrollView(this);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        scrollView.addView(layout);

        // Campos de entrada
        final EditText inputName = new EditText(this);
        inputName.setHint("Nombre del restaurante");
        layout.addView(inputName);

        final EditText inputDescription = new EditText(this);
        inputDescription.setHint("Descripción del restaurante");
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
                String restauranteName = inputName.getText().toString().trim();
                String restauranteNameLowerCase = restauranteName.toLowerCase();
                String restauranteDescription = inputDescription.getText().toString().trim();

                String restauranteAddress = inputAddress.getText().toString().trim();
                String restauranteNumero = inputNumero.getText().toString().trim();
                String restaurantePostalCode = inputPostalCode.getText().toString().trim();
                String restauranteCity = inputCity.getText().toString().trim();
                String restauranteProvince = inputProvince.getText().toString().trim();

                String restauranteStars = inputStars.getText().toString().trim();
                String restaurantePhotoUrl = inputPhotoUrl.getText().toString().trim();

                if (verificarCamposCompletos(restauranteName, restauranteDescription, restauranteAddress, restauranteProvince, restaurantePostalCode, restauranteCity, restauranteStars, restaurantePhotoUrl, restauranteNumero)) {

                    float restauranteStarsF = Float.parseFloat(restauranteStars);
                    Adreca adreca = new Adreca(restauranteAddress, restauranteNumero,restaurantePostalCode, restauranteCity, restauranteProvince);
                    Map<String, String> horarios = new HashMap<>();
                    horarios.put("Domingo", "Indefinido");
                    horarios.put("Lunes", "Indefinido");
                    horarios.put("Martes", "Indefinido");
                    horarios.put("Miercoles", "Indefinido");
                    horarios.put("Jueves", "Indefinido");
                    horarios.put("Viernes", "Indefinido");
                    horarios.put("Sabado", "Indefinido");

                    afegirRestaurante(restauranteName, restauranteNameLowerCase, adreca, restauranteStarsF,  restauranteDescription, restaurantePhotoUrl, horarios);

                    Toast.makeText(RestaurantActivity.this, "Añadiendo: " + restauranteName, Toast.LENGTH_SHORT).show();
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

    private boolean verificarCamposCompletos(String name, String description, String address, String province, String postalCode, String city, String stars, String photoUrl, String restauranteNumero) {
        // Verificar si algún campo está vacío
        if (name.isEmpty() || description.isEmpty() || address.isEmpty() || province.isEmpty() || postalCode.isEmpty() || city.isEmpty() || stars.isEmpty() || photoUrl.isEmpty() || restauranteNumero.isEmpty()) {
            Toast.makeText(RestaurantActivity.this, "Por favor, ingrese todas las casillas.", Toast.LENGTH_SHORT).show();
            return false;
        }

        // Verificar tipo de dato correcto para ciertos campos
        try {
            float starsFloat = Float.parseFloat(stars);
            if (starsFloat < 1 || starsFloat > 5) {
                Toast.makeText(RestaurantActivity.this, "Por favor, el campo Estrellas debe estar entre 1 y 5.", Toast.LENGTH_SHORT).show();
                return false;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(RestaurantActivity.this, "Por favor, " +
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
        binding.svRestaurant.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                restaurantViewModel.fetchRestaurantsByName(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String query) {
                if (!query.isEmpty()) return false;
                restaurantViewModel.fetchRestaurantsCatalog();
                return false;
            }
        });
    }

    private void initRecyclerView() {
        rvLayoutManager = new LinearLayoutManager(this);
        binding.rvRestaurant.setLayoutManager(rvLayoutManager);

        initRecyclerViewAdapter();
    }

    private void initRecyclerViewAdapter() {
        rvRestaurantAdapter = new RestaurantRecyclerViewAdapter(
                restaurant -> startViewRestaurantDetailsActivity(restaurant)
        );
        binding.rvRestaurant.setAdapter(rvRestaurantAdapter);
    }

    private void initViewModel(){
        restaurantViewModel = new ViewModelProvider(this).get(RestaurantViewModel.class);
        initObservers();
    }

    private void initObservers() {
        restaurantViewModel.getRestaurantsState().observe(this, state ->{
            switch (state.getStatus()){
                case SUCCESS:
                    assert state.getData() != null;
                    showNoRestaurantsAvailable(state.getData().isEmpty());
                    rvRestaurantAdapter.setRestaurantList(state.getData());
                    break;
                case ERROR:
                    showNoRestaurantsAvailable(true);
                    break;
                default:
                    break;
            }
        });
    }

    private void showNoRestaurantsAvailable(boolean mustShow) {
        binding.clNoRestaurantsAvailable.setVisibility(
                mustShow ? android.view.View.VISIBLE : android.view.View.GONE
        );
    }
    private void startViewRestaurantDetailsActivity(Restaurant restaurant) {
        Intent intent = new Intent(this, ViewRestaurantDetailsActivity.class);
        intent.putExtra("RESTAURANT", restaurant);
        startActivity(intent);
    }

    private void afegirRestaurante(String name, String nameLowerCase,Adreca adreca, float estrelles, String descripcio, String photoUrl, Map<String, String> horarios){
        Restaurant restaurante = new Restaurant(name, nameLowerCase, adreca, estrelles, descripcio, photoUrl, horarios);

        restaurantViewModel.getRestaurants().add(restaurante);
        restaurantViewModel.afegirRestaurantBaseDedades(restaurante);

        rvRestaurantAdapter.notifyDataSetChanged();
    }

    private void borrarRestaurante(String activitatName){
        List<Restaurant> restaurants = restaurantViewModel.getRestaurants();

        for(Restaurant restaurant: restaurants){
            if(restaurant.getNameLowerCase().equals(activitatName)) {
                restaurantViewModel.getRestaurants().remove(restaurant);
                restaurantViewModel.borrarRestaurantBaseDedades(restaurant.getId());
                break;
            }
        }

        rvRestaurantAdapter.notifyDataSetChanged();
    }



}