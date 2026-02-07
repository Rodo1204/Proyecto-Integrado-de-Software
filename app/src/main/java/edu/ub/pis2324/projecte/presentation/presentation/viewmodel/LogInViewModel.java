package edu.ub.pis2324.projecte.presentation.presentation.viewmodel;

import androidx.lifecycle.ViewModel;

import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import edu.ub.pis2324.projecte.presentation.domain.usecases.LogInUseCase;
import edu.ub.pis2324.projecte.presentation.utils.livedata.StateLiveData;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class LogInViewModel extends ViewModel {

    /* Attributes */
    private final StateLiveData<Client> logInState;

    private LogInUseCase logInUseCase;

    private final CompositeDisposable compositeDisposable = new CompositeDisposable();

    /* Constructor */
    public LogInViewModel() {
        logInUseCase = new LogInUseCase();
        logInState = new StateLiveData<>();
    }

    @Override
    public void onCleared() {
        compositeDisposable.dispose();
    }
    /**
     * Returns the state of the log-in
     * @return the state of the log-in
     */
    public StateLiveData<Client> getLogInState() {
        return logInState;
    }

    /**
     * Logs in the user
     * @param email the username
     * @param password the password
     */
    public void login(String email, String password) {
        logInState.postLoading();

        /* Invoca cas d'ús */
        Disposable d = logInUseCase.execute(email, password)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        client -> logInState.postSuccess(client),  // Si no hi ha error, s'executa aquesta funció
                        throwable -> logInState.postError(throwable) // Sinó hi ha error, s'executa aquesta
                );

        compositeDisposable.add(d);
    }
}
