package edu.ub.pis2324.projecte.presentation.presentation.viewmodel;

import androidx.lifecycle.ViewModel;

import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import edu.ub.pis2324.projecte.presentation.utils.livedata.StateLiveData;

public class ViewActivitatDetailsViewModel extends ViewModel {
    private final StateLiveData<Activitat> activitat;

    public ViewActivitatDetailsViewModel() {
        activitat = new StateLiveData<>();
    }

    public StateLiveData<Activitat> getActivitat() {
        return activitat;
    }

    public void setActivitat(Activitat activitat) {
        this.activitat.postSuccess(activitat);
    }


}
