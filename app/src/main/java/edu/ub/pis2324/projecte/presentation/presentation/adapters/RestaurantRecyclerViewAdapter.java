package edu.ub.pis2324.projecte.presentation.presentation.adapters;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.List;

import edu.ub.pis2324.projecte.R;
import edu.ub.pis2324.projecte.presentation.domain.model.Restaurant;

public class RestaurantRecyclerViewAdapter extends RecyclerView.Adapter<RestaurantRecyclerViewAdapter.RestaurantViewHolder> {
    /* Attributes */
    private List<Restaurant> restaurantList;
    private final OnRestaurantClickListener onRestaurantClickListener;

    /**
     * Interface to callback the activity when a restaurant is clicked.
     */
    public interface OnRestaurantClickListener {
        void onRestaurantClick(Restaurant restaurant);
    }

    /**
     * Constructor
     * @param onRestaurantClickListener: Listener to callback the activity.
     */
    public RestaurantRecyclerViewAdapter(
        OnRestaurantClickListener onRestaurantClickListener
    ) {
        super();
        this.onRestaurantClickListener = onRestaurantClickListener;
    }

    /**
     * Set the reference to the data displayed in the recycler view.
     * @param restaurantList: The list of restaurants to be displayed.
     */
    @SuppressLint("NotifyDataSetChanged")
    public void setRestaurantList(List<Restaurant> restaurantList) {
        this.restaurantList = restaurantList;
        notifyDataSetChanged();
    }

    /**
     * Create a new view holder for the restaurant list.
     * @param parent: The parent view group.
     * @param viewType: The view type.
     * @return The view holder.
     */
    @NonNull
    @Override
    public RestaurantRecyclerViewAdapter.RestaurantViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater
                .from(parent.getContext())
                .inflate(R.layout.item_rv_restaurant, parent, false);

        return new RestaurantViewHolder(view,
                position -> onRestaurantClickListener.onRestaurantClick(restaurantList.get(position))
        );
        // Cada item creas un viewholder, y cada viewholder tiene un itemlayout.
        // cada viewholder también tiene una posicion.
    }

    @Override
    public void onBindViewHolder(@NonNull RestaurantViewHolder holder, int position) {
        Restaurant restaurant = restaurantList.get(position);
        String name = restaurant.getName();
        String address = restaurant.getAdreca().getShortAddress();
        String description = restaurant.getDescripcio();
        float rating = restaurant.getEstrelles();
        String imageUrl = restaurant.getPhotoUrl();

        holder.txtRestaurantTitle.setText(name);
        holder.txtRestaurantAddress.setText(address);
        holder.txtRestaurantDescription.setText(description);
        holder.txtRestaurantRating.setText(String.valueOf(rating));
        Picasso.get().load(imageUrl).into(holder.ivRestaurantImage);
    }// aqui obtienes todo lo de restaurant y seteas los atributos al diseño item_rv_hotel

    @Override
    public int getItemCount() {return (restaurantList == null) ? 0 : restaurantList.size();} // Obtener todos los items de la reciclerview

    public static class RestaurantViewHolder extends RecyclerView.ViewHolder {
        private final ImageView ivRestaurantImage;
        private final TextView txtRestaurantTitle;
        private final TextView txtRestaurantAddress;
        private final TextView txtRestaurantDescription;
        private final TextView txtRestaurantRating;

        public interface OntItemPositionClickListener {
            void onItemPositionClick(int position);
        }

        public RestaurantViewHolder(
          @NonNull View itemView,
          OntItemPositionClickListener onItemPositionClickListener
        ) {
            super(itemView);

            ivRestaurantImage = itemView.findViewById(R.id.ivRestaurantImage);
            txtRestaurantTitle = itemView.findViewById(R.id.txtRestaurantTitle);
            txtRestaurantAddress = itemView.findViewById(R.id.txtRestaurantAddress);
            txtRestaurantDescription = itemView.findViewById(R.id.txtRestaurantDescription);
            txtRestaurantRating = itemView.findViewById(R.id.txtRestaurantRating);

            itemView.setOnClickListener(v ->
                onItemPositionClickListener.onItemPositionClick(getAdapterPosition())
                    //cuando clickas un viewholder de la lista de restaurants.
            );


        }

    }
}
