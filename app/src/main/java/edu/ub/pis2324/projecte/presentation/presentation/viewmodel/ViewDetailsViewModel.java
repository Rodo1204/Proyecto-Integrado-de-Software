package edu.ub.pis2324.projecte.presentation.presentation.viewmodel;

import android.app.Application;
import android.content.SharedPreferences;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModel;

import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.List;

import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import edu.ub.pis2324.projecte.presentation.domain.model.Reservable;
import edu.ub.pis2324.projecte.presentation.domain.model.Restaurant;
import edu.ub.pis2324.projecte.presentation.domain.usecases.FetchWishListClientUseCase;
import edu.ub.pis2324.projecte.presentation.domain.usecases.OperationWishListUseCase;
import edu.ub.pis2324.projecte.presentation.utils.livedata.StateLiveData;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class ViewDetailsViewModel extends AndroidViewModel {

    private final OperationWishListUseCase operationWishListUseCase;
    private final StateLiveData<Void> viewDetailState;
    private final StateLiveData<Client> clientState;
    CompositeDisposable compositeDisposable;

    public ViewDetailsViewModel(Application application) {
        super(application);
        viewDetailState = new StateLiveData<>();
        operationWishListUseCase = new OperationWishListUseCase();
        compositeDisposable = new CompositeDisposable();
        clientState = new StateLiveData<>();
        try {
            SharedPreferences preferences = application
                    .getSharedPreferences("USER", application.MODE_PRIVATE);
            String json = preferences.getString("CLIENT_MODEL", null);
            Client client = new Gson().fromJson(json, Client.class);
            this.clientState.postSuccess(client);
        } catch (Exception e) {
            clientState.postError(e);
        }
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
     *
     * @return the state of the sign-up
     */
    public StateLiveData<Void> getViewDetailState() {
        return viewDetailState;
    }

    public StateLiveData<Client> getClientState() {
        return clientState;
    }

    public void addToCart(Reservable reservable, String clientId) {
        operationWishListUseCase.addToCart(reservable, clientId);
    }

    public void removeToCart(Reservable reservable, String clientId) {
        operationWishListUseCase.removeFromWishlist(reservable, clientId);
    }

    public void check(Reservable reservable, String clientId) {
        viewDetailState.postLoading();

        Disposable d = operationWishListUseCase.containsObject(reservable, clientId)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        contains -> {
                            if (contains) {
                                viewDetailState.postError(new Throwable("Item already in Wishlist"));
                            } else {
                                viewDetailState.postSuccess(null);
                            }
                        }, // Coma añadida aquí
                        throwable -> viewDetailState.postError(throwable)
                );

        compositeDisposable.add(d);
    }
}
