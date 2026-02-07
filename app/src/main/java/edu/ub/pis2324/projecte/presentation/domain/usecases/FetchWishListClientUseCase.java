package edu.ub.pis2324.projecte.presentation.domain.usecases;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import edu.ub.pis2324.projecte.presentation.data.service.repositories.ClientRepository;
import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import edu.ub.pis2324.projecte.presentation.domain.model.Reservable;
import io.reactivex.rxjava3.core.Observable;

public class FetchWishListClientUseCase {


    private ClientRepository clientRepository;

    /**
     * Constructor
     */
    public FetchWishListClientUseCase() {
        clientRepository = new ClientRepository();
    }

    /**
     * Executes the fetch client use case.
     * @param clientId
     * @return
     */
    public Observable<Client> executeFetch(String clientId) {
        return clientRepository.getById(clientId)
                .onErrorResumeNext(throwable -> {
                    if (throwable instanceof NoSuchElementException)
                        return Observable.error(new Throwable("Client does not exist"));
                    else
                        return Observable.error(throwable);
                });
    }

    public Observable<List<Reservable>> execute(String clientId){
        return executeFetch(clientId)
                .concatMap(client -> {
                    Map<String, Reservable> map = client.getWishlist();
                    List<Reservable> reservableList = new ArrayList<>();

                    for (Map.Entry<String, Reservable> entry : map.entrySet()) {
                        // Obtén el valor (Reservable) de cada entrada y agrégalo a la lista
                        Reservable reservable = entry.getValue();
                        reservableList.add(reservable);
                    }

                    return Observable.just(reservableList);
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
