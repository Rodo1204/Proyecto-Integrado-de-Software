package edu.ub.pis2324.projecte.presentation.domain.usecases;

import java.util.List;

import edu.ub.pis2324.projecte.presentation.data.service.repositories.ActivitatRepository;
import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import io.reactivex.rxjava3.core.Observable;

public class FetchActvitatsByNameUseCase {

    private ActivitatRepository activitatRepository;

    /**
     * Constructor
     */
    public FetchActvitatsByNameUseCase() {
        activitatRepository = new ActivitatRepository();
    }

    public Observable<List<Activitat>> execute(String name) {
        return activitatRepository.getByName(name);
    }
}
