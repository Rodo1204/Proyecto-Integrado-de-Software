package edu.ub.pis2324.projecte.presentation.presentation.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;

import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Toast;

import com.google.android.material.tabs.TabLayout;
import com.squareup.picasso.Picasso;

import edu.ub.pis2324.projecte.R;
import edu.ub.pis2324.projecte.databinding.ActivityViewHotelDetailsBinding;
import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import edu.ub.pis2324.projecte.presentation.domain.model.Hotel;
import edu.ub.pis2324.projecte.presentation.domain.model.RatingText;
import edu.ub.pis2324.projecte.presentation.domain.model.Reservable;
import edu.ub.pis2324.projecte.presentation.presentation.adapters.HotelViewPagerAdapter;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.ViewDetailsViewModel;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.ViewHotelDetailsViewModel;

public class ViewHotelDetailsActivity extends AppCompatActivity {

    private ActivityViewHotelDetailsBinding binding;
    private RatingText ratingText;
    private ViewHotelDetailsViewModel viewModel;

    private Hotel hotel;

    private Client client;
    private ViewDetailsViewModel viewDetailsViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityViewHotelDetailsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        hotel = (Hotel) getIntent().getParcelableExtra("HOTEL");

        assert hotel != null;
        initViewPager();
        initTabLayout();
        initWidgets(hotel);
        initViewModel();

        viewModel = new ViewModelProvider(this).get(ViewHotelDetailsViewModel.class);
        viewModel.setHotel(hotel);
    }

    private void initWidgets(Hotel hotel){
        binding.tvHotelName.setText(hotel.getName());
        binding.tvHotelUbication.setText(hotel.getAdreca().getShortAddress());
        binding.tvHotelRating.setText(String.valueOf(hotel.getEstrelles()));
        ratingText = RatingText.values()[(int)hotel.getEstrelles() - 1];
        binding.tvHotelRatingText.setText(ratingText.getText());
        Picasso.get().load(hotel.getPhotoUrl()).into(binding.ivHotelImageView);
    }

    private void initViewPager(){
        binding.vpHotel.setAdapter(new HotelViewPagerAdapter(getSupportFragmentManager(), getLifecycle()));
        binding.vpHotel.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                binding.tlHotel.selectTab(binding.tlHotel.getTabAt(position));
            }
        });

        binding.imageHotelRatingVA.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                if (isChecked) {
                    check(hotel);
                }
            }
        });
    }
    private void initTabLayout(){
        binding.tlHotel.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {

            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                binding.vpHotel.setCurrentItem(tab.getPosition());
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
                    binding.imageHotelRatingVA.setEnabled(false);
                    break;
                case SUCCESS:
                    addToCart(hotel);
                    Toast.makeText(getApplicationContext(), "Item added to Wishlist", Toast.LENGTH_SHORT).show();
                    finish(); // Finalizar la actividad actual (SignUpActivity) para volver a la actividad de log-in
                    break;
                case ERROR:
                    String errorMessage = viewDetailState.getError().getMessage();
                    Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show();
                    binding.imageHotelRatingVA.setEnabled(true);
                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + viewDetailState.getStatus());
            }
        });
        viewDetailsViewModel.getClientState().observe(this, clientState->{
            switch (clientState.getStatus()) {
                case LOADING:
                    binding.imageHotelRatingVA.setEnabled(false);
                    break;
                case SUCCESS:
                    binding.imageHotelRatingVA.setEnabled(true);
                    client = clientState.getData();
                    break;
                case ERROR:
                    String errorMessage = clientState.getError().getMessage();
                    Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show();
                    binding.imageHotelRatingVA.setEnabled(false);
                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + clientState.getStatus());
            }
        });
    }


    private void check(Hotel hotel){
        //Reservable reservable1 = (Reservable) hotel;
        viewDetailsViewModel.check(hotel, client.getEmail());
    }

    private void addToCart(Hotel hotel) {
        //Reservable reservable1 = (Reservable) hotel;
        viewDetailsViewModel.addToCart(hotel, client.getEmail());
    }
}