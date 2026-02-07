package edu.ub.pis2324.projecte.presentation.domain.usecases;

import edu.ub.pis2324.projecte.presentation.data.service.repositories.ClientRepository;
import edu.ub.pis2324.projecte.presentation.domain.model.Reservable;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.annotations.NonNull;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class OperationWishListUseCase {

    private ClientRepository clientRepository;

    /**
     * Constructor
     */
    public OperationWishListUseCase() {
        clientRepository = new ClientRepository();
    }

    public void addToCart(Reservable reservable, String clientId) {
        clientRepository.getById(clientId)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(client -> {
                    client.add(reservable);
                    clientRepository.update(client)
                            .subscribeOn(Schedulers.io())
                            .observeOn(AndroidSchedulers.mainThread())
                            .subscribe(success -> {
                                if (success) {

                                }
                            }, throwable -> {

                            });
                }, throwable -> {

                });
    }


    public void removeFromWishlist(Reservable reservable, String clientId) {

        clientRepository.getById(clientId)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(client -> {
                    client.remove(reservable);
                    clientRepository.update(client)
                            .subscribeOn(Schedulers.io())
                            .observeOn(AndroidSchedulers.mainThread())
                            .subscribe(success -> {
                                if (success) {

                                }
                            }, throwable -> {

                            });
                }, throwable -> {

                });
    }

    public Observable<Boolean> containsObject(Reservable reservable,String clientId) {
        return clientRepository.getById(clientId)
                .concatMap(client -> {
                    return Observable.just(client.containsObject(reservable));
                });

    }
}
