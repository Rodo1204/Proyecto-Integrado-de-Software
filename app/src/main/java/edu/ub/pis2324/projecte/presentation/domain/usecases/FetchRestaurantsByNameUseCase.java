package edu.ub.pis2324.projecte.presentation.domain.usecases;

import java.util.List;

import edu.ub.pis2324.projecte.presentation.data.service.repositories.RestaurantRepository;
import edu.ub.pis2324.projecte.presentation.domain.model.Restaurant;
import io.reactivex.rxjava3.core.Observable;

public class FetchRestaurantsByNameUseCase {
    /* Attributes */
    private RestaurantRepository restaurantRepository;

    /**
     * Constructor
     */
    public FetchRestaurantsByNameUseCase() {
        restaurantRepository = new RestaurantRepository();
    }

    public Observable<List<Restaurant>> execute(String name) {
        return restaurantRepository.getByName(name);
    }
}
