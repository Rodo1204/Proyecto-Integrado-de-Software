package edu.ub.pis2324.projecte.presentation.domain.usecases;

import java.util.NoSuchElementException;

import edu.ub.pis2324.projecte.presentation.data.service.repositories.ClientRepository;
import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import io.reactivex.rxjava3.core.Observable;

public class ChangePasswordClientUseCase {

    private ClientRepository clientRepository;

    /**
     * Constructor
     */
    public ChangePasswordClientUseCase() {
        clientRepository = new ClientRepository();
    }


    /**
     * Executes the fetch client use case.
     * @param clientId
     * @return
     */
    private Observable<Client> execute(String clientId) {
        return clientRepository.getById(clientId)
                .onErrorResumeNext(throwable -> {
                    if (throwable instanceof NoSuchElementException)
                        return Observable.error(new Throwable("Client does not exist"));
                    else
                        return Observable.error(throwable);
                });
    }


    public Observable<Boolean> modifyPassword(String email, String newPassword){
        return execute(email)
                .concatMap(fetchedClient ->{
                    if (fetchedClient != null){
                        fetchedClient.setPassword(newPassword);
                        // Guardar el cliente modificado en el repositorio
                        return clientRepository.update(fetchedClient);
                    }
                    return Observable.just(false);
                });
    }


}
