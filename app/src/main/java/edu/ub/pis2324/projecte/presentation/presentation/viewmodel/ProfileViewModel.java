package edu.ub.pis2324.projecte.presentation.presentation.viewmodel;

import static android.content.Context.MODE_PRIVATE;

import android.app.Application;
import android.content.SharedPreferences;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModel;

import com.google.gson.Gson;

import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import edu.ub.pis2324.projecte.presentation.domain.usecases.ChangePasswordClientUseCase;
import edu.ub.pis2324.projecte.presentation.utils.livedata.StateLiveData;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class ProfileViewModel extends AndroidViewModel {

    private final StateLiveData<Client> profileInState;
    private ChangePasswordClientUseCase changePasswordClientUseCase;

    private final CompositeDisposable compositeDisposable = new CompositeDisposable();

    /* Constructor */
    public ProfileViewModel(Application application) {
        super(application);
        changePasswordClientUseCase = new ChangePasswordClientUseCase();
        profileInState = new StateLiveData<>();
        try {
            SharedPreferences preferences = application
                    .getSharedPreferences("USER", MODE_PRIVATE);
            String json = preferences.getString("CLIENT_MODEL", null);
            Client client = new Gson().fromJson(json, Client.class);
            this.profileInState.postSuccess(client);
        } catch (Exception e) {
            profileInState.postError(e);
        }
    }

    @Override
    public void onCleared() {
        compositeDisposable.dispose();
    }
    /**
     * Returns the state of the log-in
     * @return the state of the log-in
     */
    public StateLiveData<Client> getProfileInState() {
        return profileInState;
    }

    public void modifyPassword(String clientID, String newPassword) {

        profileInState.postLoading();

        /* Invoca el caso de uso para modificar la contraseña */
        Disposable d = changePasswordClientUseCase.modifyPassword(clientID, newPassword)
                .subscribeOn(Schedulers.io()) // Ejecuta la operación en un hilo de fondo
                .observeOn(AndroidSchedulers.mainThread()) // Observa el resultado en el hilo principal
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        result -> {
                            if (result) {
                                profileInState.postSuccess(null);
                            } else {
                                profileInState.postError(null);
                            }
                        }
                );
        compositeDisposable.add(d);
    }

}

