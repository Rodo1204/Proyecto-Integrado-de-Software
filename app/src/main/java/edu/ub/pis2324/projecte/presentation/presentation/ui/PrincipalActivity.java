package edu.ub.pis2324.projecte.presentation.presentation.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import edu.ub.pis2324.projecte.databinding.ActivityPrincipalBinding;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.LogInViewModel;

public class PrincipalActivity extends AppCompatActivity {

    private ActivityPrincipalBinding binding;
    private LogInViewModel logInViewModel;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        /* Set view binding */
        binding = ActivityPrincipalBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        sharedPreferences = getSharedPreferences("USER", MODE_PRIVATE);

        if(sharedPreferences.getString("CLIENT_MODEL", null ) != null){
            Intent intent = new Intent(PrincipalActivity.this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        }
        /* Initializations */
        initWidgetListeners();

    }

    private void initWidgetListeners() {
        binding.idLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(PrincipalActivity.this, LogInActivity.class);
                startActivity(intent);
            }
        });

        binding.idSignup.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(PrincipalActivity.this, SingUpActivity.class);
                startActivity(intent);
            }


        });
    }
}