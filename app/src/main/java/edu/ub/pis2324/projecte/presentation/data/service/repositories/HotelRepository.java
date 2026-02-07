package edu.ub.pis2324.projecte.presentation.data.service.repositories;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import edu.ub.pis2324.projecte.presentation.domain.model.Hotel;
import io.reactivex.rxjava3.core.Observable;

public class HotelRepository {
    private static final String HOTELS_COLLECTION_NAME = "hotels";
    /* Attributes */
    private final FirebaseFirestore db;

    public HotelRepository() {
        db = FirebaseFirestore.getInstance();
    }

    public Observable<List<Hotel>> getAll(){
        return Observable.create(emitter -> {
            db.collection(HOTELS_COLLECTION_NAME)
                    .get()
                    .addOnFailureListener(exception -> {
                        emitter.onError(exception);
                    })
                    .addOnSuccessListener(querySnapshot -> {
                        List<Hotel> hotels = new ArrayList<>();
                        for (DocumentSnapshot ds : querySnapshot) {
                            Hotel hotel = ds.toObject(Hotel.class);
                            hotel.setId(ds.getId());
                            hotels.add(hotel);
                        }
                        emitter.onNext(hotels);
                        emitter.onComplete();
                    });
        });
    }

    public Observable<List<Hotel>> getByName(String hotelName) {
        return Observable.create(emitter -> {
            db.collection(HOTELS_COLLECTION_NAME)
                    .orderBy("nameLowerCase")
                    .startAt(hotelName.toLowerCase())
                    .endAt(hotelName.toLowerCase() + "\uf8ff") // hack
                    .get()
                    .addOnFailureListener(exception -> {
                        emitter.onError(exception);
                    })
                    .addOnSuccessListener(querySnapshot -> {
                        List<Hotel> hotels = new ArrayList<>();
                        for (DocumentSnapshot ds : querySnapshot) {
                            Hotel hotel = ds.toObject(Hotel.class);
                            hotel.setId(ds.getId());
                            hotels.add(hotel);
                        }
                        emitter.onNext(hotels);
                        emitter.onComplete();
                    });
        });
    }

    public Observable<Void> deleteById(String hotelID) {
        return Observable.create(emitter -> {
            db.collection(HOTELS_COLLECTION_NAME)
                    .document(hotelID)
                    .delete()
                    .addOnSuccessListener(aVoid -> {
                        emitter.onNext(null);
                        emitter.onComplete();
                    })
                    .addOnFailureListener(emitter::onError);
        });
    }

    public Observable<Void> addHotel(Hotel hotel) {
        return Observable.create(emitter -> {
            db.collection(HOTELS_COLLECTION_NAME)
                    .add(hotel)
                    .addOnSuccessListener(documentReference -> {
                        hotel.setId(documentReference.getId());
                        emitter.onNext(null);
                        emitter.onComplete();
                    })
                    .addOnFailureListener(emitter::onError);
        });
    }
}
