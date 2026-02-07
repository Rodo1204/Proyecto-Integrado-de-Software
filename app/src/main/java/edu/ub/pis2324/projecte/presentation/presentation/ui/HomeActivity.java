package edu.ub.pis2324.projecte.presentation.presentation.ui;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;

import com.google.gson.Gson;

import edu.ub.pis2324.projecte.R;
import edu.ub.pis2324.projecte.databinding.ActivityHomeBinding;
import edu.ub.pis2324.projecte.presentation.domain.model.Client;

public class HomeActivity extends AppCompatActivity {

    private ActivityHomeBinding binding;
    private String email;
    private String clientUser;
    private String clientPhotoUrl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        initRecursos();
        initRecursosImatges();
    }

    private void initRecursos(){

        email = getIntent().getStringExtra("CLIENT_EMAIL");
        clientUser = getIntent().getStringExtra("CLIENT_USER");
        clientPhotoUrl = getIntent().getStringExtra("CLIENT_PHOTO_URL");

        binding.idNavigationView.setSelectedItemId(R.id.homePrincipal);

        binding.idNavigationView.setOnItemSelectedListener(item -> {

            int itemId = item.getItemId();

            if(itemId == R.id.homePrincipal){
                return true;
            }else if (itemId == R.id.profileF) {
                Intent intent = new Intent(getApplicationContext(), ProfileActivity.class);
                intent.putExtra("CLIENT_EMAIL", email);
                intent.putExtra("CLIENT_USER", clientUser);
                intent.putExtra("CLIENT_PHOTO_URL", clientPhotoUrl);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                overridePendingTransition(0,0);
                finish();
                return true;
            }else if(itemId == R.id.booking){
                Client client = obtenerCliente();
                Intent intent = new Intent(getApplicationContext(), GestorReservaActivity.class);
                intent.putExtra("CLIENT_OBJECT", client); // Pasa el objeto del cliente
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                overridePendingTransition(0,0);
                //finish();
                return true;
            }
            return false;
        });
    }

    private void initRecursosImatges(){
        binding.CardView1.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                // Acción a realizar cuando se hace clic en la imagen
                // Por ejemplo, abrir otra actividad
                Client client = obtenerCliente();
                Intent intent = new Intent(HomeActivity.this, HotelActivity.class);
                intent.putExtra("CLIENT_OBJECT", client); // Pasa el objeto del cliente
                startActivity(intent);
                overridePendingTransition(0,0);
            }

        });

        binding.CardView2.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                // Acción a realizar cuando se hace clic en la imagen
                // Por ejemplo, abrir otra actividad
                Client client = obtenerCliente();
                Intent intent = new Intent(HomeActivity.this, RestaurantActivity.class);
                intent.putExtra("CLIENT_OBJECT", client); // Pasa el objeto del cliente
                startActivity(intent);
                overridePendingTransition(0,0);
            }

        });

        binding.CardView4.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                // Acción a realizar cuando se hace clic en la imagen
                // Por ejemplo, abrir otra actividad
                Client client = obtenerCliente();
                Intent intent = new Intent(HomeActivity.this, ActivityActivity.class);
                intent.putExtra("CLIENT_OBJECT", client); // Pasa el objeto del cliente
                startActivity(intent);
                overridePendingTransition(0,0);
            }

        });
    }

    // Método para obtener el cliente desde SharedPreferences
    private Client obtenerCliente() {
        SharedPreferences preferences = getSharedPreferences("USER", MODE_PRIVATE);
        String json = preferences.getString("CLIENT_MODEL", null);
        return new Gson().fromJson(json, Client.class);
    }
}