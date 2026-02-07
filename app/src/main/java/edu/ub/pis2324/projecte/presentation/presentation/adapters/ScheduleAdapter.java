package edu.ub.pis2324.projecte.presentation.presentation.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import edu.ub.pis2324.projecte.R;

public class ScheduleAdapter extends RecyclerView.Adapter<ScheduleAdapter.ViewHolder> {

    private List<Map.Entry<String, String>> horarioList;

    public ScheduleAdapter(Map<String, String> horarios) {
        this.horarioList = new ArrayList<>(horarios.entrySet());
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_rv_schedule, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Map.Entry<String, String> horario = horarioList.get(position);
        holder.dayTextView.setText(horario.getKey());
        holder.timeTextView.setText(horario.getValue());
    }

    @Override
    public int getItemCount() {
        return horarioList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public TextView dayTextView;
        public TextView timeTextView;

        public ViewHolder(View view) {
            super(view);
            dayTextView = view.findViewById(R.id.dayTextView);
            timeTextView = view.findViewById(R.id.timeTextView);
        }
    }
}

