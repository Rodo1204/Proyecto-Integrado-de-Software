package edu.ub.pis2324.projecte.presentation.domain.usecases;

import java.util.List;

import edu.ub.pis2324.projecte.presentation.data.service.repositories.ActivitatRepository;
import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import io.reactivex.rxjava3.core.Observable;

public class FetchActivitatsCatalogUseCase {

    private ActivitatRepository activitatRepository;

    /**
     * Constructor
     */
    public FetchActivitatsCatalogUseCase() {
        activitatRepository = new ActivitatRepository();
    }

    /**
     * Executes the fetch activities catalog use case.
     * @return
     */
    public Observable<List<Activitat>> execute() {
        return activitatRepository.getAll();
    }
}
