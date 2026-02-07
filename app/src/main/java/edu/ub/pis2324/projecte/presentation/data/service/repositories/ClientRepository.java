package edu.ub.pis2324.projecte.presentation.data.service.repositories;


import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import edu.ub.pis2324.projecte.presentation.domain.model.Reservable;
import io.reactivex.rxjava3.core.Observable;

public class ClientRepository {

    private static final String CLIENTS_COLLECTION_NAME = "clients";
    /* Attributes */
    private final FirebaseFirestore db;

    public ClientRepository() {
        db = FirebaseFirestore.getInstance();
    }

    /**
     * Get a client by id.
     * @param id The client id.
     * @return A Observable with the client or null if it doesn't exist.
     */
    public Observable<Client> getById(String id) {
        return Observable.create(emitter -> {
            db.collection(CLIENTS_COLLECTION_NAME)
                    .document(id)
                    .get()
                    .addOnFailureListener(exception -> {
                        emitter.onError(exception);
                    })
                    .addOnSuccessListener(documentSnapshot -> {
                        if (documentSnapshot.exists()) {
                            Client client = documentSnapshot.toObject(Client.class);
                            emitter.onNext(client);
                            emitter.onComplete();
                        } else {
                            emitter.onError(new NoSuchElementException());
                        }
                    });
        });
    }



    /**
     * Add a client to the Firebase CloudFirestore.
     * @param client The client to add.
     * @return A Observable with true if the client was added
     *          or an error if it already exists.
     */
    public Observable<Boolean> add(Client client) {
        return Observable.create(emitter -> {
            db.collection(CLIENTS_COLLECTION_NAME)
                    .document(client.getEmail())   //El ID de este documento será el mismo que el ID del cliente
                    .set(client)
                    .addOnFailureListener(exception -> {
                        emitter.onError(exception);
                    })
                    .addOnSuccessListener(ignored -> {
                        emitter.onNext(true);
                        emitter.onComplete();
                    });
        });
    }

    /**
     * Update an existing client in the Firebase CloudFirestore.
     * @param client The client to update.
     * @return A Observable with true if the client was updated successfully,
     *          or an error if the operation fails.
     */
    public Observable<Boolean> update(Client client) {
        return Observable.create(emitter -> {
            db.collection(CLIENTS_COLLECTION_NAME)
                    .document(client.getEmail())   // El ID de este documento será el mismo que el ID del cliente
                    .get()
                    .addOnFailureListener(exception -> emitter.onError(exception))
                    .addOnSuccessListener(documentSnapshot -> {
                        if (documentSnapshot.exists()) {
                            // El cliente existe, actualizar sus datos
                            db.collection(CLIENTS_COLLECTION_NAME)
                                    .document(client.getEmail())
                                    .set(client)
                                    .addOnFailureListener(emitter::onError)
                                    .addOnSuccessListener(result -> {
                                        emitter.onNext(true);
                                        emitter.onComplete();
                                    });
                        } else {
                            // El cliente no existe, no se puede actualizar
                            emitter.onError(new Throwable("Client does not exist"));
                        }
                    });
        });
    }

}
