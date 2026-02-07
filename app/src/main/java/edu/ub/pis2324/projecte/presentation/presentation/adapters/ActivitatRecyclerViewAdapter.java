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
import edu.ub.pis2324.projecte.presentation.domain.model.Activitat;
import edu.ub.pis2324.projecte.presentation.domain.model.Reservable;
import edu.ub.pis2324.projecte.presentation.domain.usecases.OperationWishListUseCase;

public class ActivitatRecyclerViewAdapter extends RecyclerView.Adapter<ActivitatRecyclerViewAdapter.ActivitatViewHolder> {

    private List<Activitat> activitatList;
    private final OnActivitatClickListener onActivitatClickListener;


    /**
     * Interface to callback the activity when a activity is clicked.
     */
    public interface OnActivitatClickListener {
        void onActivitatClick(Activitat activitat);
    }

    /**
     * Constructor
     * @param onActivitatClickListener: Listener to callback the activity.
     */
    public ActivitatRecyclerViewAdapter(
            OnActivitatClickListener onActivitatClickListener
    ) {
        super();
        this.onActivitatClickListener = onActivitatClickListener;
    }

    /**
     * Set the reference to the data displayed in the recycler view.
     * @param activitatList: The list of activitats to be displayed.
     */
    @SuppressLint("NotifyDataSetChanged")
    public void setActivitatList(List<Activitat> activitatList) {
        this.activitatList = activitatList;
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
    public ActivitatRecyclerViewAdapter.ActivitatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater
                .from(parent.getContext())
                .inflate(R.layout.item_rv_activitat, parent, false);

        return new ActivitatViewHolder(view,
                position -> onActivitatClickListener.onActivitatClick(activitatList.get(position))
        );
        // Cada item creas un viewholder, y cada viewholder tiene un itemlayout.
        // cada viewholder también tiene una posicion.
    }

    @Override
    public void onBindViewHolder(@NonNull ActivitatViewHolder holder, int position) {
        Activitat activitat = activitatList.get(position);
        String name = activitat.getName();
        String address = activitat.getAdreca().getShortAddress();
        String description = activitat.getDescripcio();
        float rating = activitat.getEstrelles();
        String imageUrl = activitat.getPhotoUrl();

        holder.txtActivitatTitle.setText(name);
        holder.txtActivitatAddress.setText(address);
        holder.txtActivitatDescription.setText(description);
        holder.txtActivitatRating.setText(String.valueOf(rating));
        Picasso.get().load(imageUrl).into(holder.ivActivitatImage);

    }// aqui obtienes todo lo de hotel y seteas los atributos al diseño item_rv_hotel

    @Override
    public int getItemCount() {return (activitatList == null) ? 0 : activitatList.size();} // Obtener todos los items de la reciclerview

    public static class ActivitatViewHolder extends RecyclerView.ViewHolder {
        private final ImageView ivActivitatImage;
        private final TextView txtActivitatTitle;
        private final TextView txtActivitatAddress;
        private final TextView txtActivitatDescription;
        private final TextView txtActivitatRating;


        public interface OntItemPositionClickListener {
            void onItemPositionClick(int position);
        }

        public ActivitatViewHolder(
                @NonNull View itemView,
                OntItemPositionClickListener onItemPositionClickListener
        ) {
            super(itemView);

            ivActivitatImage = itemView.findViewById(R.id.ivActivitatImage);
            txtActivitatTitle = itemView.findViewById(R.id.txtActivitatTitle);
            txtActivitatAddress = itemView.findViewById(R.id.txtActivitatAddress);
            txtActivitatDescription = itemView.findViewById(R.id.txtActivitatDescription);
            txtActivitatRating = itemView.findViewById(R.id.txtActivitatRating);

            itemView.setOnClickListener(v ->
                            onItemPositionClickListener.onItemPositionClick(getAdapterPosition())
                    //cuando clickas un viewholder de la lista de hoteles.
            );
        }
    }

}
