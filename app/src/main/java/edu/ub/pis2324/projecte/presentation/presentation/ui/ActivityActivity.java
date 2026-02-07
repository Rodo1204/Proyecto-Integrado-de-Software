package edu.ub.pis2324.projecte.presentation.presentation.ui;

import androidx.annotation.NonNull;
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
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Toast;


import com.google.android.material.snackbar.Snackbar;

import java.util.List;

import edu.ub.pis2324.projecte.R;
import edu.ub.pis2324.projecte.databinding.ActivityActivityBinding;
import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import edu.ub.pis2324.projecte.presentation.domain.model.Adreca;
import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import edu.ub.pis2324.projecte.presentation.presentation.adapters.ActivitatRecyclerViewAdapter;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.ActivitatViewModel;
public class ActivityActivity extends AppCompatActivity {

    private static final String RECYCLER_VIEW_STATE = "recycler_view_state";

    /* Attributes */
    private Client client;
    private ActivitatViewModel activitatViewModel;
    private ActivitatRecyclerViewAdapter rvActivitatAdapter;
    private RecyclerView.LayoutManager rvLayoutManager;
    private Parcelable rvStateParcelable;
    private ActivityActivityBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityActivityBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        client = (Client) getIntent().getParcelableExtra("CLIENT_OBJECT");

        initWidgetListener();
        initRecyclerView();
        initViewModel();

        activitatViewModel.fetchActivitatsCatalog();

        inicialitzarFuncions();


    }

    private void inicialitzarFuncions(){

        if(client.isEsAdmin()){
            binding.fabAddA.setVisibility(View.VISIBLE);
            binding.fabDeleteA.setVisibility(View.VISIBLE);
            binding.fabAddA.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    showAddDialog();
                }
            });

            binding.fabDeleteA.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    showDeleteDialog();
                }
            });
        }else{
            binding.fabAddA.setVisibility(View.GONE);
            binding.fabDeleteA.setVisibility(View.GONE);
        }
    }

    private void showDeleteDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Eliminar Actividad");

        // Configurar el campo de entrada
        final EditText input = new EditText(this);
        input.setHint("Nombre de la actividad");
        builder.setView(input);

        // Configurar los botones del diálogo
        builder.setPositiveButton("Eliminar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String activityName = input.getText().toString().trim();
                if (!activityName.isEmpty()) {
                    borrarActivitat(activityName.toLowerCase());
                    Toast.makeText(ActivityActivity.this, "Eliminando: " + activityName, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(ActivityActivity.this, "Por favor, ingrese el nombre de la actividad.", Toast.LENGTH_SHORT).show();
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
        builder.setTitle("Añadir Actividad");

        // Crear un contenedor para los campos de entrada
        ScrollView scrollView = new ScrollView(this);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        scrollView.addView(layout);

        // Campos de entrada
        final EditText inputName = new EditText(this);
        inputName.setHint("Nombre de la actividad");
        layout.addView(inputName);

        final EditText inputDescription = new EditText(this);
        inputDescription.setHint("Descripción de la actividad");
        layout.addView(inputDescription);

        final EditText inputStartDate = new EditText(this);
        inputStartDate.setHint("Fecha de inicio");
        layout.addView(inputStartDate);

        final EditText inputEndDate = new EditText(this);
        inputEndDate.setHint("Fecha de fin");
        layout.addView(inputEndDate);

        final EditText inputStartTime = new EditText(this);
        inputStartTime.setHint("Hora de inicio");
        layout.addView(inputStartTime);

        final EditText inputEndTime = new EditText(this);
        inputEndTime.setHint("Hora de fin");
        layout.addView(inputEndTime);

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

        final EditText inputPlacesAvailable = new EditText(this);
        inputPlacesAvailable.setHint("Plazas disponibles");
        layout.addView(inputPlacesAvailable);

        // Añadir el contenedor al diálogo
        builder.setView(scrollView);

        // Configurar los botones del diálogo
        builder.setPositiveButton("Añadir", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String activityName = inputName.getText().toString().trim();
                String activityNameLowerCase = activityName.toLowerCase();
                String activityDescription = inputDescription.getText().toString().trim();
                String activityStartDate = inputStartDate.getText().toString().trim();
                String activityEndDate = inputEndDate.getText().toString().trim();
                String activityStartTime = inputStartTime.getText().toString().trim();
                String activityEndTime = inputEndTime.getText().toString().trim();

                String activityAddress = inputAddress.getText().toString().trim();
                String activityNumero = inputNumero.getText().toString().trim();
                String activityPostalCode = inputPostalCode.getText().toString().trim();
                String activityCity = inputCity.getText().toString().trim();
                String activityProvince = inputProvince.getText().toString().trim();

                String activityStars = inputStars.getText().toString().trim();
                String activityPhotoUrl = inputPhotoUrl.getText().toString().trim();
                String activityPlacesAvailable = inputPlacesAvailable.getText().toString().trim();

                if (verificarCamposCompletos(activityName, activityDescription, activityStartDate, activityEndDate, activityStartTime, activityEndTime, activityAddress, activityProvince, activityPostalCode, activityCity, activityStars, activityPhotoUrl, activityPlacesAvailable, activityNumero)) {

                    int activityPlacesAvailableI = Integer.parseInt(activityPlacesAvailable);
                    float activityStarsF = Float.parseFloat(activityStars);
                    Adreca adreca = new Adreca(activityAddress, activityNumero,activityPostalCode, activityCity, activityProvince);

                    afegirActivitat(activityName, activityNameLowerCase, adreca, activityStarsF,  activityDescription, activityPhotoUrl,
                            activityStartDate, activityEndDate, activityStartTime, activityEndTime,activityPlacesAvailableI);

                    Toast.makeText(ActivityActivity.this, "Añadiendo: " + activityName, Toast.LENGTH_SHORT).show();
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

    private boolean verificarCamposCompletos(String name, String description, String startDate, String endDate, String startTime, String endTime, String address, String province, String postalCode, String city, String stars, String photoUrl, String placesAvailable, String activityNumero) {
        if (name.isEmpty() || description.isEmpty() || startDate.isEmpty() || endDate.isEmpty() || startTime.isEmpty() || endTime.isEmpty() || address.isEmpty() || province.isEmpty() || postalCode.isEmpty() || city.isEmpty() || stars.isEmpty() || photoUrl.isEmpty() || placesAvailable.isEmpty() || activityNumero.isEmpty()) {
            Toast.makeText(ActivityActivity.this, "Por favor, ingrese todas las casillas.", Toast.LENGTH_SHORT).show();
            return false;
        }

        // Verificar tipo de dato correcto para ciertos campos
        try {
            float starsFloat = Float.parseFloat(stars);
            if (starsFloat < 1 || starsFloat > 5) {
                Toast.makeText(ActivityActivity.this, "Por favor, el campo Estrellas debe estar entre 1 y 5.", Toast.LENGTH_SHORT).show();
                return false;
            }
            Integer.parseInt(placesAvailable);
        } catch (NumberFormatException e) {
            Toast.makeText(ActivityActivity.this, "Por favor, el campo Estrellas y Plazas disponibles tiene que ser un número.", Toast.LENGTH_SHORT).show();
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
        binding.svActivitat.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                activitatViewModel.fetchActivitatsByName(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String query) {
                if (!query.isEmpty()) return false;
                activitatViewModel.fetchActivitatsCatalog();
                return false;
            }
        });
    }

    private void initRecyclerView() {
        rvLayoutManager = new LinearLayoutManager(this);
        binding.rvActivitat.setLayoutManager(rvLayoutManager);

        initRecyclerViewAdapter();
    }

    private void initRecyclerViewAdapter() {
        rvActivitatAdapter = new ActivitatRecyclerViewAdapter(
                activitat -> startViewActivitatDetailsActivity(activitat)
        );
        binding.rvActivitat.setAdapter(rvActivitatAdapter);
    }

    private void initViewModel(){
        activitatViewModel = new ViewModelProvider(this).get(ActivitatViewModel.class);
        initObservers();
    }

    private void initObservers() {
        activitatViewModel.getActivitatsState().observe(this, state ->{
            switch (state.getStatus()){
                case SUCCESS:
                    assert state.getData() != null;
                    showNoActivitatsAvailable(state.getData().isEmpty());
                    rvActivitatAdapter.setActivitatList(state.getData());
                    break;
                case ERROR:
                    showNoActivitatsAvailable(true);
                    break;
                default:
                    break;
            }
        });
    }

    private void showNoActivitatsAvailable(boolean mustShow) {
        binding.clNoActivitatsAvailable.setVisibility(
                mustShow ? android.view.View.VISIBLE : android.view.View.GONE
        );
    }
    private void startViewActivitatDetailsActivity(Activitat activitat) {
        Intent intent = new Intent(this, ViewActivitatDetailsActivity.class);
        intent.putExtra("ACTIVITAT", activitat);
        startActivity(intent);
    }

    private void afegirActivitat(String name, String nameLowerCase, Adreca adreca, float estrelles,
                                 String descripcio, String photoUrl, String dataIni, String dataFi,
                                 String horaIni, String horaFi, int placesDisponibles){

        Activitat activitat = new Activitat(name, nameLowerCase, adreca, estrelles, descripcio, photoUrl,
        dataIni, dataFi, horaIni, horaFi, placesDisponibles);

        activitatViewModel.getActivitats().add(activitat);
        activitatViewModel.afegirActivitatBaseDedades(activitat);
        rvActivitatAdapter.notifyDataSetChanged();
    }

    private void borrarActivitat(String activitatName){
        List<Activitat> activitats = activitatViewModel.getActivitats();

        for(Activitat activitat: activitats){
            if(activitat.getNameLowerCase().equals(activitatName)) {
                activitatViewModel.getActivitats().remove(activitat);
                activitatViewModel.borrarActivitatBaseDedades(activitat.getId());
                break;
            }
        }

        rvActivitatAdapter.notifyDataSetChanged();
    }
}