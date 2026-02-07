package edu.ub.pis2324.projecte.presentation.domain.model;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Hotel extends Reservable implements Parcelable {
    Map<String,String> habitacions;

    public Hotel(String name, String nameLowerCase,Adreca adreca, float estrelles, String descripcio, String photoUrl){
        super(name, nameLowerCase,adreca, estrelles, descripcio, photoUrl);
        habitacions = new HashMap<>();
    }

    public Hotel(String name, String nameLowerCase,Adreca adreca, float estrelles, String descripcio, String photoUrl, Map<String,String> habitacions){
        super(name, nameLowerCase,adreca, estrelles, descripcio, photoUrl);
        this.habitacions = habitacions;
    }

    public Hotel(){
        super();
    }
    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.getName());
        dest.writeString(this.getNameLowerCase());
        dest.writeParcelable(this.getAdreca(), flags);
        dest.writeFloat(this.getEstrelles());
        dest.writeString(this.getDescripcio());
        dest.writeString(this.getPhotoUrl());
        dest.writeMap(this.habitacions);
    }

    public void readFromParcel(Parcel source) {
        this.setName(source.readString());
        this.setNameLowerCase(source.readString());
        this.setAdreca(source.readParcelable(Adreca.class.getClassLoader()));
        this.setEstrelles(source.readFloat());
        this.setDescripcio(source.readString());
        this.setPhotoUrl(source.readString());
        this.habitacions = source.readHashMap(String.class.getClassLoader());
    }

    protected Hotel(Parcel in) {
        super(in.readString(), in.readString(), in.readParcelable(Adreca.class.getClassLoader()), in.readFloat(), in.readString(), in.readString());
        this.habitacions = in.readHashMap(String.class.getClassLoader());
    }

    public static final Parcelable.Creator<Hotel> CREATOR = new Parcelable.Creator<Hotel>() {
        @Override
        public Hotel createFromParcel(Parcel source) {
            return new Hotel(source);
        }

        @Override
        public Hotel[] newArray(int size) {
            return new Hotel[size];
        }
    };

    public Map<String, String> getHabitacions() {
        return habitacions;
    }
}






