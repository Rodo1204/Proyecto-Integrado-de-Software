package edu.ub.pis2324.projecte.presentation.presentation.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.view.View;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Toast;

import edu.ub.pis2324.projecte.databinding.ActivitySingUpBinding;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.SignUpViewModel;

public class SingUpActivity extends AppCompatActivity {

    private SignUpViewModel signUpViewModel;
    private ActivitySingUpBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySingUpBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        /*Initializations*/
        initWidgetListeners();
        initViewModel();
    }

    private void initWidgetListeners() {
        binding.btnSingUp.setOnClickListener(ignoredView -> {
            String username = binding.etSingUpUsername.getText().toString();
            String password = binding.etSingUppassword.getText().toString();
            String password2 = binding.etSingUpPassword2.getText().toString();
            String email = binding.etSingUpEmail.getText().toString().toLowerCase();

            signUpViewModel.signUp(username, password, password2, email);

        });
        binding.btnSignupBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SingUpActivity.this, PrincipalActivity.class);
                startActivity(intent);
                overridePendingTransition(0,0);
                finish();
            }
        });
    }

    private void initViewModel() {
        /* Init viewmodel */
        signUpViewModel = new ViewModelProvider(
                this
        ).get(SignUpViewModel.class);

        initObservers();
    }

    private void initObservers(){
        signUpViewModel.getSignUpState().observe(this, signUpState->{
            switch (signUpState.getStatus()) {
                case LOADING:
                    binding.btnSingUp.setEnabled(false);
                    break;
                case SUCCESS:
                    Toast.makeText(getBaseContext(), "Se ha registrado correctamente", Toast.LENGTH_SHORT).show();
                    // Si signUp no lanza una excepción, significa que el registro fue exitoso
                    // Volver a la actividad de log-in
                    finish(); // Finalizar la actividad actual (SignUpActivity) para volver a la actividad de log-in
                    break;
                case ERROR:
                    String errorMessage = signUpState.getError().getMessage();
                    Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show();
                    binding.btnSingUp.setEnabled(true);
                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + signUpState.getStatus());
            }
        });
    }
}