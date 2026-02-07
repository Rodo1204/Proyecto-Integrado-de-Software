package edu.ub.pis2324.projecte.presentation.presentation.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.util.Log;
import android.view.MenuItem;
import android.widget.Toast;


import edu.ub.pis2324.projecte.databinding.ActivityWishListBinding;
import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import edu.ub.pis2324.projecte.presentation.domain.model.Hotel;
import edu.ub.pis2324.projecte.presentation.domain.model.Reservable;
import edu.ub.pis2324.projecte.presentation.domain.model.Restaurant;
import edu.ub.pis2324.projecte.presentation.presentation.adapters.WishListRecyclerViewAdapter;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.ViewDetailsViewModel;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.WishListViewModel;

public class WishList extends AppCompatActivity {

    private static final String RECYCLER_VIEW_STATE = "recycler_view_state";

    /* Attributes */
    private String clientId;
    private WishListViewModel wishListViewModel;
    private WishListRecyclerViewAdapter rvWishListAdapter;
    private RecyclerView.LayoutManager rvLayoutManager;
    private Parcelable rvStateParcelable;
    private ActivityWishListBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityWishListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        clientId = getIntent().getStringExtra("CLIENT_EMAIL");

        initWidgetListener();
        initRecyclerView();
        initViewModel();

        wishListViewModel.setFetchWishListClientUseCase(clientId);

        binding.fabDeleteW.setOnClickListener(v -> {
            if (rvWishListAdapter.getSelectedPosition() != RecyclerView.NO_POSITION) {
                int selectedPosition = rvWishListAdapter.getSelectedPosition();
                wishListViewModel.removeFromWishList(rvWishListAdapter.getWishList().get(selectedPosition), clientId);
                rvWishListAdapter.notifyItemRemoved(selectedPosition);
                rvWishListAdapter.clearSelectedPosition();
            } else {
                Toast.makeText(this, "No item selected", Toast.LENGTH_SHORT).show();
            }
        });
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
        binding.svWishList.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                wishListViewModel.setFetchWishListClientUseCase(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String query) {
                if (!query.isEmpty()) return false;
                wishListViewModel.setFetchWishListClientUseCase(query);
                return false;
            }
        });
    }

    private void initRecyclerView() {
        rvLayoutManager = new LinearLayoutManager(this);
        binding.rvWishList.setLayoutManager(rvLayoutManager);

        initRecyclerViewAdapter();
    }

    private void initRecyclerViewAdapter() {
        rvWishListAdapter = new WishListRecyclerViewAdapter(
                establishment -> {
                    wishListViewModel.setSelectedPosition(rvWishListAdapter.getSelectedPosition());
                    showNoActivitatsAvailable(false);
                }
        );
        binding.rvWishList.setAdapter(rvWishListAdapter);
    }

    private void initViewModel(){
        wishListViewModel = new ViewModelProvider(this).get(WishListViewModel.class);
        initObservers();
    }

    private void initObservers() {
        wishListViewModel.getWishlistState().observe(this, state ->{
            switch (state.getStatus()){
                case SUCCESS:
                    assert state.getData() != null;
                    showNoActivitatsAvailable(state.getData().isEmpty());
                    rvWishListAdapter.setWishList(state.getData());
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
        binding.clNoWishListAvailable.setVisibility(
                mustShow ? android.view.View.VISIBLE : android.view.View.GONE
        );
    }
    private void startViewDetailsActivity(Reservable establishment) {

        Intent intent = new Intent(this, ProfileActivity.class );
        intent.putExtra("CLIENT_EMAIL", clientId);
        startActivity(intent);
        overridePendingTransition(0, 0);
        finish();

    }
}