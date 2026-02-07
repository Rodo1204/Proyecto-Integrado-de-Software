package edu.ub.pis2324.projecte.presentation.presentation.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.content.SharedPreferences;
import android.view.View;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Toast;

import com.google.gson.Gson;

import edu.ub.pis2324.projecte.databinding.ActivityLogInBinding;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.LogInViewModel;

public class LogInActivity extends AppCompatActivity {

    private LogInViewModel logInViewModel;
    private ActivityLogInBinding binding;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLogInBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        sharedPreferences = getSharedPreferences("USER", MODE_PRIVATE);

        /*Initializations*/
        initWidgetListeners();
        initViewModel();
    }
    private void initWidgetListeners() {

        binding.btnLogIn.setOnClickListener(ignoredView -> {
            // Delegate the log-in logic to the viewmodel
            logInViewModel.login(String.valueOf(binding.etLogInEmail.getText()).toLowerCase(),
                    String.valueOf(binding.etLogInPassword.getText())
            );
        });
        binding.btnLoginBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(LogInActivity.this, PrincipalActivity.class);
                startActivity(intent);
                overridePendingTransition(0,0);
                finish();
            }
        });
    }

    private void initViewModel() {
        /* Init viewmodel */
        logInViewModel = new ViewModelProvider(
                this
        ).get(LogInViewModel.class);

        initObservers();
    }
    private void initObservers() {
        /* Observe the login state */
        logInViewModel.getLogInState().observe(this, logInState -> {
            // Whenever there's a change in the login state of the viewmodel
            switch (logInState.getStatus()) {
                case LOADING:
                    binding.btnLogIn.setEnabled(false);
                    break;
                case SUCCESS:
                    assert logInState.getData() != null;
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    String clientToJson = new Gson().toJson(logInState.getData());
                    editor.putString("CLIENT_MODEL", clientToJson);
                    editor.putString("CLIENT_EMAIL", logInState.getData().getEmail());
                    editor.apply();

                    Intent intent = new Intent(LogInActivity.this, HomeActivity.class);
                    intent.putExtra("CLIENT_USER", logInState.getData().getUsername());
                    intent.putExtra("CLIENT_PHOTO_URL", logInState.getData().getPhotoURL());
                    intent.putExtra("CLIENT_EMAIL", logInState.getData().getEmail());
                    startActivity(intent);
                    finish();
                    break;
                case ERROR:
                    assert logInState.getError() != null;
                    String errorMessage = logInState.getError().getMessage();
                    Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show();
                    binding.btnLogIn.setEnabled(true);
                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + logInState.getStatus());
            }
        });
    }
}