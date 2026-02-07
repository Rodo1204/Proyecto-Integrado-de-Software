package edu.ub.pis2324.projecte.presentation.presentation.adapters;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.squareup.picasso.Picasso;

import java.util.List;
import java.util.NoSuchElementException;

import edu.ub.pis2324.projecte.R;
import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import edu.ub.pis2324.projecte.presentation.domain.model.Client;
import edu.ub.pis2324.projecte.presentation.domain.model.Reservable;

public class WishListRecyclerViewAdapter extends RecyclerView.Adapter<WishListRecyclerViewAdapter.WishListViewHolder>{
    private List<Reservable> wishList;
    private final OnWishListClickListener onWishListClickListener;

    private int selectedPosition = RecyclerView.NO_POSITION; // Para rastrear la selección

    /**
     * Interface to callback the activity when a activity is clicked.
     */
    public interface OnWishListClickListener {
        void onWishListClick(Reservable establishment);
    }

    /**
     * Constructor
     * @param onWishListClickListener: Listener to callback the activity.
     */
    public WishListRecyclerViewAdapter(
            WishListRecyclerViewAdapter.OnWishListClickListener onWishListClickListener
    ) {
        super();
        this.onWishListClickListener = onWishListClickListener;
    }

    /**
     * Set the reference to the data displayed in the recycler view.
     * @param reservableList: The list of establishment to be displayed.
     */
    @SuppressLint("NotifyDataSetChanged")
    public void setWishList(List<Reservable> reservableList) {
        this.wishList = reservableList;
        notifyDataSetChanged();
    }


    /**
     * Create a new view holder for the activity list.
     * @param parent: The parent view group.
     * @param viewType: The view type.
     * @return The view holder.
     */
    @NonNull
    @Override
    public WishListRecyclerViewAdapter.WishListViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater
                .from(parent.getContext())
                .inflate(R.layout.item_rv_wishlist, parent, false);

        return new WishListRecyclerViewAdapter.WishListViewHolder(view,
                position -> {
                    selectedPosition = position;
                    notifyDataSetChanged();
                    onWishListClickListener.onWishListClick(wishList.get(position));
                });
        // Cada item creas un viewholder, y cada viewholder tiene un itemlayout.
        // cada viewholder también tiene una posicion.
    }


    @Override
    public void onBindViewHolder(@NonNull WishListRecyclerViewAdapter.WishListViewHolder holder, int position) {
        Reservable establishment = wishList.get(position);

        String name = establishment.getName();
        String address = establishment.getAdreca().getShortAddress();
        String description = establishment.getDescripcio();
        float rating = establishment.getEstrelles();
        String imageUrl = establishment.getPhotoUrl();

        holder.txtWishListTitle.setText(name);
        holder.txtWishListAddress.setText(address);
        holder.txtWishListDescription.setText(description);
        holder.txtWishListRating.setText(String.valueOf(rating));
        Picasso.get().load(imageUrl).into(holder.ivWishListImage);

        // Cambiar el fondo del elemento si está seleccionado
        holder.itemView.setBackgroundColor(
                selectedPosition == position ? Color.LTGRAY : Color.TRANSPARENT
        );
    }// aqui obtienes todo lo de hotel y seteas los atributos al diseño item_rv_hotel

    @Override
    public int getItemCount() {return (wishList == null) ? 0 : wishList.size();} // Obtener todos los items de la reciclerview

    public int getSelectedPosition() {
        return selectedPosition;
    }

    public List<Reservable> getWishList() {
        return wishList;
    }

    public void clearSelectedPosition() {
        selectedPosition = RecyclerView.NO_POSITION;
    }
    public static class WishListViewHolder extends RecyclerView.ViewHolder {
        private final ImageView ivWishListImage;
        private final TextView txtWishListTitle;
        private final TextView txtWishListAddress;
        private final TextView txtWishListDescription;
        private final TextView txtWishListRating;

        public interface OntItemPositionClickListener {
            void onItemPositionClick(int position);
        }

        public WishListViewHolder(
                @NonNull View itemView,
                ActivitatRecyclerViewAdapter.ActivitatViewHolder.OntItemPositionClickListener onItemPositionClickListener
        ) {
            super(itemView);

            ivWishListImage = itemView.findViewById(R.id.ivWishListImage);
            txtWishListTitle = itemView.findViewById(R.id.txtWishListTitle);
            txtWishListAddress = itemView.findViewById(R.id.txtWishListAddress);
            txtWishListDescription = itemView.findViewById(R.id.txtWishListDescription);
            txtWishListRating = itemView.findViewById(R.id.txtWishListRating);

            itemView.setOnClickListener(v ->
                            onItemPositionClickListener.onItemPositionClick(getAdapterPosition())
                    //cuando clickas un viewholder de la lista de hoteles.
            );
        }
    }
}
