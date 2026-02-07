package edu.ub.pis2324.projecte.presentation.presentation.viewmodel;

import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

import edu.ub.pis2324.projecte.presentation.domain.model.Hotel;
import edu.ub.pis2324.projecte.presentation.domain.model.Restaurant;
import edu.ub.pis2324.projecte.presentation.domain.usecases.FetchRestaurantsByNameUseCase;
import edu.ub.pis2324.projecte.presentation.domain.usecases.FetchRestaurantsCatalogUseCase;
import edu.ub.pis2324.projecte.presentation.domain.usecases.OperationRestaurantUseCase;
import edu.ub.pis2324.projecte.presentation.utils.livedata.StateLiveData;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class RestaurantViewModel extends ViewModel {
    /* Attributes */
    private final List<Restaurant> restaurants;
    private final FetchRestaurantsCatalogUseCase fetchRestaurantsCatalogUseCase;
    private final FetchRestaurantsByNameUseCase fetchRestaurantsByNameUseCase;

    private final OperationRestaurantUseCase operationRestaurantUseCase;
    private final StateLiveData<List<Restaurant>> restaurantsState;

    private final CompositeDisposable compositeDisposable;

    /* Constructor */
    public RestaurantViewModel() {
        super();
        restaurants = new ArrayList<Restaurant>();
        fetchRestaurantsCatalogUseCase = new FetchRestaurantsCatalogUseCase();
        fetchRestaurantsByNameUseCase = new FetchRestaurantsByNameUseCase();
        operationRestaurantUseCase = new OperationRestaurantUseCase();
        restaurantsState = new StateLiveData<List<Restaurant>>();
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

    public List<Restaurant> getRestaurants(){return restaurants;}

    /**
     * Returns the state of the restaurants being fetched
     * @return the state of the restaurants being fetched
     */
    public StateLiveData<List<Restaurant>> getRestaurantsState() {
        return restaurantsState;
    }

    public void fetchRestaurantsCatalog() {
        restaurantsState.postLoading();

        Disposable d = fetchRestaurantsCatalogUseCase.execute()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        gottenRestaurants -> {
                            restaurants.clear();
                            restaurants.addAll(gottenRestaurants);
                            restaurantsState.postSuccess(restaurants);
                        },
                        throwable -> {
                            restaurantsState.postError(new Throwable("Couldn't fetch restaurants catalog."));
                        }
                );
        compositeDisposable.add(d);
    }

    public void fetchRestaurantsByName(String name) {
        restaurantsState.postLoading();

        Disposable d = fetchRestaurantsByNameUseCase.execute(name)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        gottenRestaurants -> {
                            restaurants.clear();
                            restaurants.addAll(gottenRestaurants);
                            restaurantsState.postSuccess(restaurants);
                        },
                        throwable -> {
                            restaurantsState.postError(new Throwable("Couldn't fetch restaurants catalog."));
                        }
                );
        compositeDisposable.add(d);
    }
    public void borrarRestaurantBaseDedades(String restaurantID){

        Disposable d = operationRestaurantUseCase.executeBorrar(restaurantID)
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

    public void afegirRestaurantBaseDedades(Restaurant restaurant){

        Disposable d = operationRestaurantUseCase.executeAfegir(restaurant)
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
