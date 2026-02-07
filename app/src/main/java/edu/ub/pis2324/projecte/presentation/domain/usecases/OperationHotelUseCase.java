package edu.ub.pis2324.projecte.presentation.domain.usecases;

import edu.ub.pis2324.projecte.presentation.data.service.repositories.ActivitatRepository;
import edu.ub.pis2324.projecte.presentation.data.service.repositories.HotelRepository;
import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import edu.ub.pis2324.projecte.presentation.domain.model.Hotel;
import io.reactivex.rxjava3.core.Observable;

public class OperationHotelUseCase {

    private HotelRepository hotelRepository;

    /**
     * Constructor
     */
    public OperationHotelUseCase() {
        hotelRepository = new HotelRepository();
    }

    /**
     * Executes the fetch activities catalog use case.
     * @return
     */
    public Observable<Void> executeBorrar(String hotelID) {
        return hotelRepository.deleteById(hotelID);
    }

    public Observable<Void> executeAfegir(Hotel hotel) {
        return hotelRepository.addHotel(hotel);
    }
}
