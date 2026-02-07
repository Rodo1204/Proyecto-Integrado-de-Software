package edu.ub.pis2324.projecte.presentation.presentation.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import edu.ub.pis2324.projecte.R;
import edu.ub.pis2324.projecte.databinding.ActivityGestorReservaBinding;
import edu.ub.pis2324.projecte.databinding.ActivityWishListBinding;
import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import edu.ub.pis2324.projecte.presentation.domain.model.Hotel;
import edu.ub.pis2324.projecte.presentation.domain.model.Reserva;
import edu.ub.pis2324.projecte.presentation.domain.model.Reservable;
import edu.ub.pis2324.projecte.presentation.presentation.adapters.GestorReservasRecyclerViewAdapter;
import edu.ub.pis2324.projecte.presentation.presentation.adapters.WishListRecyclerViewAdapter;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.GestorReservasViewModel;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.WishListViewModel;

public class GestorReservaActivity extends AppCompatActivity {

    private static final String RECYCLER_VIEW_STATE = "recycler_view_state";

    /* Attributes */
    private Client client;
    private GestorReservasViewModel reservasViewModel;
    private GestorReservasRecyclerViewAdapter rvReservablesAdapter;
    private RecyclerView.LayoutManager rvLayoutManager;
    private Parcelable rvStateParcelable;
    private ActivityGestorReservaBinding binding;

    List<Reservable> reservableList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityGestorReservaBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        reservableList = new ArrayList<>();

        client = (Client) getIntent().getParcelableExtra("CLIENT_OBJECT");

        initWidgetListener();
        initRecyclerView();
        initViewModel();

        reservasViewModel.setFetchReservasClientUseCase(client.getEmail());
    }
    protected void onResume() {
        super.onResume();
        if (rvStateParcelable != null) {
            rvLayoutManager.onRestoreInstanceState(rvStateParcelable);
        }
    }

    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        rvStateParcelable = rvLayoutManager.onSaveInstanceState();
        outState.putParcelable(RECYCLER_VIEW_STATE, rvStateParcelable);
    }

    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        if (savedInstanceState != null) {
            rvStateParcelable = savedInstanceState.getParcelable(RECYCLER_VIEW_STATE);
        }
    }

    private void initWidgetListener(){
        binding.svGR.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                reservasViewModel.setFetchReservasClientUseCase(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String query) {
                if (!query.isEmpty()) return false;
                reservasViewModel.setFetchReservasClientUseCase(query);
                return false;
            }
        });
    }

    private void initRecyclerView() {
        rvLayoutManager = new LinearLayoutManager(this);
        binding.rvGR.setLayoutManager(rvLayoutManager);

        initRecyclerViewAdapter();
    }

    private void initRecyclerViewAdapter() {
        rvReservablesAdapter = new GestorReservasRecyclerViewAdapter(
                establishment -> startViewDetailsActivity(establishment)
        );
        binding.rvGR.setAdapter(rvReservablesAdapter);
    }

    private void initViewModel(){
        reservasViewModel = new ViewModelProvider(this).get(GestorReservasViewModel.class);
        initObservers();
    }

    private void initObservers() {
        reservasViewModel.getReservableState().observe(this, state ->{
            switch (state.getStatus()){
                case SUCCESS:
                    assert state.getData() != null;
                    showNoActivitatsAvailable(state.getData().isEmpty());
                    for (Reserva reserva : state.getData()) {
                        reservableList.add(reserva.getHotel());
                    }

                    rvReservablesAdapter.setReservableList(reservableList);
                    break;
                case ERROR:
                    showNoActivitatsAvailable(true);
                    break;
                default:
                    break;
            }
        });
    }

    private void showNoActivitatsAvailable(boolean mustShow) {
        binding.clNoGRAvailable.setVisibility(
                mustShow ? android.view.View.VISIBLE : android.view.View.GONE
        );
    }
    private void startViewDetailsActivity(Reservable establishment) {

        Intent intent = new Intent(this, ProfileActivity.class );
        intent.putExtra("CLIENT_EMAIL", client.getEmail());
        startActivity(intent);
        overridePendingTransition(0, 0);
        finish();

    }
}
