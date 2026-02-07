package edu.ub.pis2324.projecte.presentation.data.service.repositories;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

import edu.ub.pis2324.projecte.presentation.domain.model.Hotel;
import edu.ub.pis2324.projecte.presentation.domain.model.Restaurant;
import io.reactivex.rxjava3.core.Observable;

public class RestaurantRepository {
    private static final String RESTAURANTS_COLLECTION_NAME = "restaurants";
    /* Attributes */
    private final FirebaseFirestore db;

    public RestaurantRepository() {
        db = FirebaseFirestore.getInstance();
    }

    public Observable<List<Restaurant>> getAll(){
        return Observable.create(emitter -> {
            db.collection(RESTAURANTS_COLLECTION_NAME)
                    .get()
                    .addOnFailureListener(exception -> {
                        emitter.onError(exception);
                    })
                    .addOnSuccessListener(querySnapshot -> {
                        List<Restaurant> restaurants = new ArrayList<>();
                        for (DocumentSnapshot ds : querySnapshot) {
                            Restaurant restaurant = ds.toObject(Restaurant.class);
                            restaurant.setId(ds.getId());
                            restaurants.add(restaurant);
                        }
                        emitter.onNext(restaurants);
                        emitter.onComplete();
                    });
        });
    }

    public Observable<List<Restaurant>> getByName(String restaurantName) {
        return Observable.create(emitter -> {
            db.collection(RESTAURANTS_COLLECTION_NAME)
                    .orderBy("nameLowerCase")
                    .startAt(restaurantName.toLowerCase())
                    .endAt(restaurantName.toLowerCase() + "\uf8ff") // hack
                    .get()
                    .addOnFailureListener(exception -> {
                        emitter.onError(exception);
                    })
                    .addOnSuccessListener(querySnapshot -> {
                        List<Restaurant> restaurants = new ArrayList<>();
                        for (DocumentSnapshot ds : querySnapshot) {
                            Restaurant restaurant = ds.toObject(Restaurant.class);
                            restaurant.setId(ds.getId());
                            restaurants.add(restaurant);
                        }
                        emitter.onNext(restaurants);
                        emitter.onComplete();
                    });
        });
    }

    public Observable<Void> deleteById(String restaurantID) {
        return Observable.create(emitter -> {
            db.collection(RESTAURANTS_COLLECTION_NAME)
                    .document(restaurantID)
                    .delete()
                    .addOnSuccessListener(aVoid -> {
                        emitter.onNext(null);
                        emitter.onComplete();
                    })
                    .addOnFailureListener(emitter::onError);
        });
    }

    public Observable<Void> addRestaurant(Restaurant restaurant) {
        return Observable.create(emitter -> {
            db.collection(RESTAURANTS_COLLECTION_NAME)
                    .add(restaurant)
                    .addOnSuccessListener(documentReference -> {
                        restaurant.setId(documentReference.getId());
                        emitter.onNext(null);
                        emitter.onComplete();
                    })
                    .addOnFailureListener(emitter::onError);
        });
    }
}
