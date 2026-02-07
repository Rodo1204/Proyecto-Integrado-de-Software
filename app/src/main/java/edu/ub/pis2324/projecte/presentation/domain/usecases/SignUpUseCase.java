package edu.ub.pis2324.projecte.presentation.domain.usecases;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import edu.ub.pis2324.projecte.presentation.data.service.repositories.ClientRepository;
import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import edu.ub.pis2324.projecte.presentation.domain.model.Reservable;
import edu.ub.pis2324.projecte.presentation.domain.model.Seguretat;
import io.reactivex.rxjava3.core.Observable;

public class SignUpUseCase {
    /* Attributes */
    private ClientRepository clientRepository;

    /**
     * Creates a log-in use case.
     */
    public SignUpUseCase() {
        clientRepository = new ClientRepository();
    }


    /**
     * Executes the check client exists use case.
     * @param clientId
     * @return
     */
    private Observable<Boolean> executeCheck(String clientId) {
        return clientRepository.getById(clientId)
                // Si el client existeix, el repository retorna un client
                // que ignorem per retornar un booleà, que és el que volem
                // que retorni el cas d'ús
                .concatMap(ignored -> {
                    return Observable.just(true);
                })
                // Si tenim un error del repository per algún motiu
                .onErrorResumeNext(throwable -> {
                    // Pot ser controlat (que el client no existeixi)
                    if (throwable instanceof NoSuchElementException) {
                        return Observable.just(false); // Retornarem un false
                    } else { // Si no és controlat (error de la Firestore diferent de que el client no existeixi)
                        return Observable.error(throwable); // Retornem l'error que haviem rebut sense canviar-lo
                    }
                });
    }

    /**
     * Executes the sign-up use case.
     * @param username The username of the client.
     * @param password The password of the client.
     * @param passwordConfirmation The confirmation of the password of the client.
     */
    public Observable<Boolean> execute(
            String username,
            String password,
            String passwordConfirmation,
            String email
    ) {
        return checkUsernameNotEmpty(username)
                .concatMap(ignored -> checkEmailNotEmpty(email))
                .concatMap(ignored -> validateMail(email))
                .concatMap(ignored -> checkPasswordNotEmpty(password))
                .concatMap(ignored -> validatePassword(password))
                .concatMap(ignored -> checkpasswordConfirmationNotEmpty(passwordConfirmation))
                .concatMap(ignored -> executeCheck(email))
                .concatMap(clientExists -> {
                    if (clientExists) {
                        // El cliente ya existe, retornamos un error Observable
                        return Observable.error(new Throwable("Client already exists"));
                    } else {
                        // El cliente no existe, continuamos con la verificación del password y la creación del cliente
                        return checkPasswordIsCorrect(password, passwordConfirmation)
                                .concatMap(correct -> {
                                    if (correct) {
                                        // El password es correcto, creamos el nuevo cliente
                                        Client client = new Client(username, password, email, false);
                                        return clientRepository.add(client);
                                    } else {
                                        // El password no es correcto, retornamos un error Observable
                                        return Observable.error(new Throwable("Incorrect password"));
                                    }
                                });
                    }
                });
    }

    private Observable<Boolean> checkEmailNotEmpty(String id) {
        if (!id.isEmpty())
            return Observable.just(true);
        else
            return Observable.error(new Throwable("Email is empty"));
    }

    private Observable<Boolean> checkUsernameNotEmpty(String enteredUser) {
        if (!enteredUser.isEmpty())
            return Observable.just(true);
        else
            return Observable.error(new Throwable("Username is empty"));
    }

    private Observable<Boolean> checkPasswordNotEmpty(String enteredPassword) {
        if (!enteredPassword.isEmpty())
            return Observable.just(true);
        else
            return Observable.error(new Throwable("Password is empty"));
    }

    private Observable<Boolean> checkpasswordConfirmationNotEmpty(String enteredPasswordConfirmation) {
        if (!enteredPasswordConfirmation.isEmpty())
            return Observable.just(true);
        else
            return Observable.error(new Throwable("Password Confirmation is empty"));
    }

    private Observable<Boolean> validateMail(String email){
        if (Seguretat.isMail(email))
            return Observable.just(true);
        else
            return Observable.error(new Throwable("Correu en format incorrecte"));
    }

    private Observable<Boolean> validatePassword(String password){

        if (password.length() < 8) {
            return Observable.error(new Throwable("La contraseña debe tener al menos 8 caracteres.\n"));
        }
        if (!password.matches(".*[A-Z].*")) {
            return Observable.error(new Throwable("La contraseña debe contener al menos una letra mayúscula.\n"));
        }
        if (!password.matches(".*[a-z].*")) {
            return Observable.error(new Throwable("La contraseña debe contener al menos una letra minúscula.\n"));
        }
        if (!password.matches(".*[0-9].*")) {
            return Observable.error(new Throwable("La contraseña debe contener al menos un dígito.\n"));
        }
        return Observable.just(true);
    }

    private Observable<Boolean> checkPasswordIsCorrect(String password, String password2) {
        if (password.equals(password2))
            return Observable.just(true);
        else
            return Observable.error(new Throwable("Password is incorrect"));
    }


}
