package edu.ub.pis2324.projecte.presentation.domain.usecases;

import edu.ub.pis2324.projecte.presentation.data.service.repositories.ActivitatRepository;
import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import io.reactivex.rxjava3.core.Observable;

public class OperationActivityUseCase {

    private ActivitatRepository activitatRepository;

    /**
     * Constructor
     */
    public OperationActivityUseCase() {
        activitatRepository = new ActivitatRepository();
    }

    /**
     * Executes the fetch activities catalog use case.
     * @return
     */
    public Observable<Void> executeBorrar(String actvitatID) {
         return activitatRepository.deleteById(actvitatID);
    }

    public Observable<Void> executeAfegir(Activitat activitat) {
        return activitatRepository.addActivitat(activitat);
    }
}
