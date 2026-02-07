package edu.ub.pis2324.projecte.presentation.presentation.viewmodel;

import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import edu.ub.pis2324.projecte.presentation.domain.model.Hotel;
import edu.ub.pis2324.projecte.presentation.domain.usecases.FetchHotelsByNameUseCase;
import edu.ub.pis2324.projecte.presentation.domain.usecases.FetchHotelsCatalogUseCase;
import edu.ub.pis2324.projecte.presentation.domain.usecases.OperationHotelUseCase;
import edu.ub.pis2324.projecte.presentation.utils.livedata.StateLiveData;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class HotelViewModel extends ViewModel {
    /* Attributes */
    private final List<Hotel> hotels;
    private final FetchHotelsCatalogUseCase fetchHotelsCatalogUseCase;
    private final FetchHotelsByNameUseCase fetchHotelsByNameUseCase;

    private OperationHotelUseCase operationHotelUseCase;
    private final StateLiveData<List<Hotel>> hotelsState;
    private final CompositeDisposable compositeDisposable;

    /* Constructor */
    public HotelViewModel() {
        super();
        hotels = new ArrayList<Hotel>();
        fetchHotelsCatalogUseCase = new FetchHotelsCatalogUseCase();
        fetchHotelsByNameUseCase = new FetchHotelsByNameUseCase();
        operationHotelUseCase = new OperationHotelUseCase();
        hotelsState = new StateLiveData<List<Hotel>>();
        compositeDisposable = new CompositeDisposable();
    }

    /**
     * Parent class (ViewModel's) lifecycle-related method
     * that is invoked when the activity is purposedly destroyed.
     */
    @Override
    public void onCleared() {
        compositeDisposable.dispose();
    }

    public List<Hotel> getHotels(){return hotels;}

    /**
     * Returns the state of the hotels being fetched
     * @return the state of the hotels being fetched
     */
    public StateLiveData<List<Hotel>> getHotelsState() {
        return hotelsState;
    }

    public void fetchHotelsCatalog() {
        hotelsState.postLoading();

        Disposable d = fetchHotelsCatalogUseCase.execute()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        gottenHotels -> {
                            hotels.clear();
                            hotels.addAll(gottenHotels);
                            hotelsState.postSuccess(hotels);
                        },
                        throwable -> {
                            hotelsState.postError(new Throwable("Couldn't fetch hotels catalog."));
                        }
                );
        compositeDisposable.add(d);
    }

    public void fetchHotelsByName(String name) {
        hotelsState.postLoading();

        Disposable d = fetchHotelsByNameUseCase.execute(name)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        gottenHotels -> {
                            hotels.clear();
                            hotels.addAll(gottenHotels);
                            hotelsState.postSuccess(hotels);
                        },
                        throwable -> {
                            hotelsState.postError(new Throwable("Couldn't fetch hotels catalog."));
                        }
                );
        compositeDisposable.add(d);
    }

    public void borrarHotelBaseDedades(String hotelID){

        Disposable d = operationHotelUseCase.executeBorrar(hotelID)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        gottenActivitats -> {
                        },
                        throwable -> {
                        }
                );
        compositeDisposable.add(d);
    }

    public void afegirHotelBaseDedades(Hotel hotel){

        Disposable d = operationHotelUseCase.executeAfegir(hotel)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        gottenActivitats -> {
                        },
                        throwable -> {
                        }
                );
        compositeDisposable.add(d);
    }
}
