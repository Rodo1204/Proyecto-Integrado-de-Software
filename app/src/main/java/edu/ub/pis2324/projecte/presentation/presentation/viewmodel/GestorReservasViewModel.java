package edu.ub.pis2324.projecte.presentation.presentation.viewmodel;

import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import edu.ub.pis2324.projecte.presentation.domain.model.Reserva;
import edu.ub.pis2324.projecte.presentation.domain.model.Reservable;
import edu.ub.pis2324.projecte.presentation.domain.usecases.FetchReservasClientUseCase;
import edu.ub.pis2324.projecte.presentation.domain.usecases.FetchWishListClientUseCase;
import edu.ub.pis2324.projecte.presentation.utils.livedata.StateLiveData;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class GestorReservasViewModel extends ViewModel {

    private final List<Reserva> reservableList;
    private final FetchReservasClientUseCase fetchReservasClientUseCase;
    private final StateLiveData<List<Reserva>> reservableState;

    private final CompositeDisposable compositeDisposable = new CompositeDisposable();

    /* Constructor */
    public GestorReservasViewModel() {
        super();
        reservableList = new ArrayList<>();
        fetchReservasClientUseCase = new FetchReservasClientUseCase();
        reservableState = new StateLiveData<>();
    }

    @Override
    public void onCleared() {
        compositeDisposable.dispose();
    }
    /**

     Returns the state of the log-in
     @return the state of the log-in*/
    public StateLiveData<List<Reserva>> getReservableState() {
        return reservableState;
    }

    /**

     Logs in the user*/
    public void setFetchReservasClientUseCase(String clientId) {
        reservableState.postLoading();

        Disposable d = fetchReservasClientUseCase.execute(clientId)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        gottenActivitats -> {
                            reservableList.clear();
                            reservableList.addAll(gottenActivitats);

                            reservableState.postSuccess(reservableList);
                        },
                        throwable -> {
                            reservableState.postError(new Throwable("Couldn't fetch establishment catalog."));
                        }
                );
        compositeDisposable.add(d);
        

    }
}