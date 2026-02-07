package edu.ub.pis2324.projecte.presentation.domain.model;

import java.util.HashMap;
import java.util.Map;

public class HabitacioVIP extends Habitacio{
    public HabitacioVIP(){
    }
    public HabitacioVIP(int numHabitacio) {
        super(numHabitacio);
    }

    public HabitacioVIP(int numHabitacio, boolean available){
        super(numHabitacio, available);
    }

    @Override
    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("type", "VIP");
        map.put("numHabitacio", getNumHabitacio());
        map.put("available", isAvailable());
        return map;
    }
}
