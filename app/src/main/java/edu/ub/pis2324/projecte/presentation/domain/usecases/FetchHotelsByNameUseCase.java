package edu.ub.pis2324.projecte.presentation.domain.usecases;

import java.util.List;

import edu.ub.pis2324.projecte.presentation.data.service.repositories.HotelRepository;
import edu.ub.pis2324.projecte.presentation.domain.model.Hotel;
import io.reactivex.rxjava3.core.Observable;

public class FetchHotelsByNameUseCase {
    /* Attributes */
    private HotelRepository hotelRepository;

    /**
     * Constructor
     */
    public FetchHotelsByNameUseCase() {
        hotelRepository = new HotelRepository();
    }

    public Observable<List<Hotel>> execute(String name) {
        return hotelRepository.getByName(name);
    }
}
