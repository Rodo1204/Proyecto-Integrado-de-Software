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
import edu.ub.pis2324.projecte.presentation.domain.model.Reservable;

public class GestorReservasRecyclerViewAdapter extends RecyclerView.Adapter<GestorReservasRecyclerViewAdapter.GestorReservasViewHolder>{
    private List<Reservable> reservableList;
    private final GestorReservasRecyclerViewAdapter.OnReservasClickListener onReservasClickListener;

    /**
     * Interface to callback the activity when a activity is clicked.
     */
    public interface OnReservasClickListener {
        void onReservasClick(Reservable establishment);
    }

    /**
     * Constructor
     * @param onReservasClickListener: Listener to callback the activity.
     */
    public GestorReservasRecyclerViewAdapter(
            GestorReservasRecyclerViewAdapter.OnReservasClickListener onReservasClickListener
    ) {
        super();
        this.onReservasClickListener = onReservasClickListener;
    }

    /**
     * Set the reference to the data displayed in the recycler view.
     * @param reservableList: The list of establishment to be displayed.
     */
    @SuppressLint("NotifyDataSetChanged")
    public void setReservableList(List<Reservable> reservableList) {
        this.reservableList = reservableList;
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
    public GestorReservasRecyclerViewAdapter.GestorReservasViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater
                .from(parent.getContext())
                .inflate(R.layout.item_rv_reservas, parent, false);

        return new GestorReservasRecyclerViewAdapter.GestorReservasViewHolder(view,
                position -> onReservasClickListener.onReservasClick(reservableList.get(position))
        );
        // Cada item creas un viewholder, y cada viewholder tiene un itemlayout.
        // cada viewholder también tiene una posicion.
    }


    @Override
    public void onBindViewHolder(@NonNull GestorReservasRecyclerViewAdapter.GestorReservasViewHolder holder, int position) {
        Reservable establishment = reservableList.get(position);

        String name = establishment.getName();
        String address = establishment.getAdreca().getShortAddress();
        String description = establishment.getDescripcio();
        float rating = establishment.getEstrelles();
        String imageUrl = establishment.getPhotoUrl();


        holder.txtWRTitle.setText(name);
        holder.txtWRAddress.setText(address);
        holder.txtWRDescription.setText(description);
        holder.txtWRRating.setText(String.valueOf(rating));
        Picasso.get().load(imageUrl).into(holder.ivWRImage);
    }// aqui obtienes todo lo de hotel y seteas los atributos al diseño item_rv_hotel

    @Override
    public int getItemCount() {return (reservableList == null) ? 0 : reservableList.size();} // Obtener todos los items de la reciclerview

    public static class GestorReservasViewHolder extends RecyclerView.ViewHolder {
        private final ImageView ivWRImage;
        private final TextView txtWRTitle;
        private final TextView txtWRAddress;
        private final TextView txtWRDescription;
        private final TextView txtWRRating;

        public interface OntItemPositionClickListener {
            void onItemPositionClick(int position);
        }

        public GestorReservasViewHolder(
                @NonNull View itemView,
                ActivitatRecyclerViewAdapter.ActivitatViewHolder.OntItemPositionClickListener onItemPositionClickListener
        ) {
            super(itemView);

            ivWRImage = itemView.findViewById(R.id.ivWRImage);
            txtWRTitle = itemView.findViewById(R.id.txtWRTitle);
            txtWRAddress = itemView.findViewById(R.id.txtWRAddress);
            txtWRDescription = itemView.findViewById(R.id.txtWRDescription);
            txtWRRating = itemView.findViewById(R.id.txtWRRating);

            itemView.setOnClickListener(v ->
                            onItemPositionClickListener.onItemPositionClick(getAdapterPosition())
                    //cuando clickas un viewholder de la lista de hoteles.
            );
        }
    }
}