package edu.ub.pis2324.projecte.presentation.domain.model;

import java.util.Map;

public abstract class Habitacio {
    private boolean available;
    private int numHabitacio;

    public Habitacio(){
    }

    public Habitacio(int numHabitacio){
        this.numHabitacio = numHabitacio;
        this.available = true;
    }

    public Habitacio(int numHabitacio, boolean available){
        this.numHabitacio = numHabitacio;
        this.available = available;
    }

    public boolean isAvailable(){
        return available;
    }

    public void setAvailable(boolean available){
        this.available = available;
    }

    public int getNumHabitacio(){
        return numHabitacio;
    }

    public abstract Map<String, Object> toMap();
}
