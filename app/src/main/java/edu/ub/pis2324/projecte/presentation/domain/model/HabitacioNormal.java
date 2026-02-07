package edu.ub.pis2324.projecte.presentation.domain.model;

import java.util.HashMap;
import java.util.Map;

public class HabitacioNormal extends Habitacio{

    public HabitacioNormal(){
    }
    public HabitacioNormal(int numHabitacio) {
        super(numHabitacio);
    }

    public HabitacioNormal(int numHabitacio, boolean available){
        super(numHabitacio, available);
    }

    @Override
    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("type", "Normal");
        map.put("numHabitacio", getNumHabitacio());
        map.put("available", isAvailable());
        return map;
    }
}
