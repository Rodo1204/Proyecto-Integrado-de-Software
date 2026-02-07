package edu.ub.pis2324.projecte.presentation.presentation.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Toast;

import com.google.android.material.tabs.TabLayout;
import com.squareup.picasso.Picasso;

import edu.ub.pis2324.projecte.R;
import edu.ub.pis2324.projecte.databinding.ActivityViewRestaurantDetailsBinding;
import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import edu.ub.pis2324.projecte.presentation.domain.model.Hotel;
import edu.ub.pis2324.projecte.presentation.domain.model.RatingText;
import edu.ub.pis2324.projecte.presentation.domain.model.Reservable;
import edu.ub.pis2324.projecte.presentation.domain.model.Restaurant;
import edu.ub.pis2324.projecte.presentation.presentation.adapters.RestaurantViewPagerAdapter;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.ViewDetailsViewModel;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.ViewRestaurantDetailsViewModel;


public class ViewRestaurantDetailsActivity extends AppCompatActivity {

    private ActivityViewRestaurantDetailsBinding binding;

    private ViewDetailsViewModel viewDetailsViewModel;
    private ViewRestaurantDetailsViewModel viewModel;
    private RatingText ratingText;

    private Client client;
    private Restaurant restaurant;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityViewRestaurantDetailsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        restaurant = (Restaurant) getIntent().getParcelableExtra("RESTAURANT");

        assert restaurant != null;
        initWidgets(restaurant);
        initViewPager();
        initTabLayout();
        initViewModel();

        viewModel = new ViewModelProvider(this).get(ViewRestaurantDetailsViewModel.class);
        viewModel.setRestaurant(restaurant);
    }

    private void initViewPager(){
        binding.vpRestaurant.setAdapter(new RestaurantViewPagerAdapter(getSupportFragmentManager(), getLifecycle()));
        binding.vpRestaurant.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                binding.tlRestaurant.selectTab(binding.tlRestaurant.getTabAt(position));
            }
        });

        binding.imageRestaurantRatingVA.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                if (isChecked) {
                    check(restaurant);
                }
            }
        });
    }

    private void initWidgets(Restaurant restaurant){
        binding.tvRestaurantName.setText(restaurant.getName());
        binding.tvRestaurantUbication.setText(restaurant.getAdreca().getShortAddress());
        binding.tvRestaurantRating.setText(String.valueOf(restaurant.getEstrelles()));
        ratingText = RatingText.values()[(int)restaurant.getEstrelles() - 1];
        binding.tvRestaurantRatingText.setText(ratingText.getText());
        Picasso.get().load(restaurant.getPhotoUrl()).into(binding.ivRestaurantImageViewR);
    }
    private void initTabLayout(){
        binding.tlRestaurant.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {

            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                binding.vpRestaurant.setCurrentItem(tab.getPosition());
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });
    }

    private void initViewModel() {
        /* Init viewmodel */
        viewDetailsViewModel = new ViewModelProvider(
                this
        ).get(ViewDetailsViewModel.class);

        initObservers();
    }

    private void initObservers(){
        viewDetailsViewModel.getViewDetailState().observe(this, viewDetailState->{
            switch (viewDetailState.getStatus()) {
                case LOADING:
                    binding.imageRestaurantRatingVA.setEnabled(false);
                    break;
                case SUCCESS:
                    addToCart(restaurant);
                    Toast.makeText(getApplicationContext(), "Item added to Wishlist", Toast.LENGTH_SHORT).show();
                    finish(); // Finalizar la actividad actual (SignUpActivity) para volver a la actividad de log-in
                    break;
                case ERROR:
                    String errorMessage = viewDetailState.getError().getMessage();
                    Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show();
                    binding.imageRestaurantRatingVA.setEnabled(true);
                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + viewDetailState.getStatus());
            }
        });
        viewDetailsViewModel.getClientState().observe(this, clientState->{
            switch (clientState.getStatus()) {
                case LOADING:
                    binding.imageRestaurantRatingVA.setEnabled(false);
                    break;
                case SUCCESS:
                    binding.imageRestaurantRatingVA.setEnabled(true);
                    client = clientState.getData();
                    break;
                case ERROR:
                    String errorMessage = clientState.getError().getMessage();
                    Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show();
                    binding.imageRestaurantRatingVA.setEnabled(false);
                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + clientState.getStatus());
            }
        });
    }

    private void check(Restaurant restaurant){
        //Reservable reservable1 = (Reservable) restaurant;
        viewDetailsViewModel.check(restaurant, client.getEmail());
    }

    private void addToCart(Restaurant restaurant) {
        //Reservable reservable1 = (Reservable) restaurant;
        viewDetailsViewModel.addToCart(restaurant, client.getEmail());
    }
}