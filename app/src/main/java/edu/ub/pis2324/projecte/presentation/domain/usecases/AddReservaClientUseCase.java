package edu.ub.pis2324.projecte.presentation.domain.usecases;

import java.util.Map;
import java.util.NoSuchElementException;

import edu.ub.pis2324.projecte.presentation.data.service.repositories.ClientRepository;
import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import edu.ub.pis2324.projecte.presentation.domain.model.Reserva;
import io.reactivex.rxjava3.core.Observable;

public class AddReservaClientUseCase {
    private ClientRepository clientRepository;

    public AddReservaClientUseCase() {
        clientRepository = new ClientRepository();
    }

    private Observable<Client> execute(String clientId) {
        return clientRepository.getById(clientId)
                .onErrorResumeNext(throwable -> {
                    if (throwable instanceof NoSuchElementException)
                        return Observable.error(new Throwable("Client does not exist"));
                    else
                        return Observable.error(throwable);
                });
    }

    public Observable<Boolean> addReserva(String email, Reserva reserva){
        return execute(email)
                .concatMap(fetchedClient ->{
                    if (fetchedClient != null){
                        fetchedClient.addReservation(reserva);
                        // Guardar el cliente modificado en el repositorio
                        return clientRepository.update(fetchedClient);
                    }
                    return Observable.just(false);
                });

    }
}
