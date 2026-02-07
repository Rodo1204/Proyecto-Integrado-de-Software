package edu.ub.pis2324.projecte.presentation.domain.usecases;

import edu.ub.pis2324.projecte.presentation.data.service.repositories.HotelRepository;
import edu.ub.pis2324.projecte.presentation.data.service.repositories.RestaurantRepository;
import edu.ub.pis2324.projecte.presentation.domain.model.Hotel;
import edu.ub.pis2324.projecte.presentation.domain.model.Restaurant;
import io.reactivex.rxjava3.core.Observable;

public class OperationRestaurantUseCase {

    private RestaurantRepository restaurantRepository;

    /**
     * Constructor
     */
    public OperationRestaurantUseCase() {
        restaurantRepository = new RestaurantRepository();
    }

    /**
     * Executes the fetch activities catalog use case.
     * @return
     */
    public Observable<Void> executeBorrar(String restaurantID) {
        return restaurantRepository.deleteById(restaurantID);
    }

    public Observable<Void> executeAfegir(Restaurant restaurant) {
        return restaurantRepository.addRestaurant(restaurant);
    }
}
