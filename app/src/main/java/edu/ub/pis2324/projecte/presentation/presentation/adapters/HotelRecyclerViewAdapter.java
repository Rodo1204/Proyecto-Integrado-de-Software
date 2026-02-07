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

import edu.ub.pis2324.projecte.R;
import edu.ub.pis2324.projecte.presentation.domain.model.Hotel;

import java.util.List;

public class HotelRecyclerViewAdapter extends RecyclerView.Adapter<HotelRecyclerViewAdapter.HotelViewHolder> {
    /* Attributes */
    private List<Hotel> hotelList;
    private final OnHotelClickListener onHotelClickListener;

    /**
     * Interface to callback the activity when a hotel is clicked.
     */
    public interface OnHotelClickListener {
        void onHotelClick(Hotel hotel);
    }

    /**
     * Constructor
     * @param onHotelClickListener: Listener to callback the activity.
     */
    public HotelRecyclerViewAdapter(
        OnHotelClickListener onHotelClickListener
    ) {
        super();
        this.onHotelClickListener = onHotelClickListener;
    }

    /**
     * Set the reference to the data displayed in the recycler view.
     * @param hotelList: The list of hotels to be displayed.
     */
    @SuppressLint("NotifyDataSetChanged")
    public void setHotelList(List<Hotel> hotelList) {
        this.hotelList = hotelList;
        notifyDataSetChanged();
    }

    /**
     * Create a new view holder for the hotel list.
     * @param parent: The parent view group.
     * @param viewType: The view type.
     * @return The view holder.
     */
    @NonNull
    @Override
    public HotelRecyclerViewAdapter.HotelViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater
                .from(parent.getContext())
                .inflate(R.layout.item_rv_hotel, parent, false);

        return new HotelViewHolder(view,
                position -> onHotelClickListener.onHotelClick(hotelList.get(position))
        );
        // Cada item creas un viewholder, y cada viewholder tiene un itemlayout.
        // cada viewholder también tiene una posicion.
    }

    @Override
    public void onBindViewHolder(@NonNull HotelViewHolder holder, int position) {
        Hotel hotel = hotelList.get(position);
        String name = hotel.getName();
        String address = hotel.getAdreca().getShortAddress();
        String description = hotel.getDescripcio();
        float rating = hotel.getEstrelles();
        String imageUrl = hotel.getPhotoUrl();

        holder.txtHotelTitle.setText(name);
        holder.txtHotelAddress.setText(address);
        holder.txtHotelDescription.setText(description);
        holder.txtHotelRating.setText(String.valueOf(rating));
        Picasso.get().load(imageUrl).into(holder.ivHotelImage);
    }// aqui obtienes todo lo de hotel y seteas los atributos al diseño item_rv_hotel

    @Override
    public int getItemCount() {return (hotelList == null) ? 0 : hotelList.size();} // Obtener todos los items de la reciclerview

    public static class HotelViewHolder extends RecyclerView.ViewHolder {
        private final ImageView ivHotelImage;
        private final TextView txtHotelTitle;
        private final TextView txtHotelAddress;
        private final TextView txtHotelDescription;
        private final TextView txtHotelRating;

        public interface OntItemPositionClickListener {
            void onItemPositionClick(int position);
        }

        public HotelViewHolder(
          @NonNull View itemView,
          OntItemPositionClickListener onItemPositionClickListener
        ) {
            super(itemView);

            ivHotelImage = itemView.findViewById(R.id.ivHotelImage);
            txtHotelTitle = itemView.findViewById(R.id.txtHotelTitle);
            txtHotelAddress = itemView.findViewById(R.id.txtHotelAddress);
            txtHotelDescription = itemView.findViewById(R.id.txtHotelDescription);
            txtHotelRating = itemView.findViewById(R.id.txtHotelRating);

            itemView.setOnClickListener(v ->
                onItemPositionClickListener.onItemPositionClick(getAdapterPosition())
                    //cuando clickas un viewholder de la lista de hoteles.
            );


        }

    }
}
