package edu.ub.pis2324.projecte.presentation.presentation.viewmodel;

import androidx.lifecycle.ViewModel;

import java.util.ArrayList;
import java.util.List;

import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import edu.ub.pis2324.projecte.presentation.domain.usecases.OperationActivityUseCase;
import edu.ub.pis2324.projecte.presentation.domain.usecases.FetchActivitatsCatalogUseCase;
import edu.ub.pis2324.projecte.presentation.domain.usecases.FetchActvitatsByNameUseCase;
import edu.ub.pis2324.projecte.presentation.utils.livedata.StateLiveData;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class ActivitatViewModel extends ViewModel {

    private final List<Activitat> activitats;
    private final FetchActivitatsCatalogUseCase fetchActivitatsCatalogUseCase;
    private final FetchActvitatsByNameUseCase fetchActivitatsByNameUseCase;
    private final OperationActivityUseCase operationActivityUseCase;
    private final StateLiveData<List<Activitat>> activitatsState;
    private final CompositeDisposable compositeDisposable;

    /* Constructor */
    public ActivitatViewModel() {
        super();
        activitats = new ArrayList<Activitat>();
        fetchActivitatsCatalogUseCase = new FetchActivitatsCatalogUseCase();
        fetchActivitatsByNameUseCase = new FetchActvitatsByNameUseCase();
        operationActivityUseCase = new OperationActivityUseCase();
        activitatsState = new StateLiveData<List<Activitat>>();
        compositeDisposable = new CompositeDisposable();
    }

    /**
     * Parent class (ViewModel's) lifecycle-related method
     * that is invoked when the activity is purposedly destroyed.
     */
    @Override
    public void onCleared() {
        compositeDisposable.dispose();
    }

    public List<Activitat> getActivitats(){return activitats;}

    /**
     * Returns the state of the hotels being fetched
     * @return the state of the hotels being fetched
     */
    public StateLiveData<List<Activitat>> getActivitatsState() {
        return activitatsState;
    }

    public void fetchActivitatsCatalog() {
        activitatsState.postLoading();

        Disposable d = fetchActivitatsCatalogUseCase.execute()
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        gottenActivitats -> {
                            activitats.clear();
                            activitats.addAll(gottenActivitats);
                            activitatsState.postSuccess(activitats);
                        },
                        throwable -> {
                            activitatsState.postError(new Throwable("Couldn't fetch activities catalog."));
                        }
                );
        compositeDisposable.add(d);
    }

    public void fetchActivitatsByName(String name) {
        activitatsState.postLoading();

        Disposable d = fetchActivitatsByNameUseCase.execute(name)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        gottenActivitats -> {
                            activitats.clear();
                            activitats.addAll(gottenActivitats);
                            activitatsState.postSuccess(activitats);
                        },
                        throwable -> {
                            activitatsState.postError(new Throwable("Couldn't fetch activities catalog."));
                        }
                );
        compositeDisposable.add(d);
    }

    public void borrarActivitatBaseDedades(String actvitatID){

        Disposable d = operationActivityUseCase.executeBorrar(actvitatID)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        gottenActivitats -> {
                        },
                        throwable -> {
                        }
                );
        compositeDisposable.add(d);
    }

    public void afegirActivitatBaseDedades(Activitat activitat){

        Disposable d = operationActivityUseCase.executeAfegir(activitat)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(
                        gottenActivitats -> {
                        },
                        throwable -> {
                        }
                );
        compositeDisposable.add(d);
    }
}
