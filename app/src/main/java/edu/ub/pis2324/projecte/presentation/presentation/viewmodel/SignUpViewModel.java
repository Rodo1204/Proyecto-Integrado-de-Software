package edu.ub.pis2324.projecte.presentation.presentation.viewmodel;

import androidx.lifecycle.ViewModel;

import edu.ub.pis2324.projecte.presentation.domain.usecases.SignUpUseCase;
import edu.ub.pis2324.projecte.presentation.utils.livedata.StateLiveData;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class SignUpViewModel extends ViewModel {

    private final SignUpUseCase signUpUseCase;
    /* LiveData */
    private final StateLiveData<Void> signUpState;
    /* RxJava */
    CompositeDisposable compositeDisposable;

    /* Constructor */
    public SignUpViewModel() {
        super();
        this.signUpUseCase = new SignUpUseCase();
        this.signUpState = new StateLiveData<>();
        compositeDisposable = new CompositeDisposable();
    }

    /**
     * Parent class (ViewModel's) lifecycle-related method
     * that is invoked when the activity is purposedly destroyed.
     */
    @Override
    protected void onCleared() {
        super.onCleared();
        compositeDisposable.dispose();
    }

    /**
     * Returns the state of the sign-up
     * @return the state of the sign-up
     */
    public StateLiveData<Void> getSignUpState() {
        return signUpState;
    }

    /**
     * Signs up the user
     * @param username the username
     * @param password the password
     * @param passwordConfirmation the password confirmation
     */
    public void signUp(String username, String password, String passwordConfirmation, String email) {

        signUpState.postLoading();

        Disposable d = signUpUseCase.execute(username, password, passwordConfirmation, email)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        ignored -> signUpState.postSuccess(null),
                        throwable -> signUpState.postError(throwable)
                );

        compositeDisposable.add(d);
    }
}
