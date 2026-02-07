package edu.ub.pis2324.projecte.presentation.domain.usecases;

import java.util.List;

import edu.ub.pis2324.projecte.presentation.data.service.repositories.HotelRepository;
import edu.ub.pis2324.projecte.presentation.domain.model.Hotel;
import io.reactivex.rxjava3.core.Observable;

public class FetchHotelsCatalogUseCase {
    /* Attributes */
    private HotelRepository hotelRepository;

    /**
     * Constructor
     */
    public FetchHotelsCatalogUseCase() {
        hotelRepository = new HotelRepository();
    }

    /**
     * Executes the fetch hotels catalog use case.
     * @return
     */
    public Observable<List<Hotel>> execute() {
        return hotelRepository.getAll();
    }
}
