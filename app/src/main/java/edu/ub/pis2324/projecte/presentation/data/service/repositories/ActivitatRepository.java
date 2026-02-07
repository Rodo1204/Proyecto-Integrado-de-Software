package edu.ub.pis2324.projecte.presentation.data.service.repositories;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import io.reactivex.rxjava3.core.Observable;

public class ActivitatRepository {

    private static final String ACTIVITATS_COLLECTION_NAME = "activitat";
    /* Attributes */
    private final FirebaseFirestore db;

    public ActivitatRepository() {
        db = FirebaseFirestore.getInstance();
    }

    public Observable<List<Activitat>> getAll(){
        return Observable.create(emitter -> {
            db.collection(ACTIVITATS_COLLECTION_NAME)
                    .get()
                    .addOnFailureListener(exception -> {
                        emitter.onError(exception);
                    })
                    .addOnSuccessListener(querySnapshot -> {
                        List<Activitat> activitats = new ArrayList<>();
                        for (DocumentSnapshot ds : querySnapshot) {
                            Activitat activitat = ds.toObject(Activitat.class);
                            activitat.setId(ds.getId());
                            activitats.add(activitat);
                        }
                        emitter.onNext(activitats);
                        emitter.onComplete();
                    });
        });
    }

    public Observable<List<Activitat>> getByName(String activitatName) {
        return Observable.create(emitter -> {
            db.collection(ACTIVITATS_COLLECTION_NAME)
                    .orderBy("nameLowerCase")
                    .startAt(activitatName.toLowerCase())
                    .endAt(activitatName.toLowerCase() + "\uf8ff")
                    .get()
                    .addOnFailureListener(exception -> {
                        emitter.onError(exception);
                    })
                    .addOnSuccessListener(querySnapshot -> {
                        List<Activitat> activitats = new ArrayList<>();
                        for (DocumentSnapshot ds : querySnapshot) {
                            Activitat activitat = ds.toObject(Activitat.class);
                            activitat.setId(ds.getId());
                            activitats.add(activitat);
                        }
                        emitter.onNext(activitats);
                        emitter.onComplete();
                    });
        });
    }

    public Observable<Void> deleteById(String actvitatID) {
        return Observable.create(emitter -> {
            db.collection(ACTIVITATS_COLLECTION_NAME)
                    .document(actvitatID)
                    .delete()
                    .addOnSuccessListener(aVoid -> {
                        emitter.onNext(null);
                        emitter.onComplete();
                    })
                    .addOnFailureListener(emitter::onError);
        });
    }

    public Observable<Void> addActivitat(Activitat activitat) {
        return Observable.create(emitter -> {
            db.collection(ACTIVITATS_COLLECTION_NAME)
                    .add(activitat)
                    .addOnSuccessListener(documentReference -> {
                        activitat.setId(documentReference.getId());
                        emitter.onNext(null);
                        emitter.onComplete();
                    })
                    .addOnFailureListener(emitter::onError);
        });
    }



}
