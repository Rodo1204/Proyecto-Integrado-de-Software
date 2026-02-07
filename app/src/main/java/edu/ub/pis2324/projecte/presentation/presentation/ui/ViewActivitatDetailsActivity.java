package edu.ub.pis2324.projecte.presentation.presentation.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Toast;

import com.google.android.material.tabs.TabLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.units.qual.A;

import edu.ub.pis2324.projecte.R;
import edu.ub.pis2324.projecte.databinding.ActivityViewActivitatDetailsBinding;
import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import edu.ub.pis2324.projecte.presentation.domain.model.Hotel;
import edu.ub.pis2324.projecte.presentation.domain.model.RatingText;
import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import edu.ub.pis2324.projecte.presentation.domain.model.Reservable;
import edu.ub.pis2324.projecte.presentation.domain.usecases.OperationWishListUseCase;
import edu.ub.pis2324.projecte.presentation.presentation.adapters.ActivitatViewPagerAdapter;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.SignUpViewModel;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.ViewActivitatDetailsViewModel;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.ViewDetailsViewModel;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.ViewHotelDetailsViewModel;
import edu.ub.pis2324.projecte.presentation.presentation.viewmodel.WishListViewModel;


public class ViewActivitatDetailsActivity extends AppCompatActivity {

    private ActivityViewActivitatDetailsBinding binding;
    private RatingText ratingText;
    private Activitat activitat;
    private Client client;

    private ViewDetailsViewModel viewDetailsViewModel;

    private ViewActivitatDetailsViewModel viewActivitatDetailsViewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityViewActivitatDetailsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        activitat = getIntent().getParcelableExtra("ACTIVITAT");
        Log.d("DEBUG", "Type of establishment: " + activitat.getId());

        initWidgets(activitat);
        initViewPager();
        initTabLayout();
        initViewModel();

        viewActivitatDetailsViewModel = new ViewModelProvider(this).get(ViewActivitatDetailsViewModel.class);
        viewActivitatDetailsViewModel.setActivitat(activitat);

    }

    private void initViewPager(){
        binding.vpActivitat.setAdapter(new ActivitatViewPagerAdapter(getSupportFragmentManager(), getLifecycle()));
        binding.vpActivitat.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                binding.tlActivitat.selectTab(binding.tlActivitat.getTabAt(position));
            }
        });
        binding.imageActivitatRatingVA.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                if (isChecked) {
                    check(activitat);
                }
            }
        });
    }

    private void initWidgets(Activitat activitat){
        binding.tvActivitatName.setText(activitat.getName());
        binding.tvActivitatUbication.setText(activitat.getAdreca().getShortAddress());
        binding.tvActivitatRating.setText(String.valueOf(activitat.getEstrelles()));
        ratingText = RatingText.values()[(int)activitat.getEstrelles() - 1];
        binding.tvActivitatRatingText.setText(ratingText.getText());
        Picasso.get().load(activitat.getPhotoUrl()).into(binding.ivActivitatImageViewA);
    }

    private void initTabLayout(){
        binding.tlActivitat.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {

            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                binding.vpActivitat.setCurrentItem(tab.getPosition());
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
                    binding.imageActivitatRatingVA.setEnabled(false);
                    break;
                case SUCCESS:
                    addToCart(activitat);
                    Toast.makeText(getApplicationContext(), "Item added to Wishlist", Toast.LENGTH_SHORT).show();
                    finish(); // Finalizar la actividad actual (SignUpActivity) para volver a la actividad de log-in
                    break;
                case ERROR:
                    String errorMessage = viewDetailState.getError().getMessage();
                    Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show();
                    binding.imageActivitatRatingVA.setEnabled(true);
                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + viewDetailState.getStatus());
            }
        });
        viewDetailsViewModel.getClientState().observe(this, clientState->{
            switch (clientState.getStatus()) {
                case LOADING:
                    binding.imageActivitatRatingVA.setEnabled(false);
                    break;
                case SUCCESS:
                    binding.imageActivitatRatingVA.setEnabled(true);
                    client = clientState.getData();
                    break;
                case ERROR:
                    String errorMessage = clientState.getError().getMessage();
                    Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show();
                    binding.imageActivitatRatingVA.setEnabled(false);
                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + clientState.getStatus());
            }
        });
    }

    private void check(Activitat reservable){
        //Reservable reservable1 = (Reservable) reservable;
        viewDetailsViewModel.check(reservable, client.getEmail());
    }

    private void addToCart(Activitat reservable) {
        //Reservable reservable1 = (Reservable) reservable;
        viewDetailsViewModel.addToCart(reservable, client.getEmail());
    }

}

