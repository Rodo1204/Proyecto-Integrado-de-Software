package edu.ub.pis2324.projecte.presentation.presentation.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.Map;

import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import edu.ub.pis2324.projecte.presentation.domain.model.Hotel;
import edu.ub.pis2324.projecte.presentation.domain.model.Reserva;
import edu.ub.pis2324.projecte.presentation.domain.usecases.AddReservaClientUseCase;
import edu.ub.pis2324.projecte.presentation.utils.livedata.StateLiveData;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class ViewHotelDetailsViewModel extends ViewModel {
    private final StateLiveData<Hotel> hotel;
    private final StateLiveData<Client> clientState;
    private final MutableLiveData<Integer> quantity;

    private AddReservaClientUseCase addReservaClientUseCase;
    private final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public ViewHotelDetailsViewModel() {
        quantity = new MutableLiveData<>(1);
        hotel = new StateLiveData<>();
        clientState = new StateLiveData<>();
        addReservaClientUseCase = new AddReservaClientUseCase();
    }

    public StateLiveData<Hotel> getHotel() {
        return hotel;
    }

    public LiveData<Integer> getQuantity() {
        return quantity;
    }

    /**
     * Increments the quantity of the product
     */
    public void incrementQuantity() {
        Integer value = this.quantity.getValue();
        if (value != null) {
            quantity.postValue(value + 1);  // Update the LiveData
        }
    }

    /**
     * Decrements the quantity of the product
     */
    public void decrementQuantity() {
        Integer value = this.quantity.getValue();
        if (value != null && value > 1) {
            quantity.postValue(value - 1);  // Update the LiveData
        }
    }

    public void setHotel(Hotel hotel) {
        this.hotel.postSuccess(hotel);
    }

    public void addReserva(String email, Reserva reserva) {
        clientState.postLoading();

        Disposable d = addReservaClientUseCase.addReserva(email, reserva)
                .subscribeOn(Schedulers.io()) // Ejecuta la operación en un hilo de fondo
                .observeOn(AndroidSchedulers.mainThread()) // Observa el resultado en el hilo principal
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        result -> {
                            if (result) {
                                clientState.postSuccess(null);
                            } else {
                                clientState.postError(null);
                            }
                        }
                );
        compositeDisposable.add(d);
    }

    public StateLiveData<Client> getClientState() {
        return clientState;
    }
    @Override
    public void onCleared() {
        compositeDisposable.dispose();
    }

}
