package edu.ub.pis2324.projecte.presentation.domain.usecases;

import java.util.List;

import edu.ub.pis2324.projecte.presentation.data.service.repositories.RestaurantRepository;
import edu.ub.pis2324.projecte.presentation.domain.model.Restaurant;
import io.reactivex.rxjava3.core.Observable;

public class FetchRestaurantsCatalogUseCase {
    /* Attributes */
    private RestaurantRepository restaurantRepository;

    /**
     * Constructor
     */
    public FetchRestaurantsCatalogUseCase() {
        restaurantRepository = new RestaurantRepository();
    }

    /**
     * Executes the fetch restaurants catalog use case.
     * @return
     */
    public Observable<List<Restaurant>> execute() {
        return restaurantRepository.getAll();
    }
}
