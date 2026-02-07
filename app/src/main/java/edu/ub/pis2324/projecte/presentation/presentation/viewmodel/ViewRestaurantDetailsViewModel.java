package edu.ub.pis2324.projecte.presentation.presentation.viewmodel;

import androidx.lifecycle.ViewModel;

import edu.ub.pis2324.projecte.presentation.domain.model.Restaurant;
import edu.ub.pis2324.projecte.presentation.utils.livedata.StateLiveData;

public class ViewRestaurantDetailsViewModel extends ViewModel {
    private final StateLiveData<Restaurant> restaurant;

    public ViewRestaurantDetailsViewModel() {
        restaurant = new StateLiveData<>();
    }

    public StateLiveData<Restaurant> getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant.postSuccess(restaurant);
    }
}
