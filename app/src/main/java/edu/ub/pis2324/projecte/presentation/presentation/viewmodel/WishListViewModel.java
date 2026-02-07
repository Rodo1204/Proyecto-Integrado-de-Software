package edu.ub.pis2324.projecte.presentation.presentation.viewmodel;

import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

import edu.ub.pis2324.projecte.presentation.domain.model.Reservable;
import edu.ub.pis2324.projecte.presentation.domain.usecases.FetchWishListClientUseCase;
import edu.ub.pis2324.projecte.presentation.domain.usecases.OperationWishListUseCase;
import edu.ub.pis2324.projecte.presentation.utils.livedata.StateLiveData;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class WishListViewModel extends ViewModel {

    private final List<Reservable> reservablesList;
    private final FetchWishListClientUseCase fetchWishListClientUseCase;

    private final OperationWishListUseCase operationWishListUseCase;
    private final StateLiveData<List<Reservable>> wishlistState;
    private final CompositeDisposable compositeDisposable = new CompositeDisposable();

    private int selectedPosition = -1; // campo para el elemento seleccionado

    /* Constructor */
    public WishListViewModel() {
        super();
        reservablesList = new ArrayList<>();
        fetchWishListClientUseCase = new FetchWishListClientUseCase();
        operationWishListUseCase = new OperationWishListUseCase();
        wishlistState = new StateLiveData<>();
    }

    @Override
    public void onCleared() {
        compositeDisposable.dispose();
    }
    /**
     * Returns the state of the log-in
     * @return the state of the log-in
     */
    public StateLiveData<List<Reservable>> getWishlistState() {
        return wishlistState;
    }

    /**
     * Logs in the user
     */
    public void setFetchWishListClientUseCase(String clientId) {
        wishlistState.postLoading();

        Disposable d = fetchWishListClientUseCase.execute(clientId)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        gottenActivitats -> {
                            reservablesList.clear();
                            reservablesList.addAll(gottenActivitats);
                            wishlistState.postSuccess(reservablesList);
                        },
                        throwable -> {
                            wishlistState.postError(new Throwable("Couldn't fetch establishment catalog."));
                        }
                );
        compositeDisposable.add(d);
    }

    public void setSelectedPosition(int position) {
        selectedPosition = position;
    }

    public int getSelectedPosition() {
        return selectedPosition;
    }

    public void removeFromWishList(Reservable reservable, String clienId) {

        operationWishListUseCase.removeFromWishlist(reservable, clienId);
        reservablesList.remove(reservable);
        wishlistState.postSuccess(reservablesList);

    }
}
