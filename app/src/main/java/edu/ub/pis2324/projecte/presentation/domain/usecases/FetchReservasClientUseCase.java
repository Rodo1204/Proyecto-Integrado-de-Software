package edu.ub.pis2324.projecte.presentation.domain.usecases;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

import edu.ub.pis2324.projecte.presentation.data.service.repositories.ClientRepository;
import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import edu.ub.pis2324.projecte.presentation.domain.model.Reserva;
import edu.ub.pis2324.projecte.presentation.domain.model.Reservable;
import io.reactivex.rxjava3.core.Observable;

public class FetchReservasClientUseCase {

    private ClientRepository clientRepository;

    public FetchReservasClientUseCase() {
        clientRepository = new ClientRepository();
    }

    public Observable<Client> executeFetch(String clientId) {
        return clientRepository.getById(clientId)
                .onErrorResumeNext(throwable -> {
                    if (throwable instanceof NoSuchElementException)
                        return Observable.error(new Throwable("Client does not exist"));
                    else
                        return Observable.error(throwable);
                });
    }

    public Observable<List<Reserva>> execute(String clientId){
        return executeFetch(clientId)
                .concatMap(client -> {
                    List<Reserva> reservations = client.getReservations();

                    return Observable.just(reservations);
                });
    }

    public Observable<Boolean> update(String clientId){
        return executeFetch(clientId)
                .concatMap(fetchedClient ->{
                    if (fetchedClient != null){
                        // Guardar el cliente modificado en el repositorio
                        return clientRepository.update(fetchedClient);
                    }
                    return Observable.just(false);
                });
    }
}
