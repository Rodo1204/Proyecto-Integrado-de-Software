package edu.ub.pis2324.projecte.presentation.presentation.ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;


import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.squareup.picasso.Picasso;

import edu.ub.pis2324.projecte.R;
import edu.ub.pis2324.projecte.databinding.ActivityProfileBinding;
import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.ProfileViewModel;

public class ProfileActivity extends AppCompatActivity {

    private ProfileViewModel profileViewModel;
    private ActivityProfileBinding binding;
    private Client client;
    private SharedPreferences sharedPreferences;

    public interface InputTextDialogListener {
        void onTextEntered(String text);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityProfileBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        sharedPreferences = getSharedPreferences("USER", MODE_PRIVATE);

        initWidgetListeners();
        initNavBar();
        initViewModel();

        final OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                Intent intent = new Intent(ProfileActivity.this, HomeActivity.class);
                startActivity(intent);
                overridePendingTransition(0,0);
                finish();
            }
        };
        getOnBackPressedDispatcher().addCallback(this, callback);
    }

    private void initWidgetListeners() {
        binding.btnProfileLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.remove("CLIENT_MODEL");
                editor.apply();
                Intent intent = new Intent(ProfileActivity.this, PrincipalActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
            }
        });

        binding.btnProfileModify.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showInputDialog(new InputTextDialogListener() {
                    @Override
                    public void onTextEntered(String text) {
                        // Aquí puedes hacer lo que quieras con el texto ingresado
                        // Por ejemplo, modificar la contraseña del usuario
                        profileViewModel.modifyPassword(client.getEmail(), text);
                    }
                });
            }
        });

        binding.btnProfileSaved.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ProfileActivity.this, WishList.class);
                intent.putExtra("CLIENT_EMAIL", client.getEmail());
                startActivity(intent);
                overridePendingTransition(0,0);
            }
        });
    }

    private void showInputDialog(final InputTextDialogListener listener) {
        // Crear un EditText para que el usuario introduzca el texto
        final EditText input = new EditText(ProfileActivity.this);

        // Crear un diálogo personalizado con un campo de entrada de texto
        AlertDialog.Builder builder = new AlertDialog.Builder(ProfileActivity.this);
        builder.setTitle("Introduce la nueva contraseña:");
        builder.setView(input);

        // Configurar los botones del diálogo
        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String userInput = input.getText().toString();
                // Llamar al método onTextEntered() de la interfaz con el texto introducido
                listener.onTextEntered(userInput);
                dialog.dismiss(); // Cerrar el diálogo después de enviar el texto
            }
        });
        builder.setNegativeButton("Cancelar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel(); // Cancelar el diálogo si se hace clic en Cancelar
            }
        });

        // Mostrar el diálogo
        builder.show();
    }


    private void initNavBar(){
        binding.idNavigationView.setSelectedItemId(R.id.profileF);
        binding.idNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.profileF) {
                return true;
            }else if (itemId == R.id.homePrincipal) {
                Intent intent = new Intent(getApplicationContext(), HomeActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                overridePendingTransition(0, 0);
                finish();
                return true;

            }else if(itemId == R.id.booking){
                Intent intent = new Intent(getApplicationContext(), GestorReservaActivity.class);
                intent.putExtra("CLIENT_OBJECT", client );
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                overridePendingTransition(0,0);
                //finish();
                return true;
            }
            return false;
        });


        binding.btnProfileBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ProfileActivity.this, HomeActivity.class);
                startActivity(intent);
                overridePendingTransition(0,0);
                finish();
            }
        });
    }

    private void initViewModel() {
        /* Init viewmodel */
        profileViewModel = new ViewModelProvider(
                this
        ).get(ProfileViewModel.class);

        initObservers();
    }

    private void initObservers() {
        /* Observe the login state */
        profileViewModel.getProfileInState().observe(this, profileInState -> {
            // Whenever there's a change in the login state of the viewmodel
            switch (profileInState.getStatus()) {
                case LOADING:
                    String LoadingMessage = "Configurando";
                    Toast.makeText(this, LoadingMessage, Toast.LENGTH_SHORT).show();
                    break;
                case SUCCESS:
                    if(profileInState.getData() != null){
                        client = profileInState.getData();
                        if(client.getPhotoURL() == null){
                            Picasso.get().load(R.drawable.generic_user).into(binding.circularImageView);
                        }else{
                            Picasso.get().load(client.getPhotoURL()).into(binding.circularImageView);
                        }
                        binding.etProfileName.setText(client.getUsername());
                        binding.etProfileEmail.setText(client.getEmail());
                        break;
                    }
                    String SuccessMessage = "Se ha modificado correctamente";
                    Toast.makeText(this, SuccessMessage, Toast.LENGTH_SHORT).show();
                    break;
                case ERROR:
                    String errorMessage = profileInState.getError().getMessage();
                    Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show();
                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + profileInState.getStatus());
            }
        });
    }

}