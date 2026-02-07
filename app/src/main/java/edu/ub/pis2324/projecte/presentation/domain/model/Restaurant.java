package edu.ub.pis2324.projecte.presentation.domain.model;

import android.os.Parcel;
import android.os.Parcelable;

import java.util.Map;

public class Restaurant extends Reservable implements Parcelable{

    private Map<String, String> horarios;
    public Restaurant(String name, String nameLowerCase, Adreca adreca, float valoracions, String descripcio, String photoUrl) {
       super(name, nameLowerCase, adreca, valoracions, descripcio, photoUrl);
    }

    public Restaurant(String name, String nameLowerCase, Adreca adreca, float valoracions, String descripcio, String photoUrl, Map<String, String> horarios) {
        super(name, nameLowerCase, adreca, valoracions, descripcio, photoUrl);
        this.horarios = horarios;
    }

    public Map<String, String> getHorarios() {
        return horarios;
    }

    public void setHorarios(Map<String, String> horarios) {
        this.horarios = horarios;
    }

    public Restaurant() {super();}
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
        dest.writeMap(this.horarios);
    }

    public void readFromParcel(Parcel source) {
        this.setName(source.readString());
        this.setNameLowerCase(source.readString());
        this.setAdreca(source.readParcelable(Adreca.class.getClassLoader()));
        this.setEstrelles(source.readFloat());
        this.setDescripcio(source.readString());
        this.setPhotoUrl(source.readString());
        this.horarios = source.readHashMap(String.class.getClassLoader());
    }

    protected Restaurant(Parcel in) {
        super(in.readString(), in.readString(), in.readParcelable(Adreca.class.getClassLoader()), in.readFloat(), in.readString(), in.readString());
        this.horarios = in.readHashMap(String.class.getClassLoader());
    }

    public static final Parcelable.Creator<Restaurant> CREATOR = new Parcelable.Creator<Restaurant>() {
        @Override
        public Restaurant createFromParcel(Parcel source) {
            return new Restaurant(source);
        }

        @Override
        public Restaurant[] newArray(int size) {
            return new Restaurant[size];
        }
    };
}