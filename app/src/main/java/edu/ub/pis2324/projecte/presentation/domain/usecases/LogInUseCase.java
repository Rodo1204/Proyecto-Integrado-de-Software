package edu.ub.pis2324.projecte.presentation.domain.usecases;

import java.util.NoSuchElementException;

import edu.ub.pis2324.projecte.presentation.data.service.repositories.ClientRepository;
import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import io.reactivex.rxjava3.core.Observable;

public class LogInUseCase {

    private ClientRepository clientRepository;

    /**
     * Constructor
     */
    public LogInUseCase() {
        clientRepository = new ClientRepository();
    }

    /**
     * Executes the fetch client use case.
     * @param clientId
     * @return
     */
    private Observable<Client> executeFetch(String clientId) {
        return clientRepository.getById(clientId)
                .onErrorResumeNext(throwable -> {
                    if (throwable instanceof NoSuchElementException)
                        return Observable.error(new Throwable("Client does not exist"));
                    else
                        return Observable.error(throwable);
                });
    }


    /**
     * Executes the log-in use case.
     * @param email
     * @param enteredPassword
     * @return
     */
    public Observable<Client> execute(String email, String enteredPassword) {
        return checkEmailNotEmpty(email)
                .concatMap(ignored -> {
                    return checkPasswordNotEmpty(enteredPassword);
                })
                .concatMap(ignored -> {
                    return executeFetch(email);
                })
                .concatMap(fetchedClient -> {
                    return checkPasswordIsCorrect(fetchedClient, enteredPassword)
                            .concatMap(ignored -> {
                                return Observable.just(fetchedClient);
                            });
                });
    }

    private Observable<Boolean> checkEmailNotEmpty(String id) {
        if (!id.isEmpty())
            return Observable.just(true);
        else
            return Observable.error(new Throwable("Email is empty"));
    }

    private Observable<Boolean> checkPasswordNotEmpty(String enteredPassword) {
        if (!enteredPassword.isEmpty())
            return Observable.just(true);
        else
            return Observable.error(new Throwable("Password is empty"));
    }

    private Observable<Boolean> checkPasswordIsCorrect(Client client, String enteredPassword
    ) {
        if (enteredPassword.equals(client.getPassword()))
            return Observable.just(true);
        else
            return Observable.error(new Throwable("Password is incorrect"));
    }
}
