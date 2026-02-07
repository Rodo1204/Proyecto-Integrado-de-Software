package edu.ub.pis2324.projecte.presentation.domain.model;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import com.google.firebase.firestore.Exclude;

import java.util.UUID;

public class Activitat extends Reservable implements Parcelable {

    /* Attributes */
    private String dataIni;
    private String dataFi;
    private String horaIni;
    private String horaFi;
    private int placesDisponibles;
    @Exclude
    private int stability;

    public Activitat(String name, String nameLowerCase, Adreca adreca, float estrelles,
                     String descripcio, String photoUrl, String dataIni, String dataFi,
                     String horaIni, String horaFi, int placesDisponibles) {
        super(name, nameLowerCase, adreca, estrelles, descripcio, photoUrl);
        this.dataIni = dataIni;
        this.dataFi = dataFi;
        this.horaIni = horaIni;
        this.horaFi = horaFi;
        this.placesDisponibles = placesDisponibles;
    }

    public String getDataIni() {
        return dataIni;
    }

    public void setDataIni(String dataIni) {
        this.dataIni = dataIni;
    }

    public String getDataFi() {
        return dataFi;
    }

    public void setDataFi(String dataFi) { //AAAA-MM-DD
        this.dataFi = dataFi;
    }

    public String getHoraIni() {
        return horaIni;
    }

    public void setHoraIni(String horaIni) { //HH:mm:ss
        this.horaIni = horaIni;
    }

    public String getHoraFi() {
        return horaFi;
    }

    public void setHoraFi(String horaFi) {  //HH:mm:ss
        this.horaFi = horaFi;
    }

    public int getPlacesDisponibles() {
        return placesDisponibles;
    }

    public void setPlacesDisponibles(int placesDisponibles) {
        this.placesDisponibles = placesDisponibles;
    }

    @Exclude
    public int getStability() {
        return stability;
    }

    public void setStability(int stability) {
        this.stability = stability;
    }
       /*
    Por ejemplo, si inicialmente creas una actividad con 20 plazas disponibles (plazasDisponibles = 20),
    y luego dos personas reservan la actividad, llamarías a setPlaces(18) para reflejar la disponibilidad actualizada.
     */



    public Activitat(){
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

        dest.writeString(this.getDataIni());
        dest.writeString(this.getDataFi());
        dest.writeString(this.getHoraIni());
        dest.writeString(this.getHoraFi());
        dest.writeInt(this.getPlacesDisponibles());
    }

    public void readFromParcel(Parcel source) {

        this.setName(source.readString());
        this.setNameLowerCase(source.readString());
        this.setAdreca(source.readParcelable(Adreca.class.getClassLoader()));
        this.setEstrelles(source.readFloat());
        this.setDescripcio(source.readString());
        this.setPhotoUrl(source.readString());

        this.setDataIni(source.readString());
        this.setDataFi(source.readString());
        this.setHoraIni(source.readString());
        this.setHoraFi(source.readString());
        this.setPlacesDisponibles(source.readInt());
    }

    protected Activitat(Parcel in) {
        super(in.readString(), in.readString(), in.readParcelable(Adreca.class.getClassLoader()),
                in.readFloat(), in.readString(), in.readString());

        this.dataIni = in.readString();
        this.dataFi = in.readString();
        this.horaIni = in.readString();
        this.horaFi = in.readString();
        this.placesDisponibles = in.readInt();

    }

    public static final Parcelable.Creator<Activitat> CREATOR = new Parcelable.Creator<Activitat>() {
        @Override
        public Activitat createFromParcel(Parcel source) {
            return new Activitat(source);
        }

        @Override
        public Activitat[] newArray(int size) {
            return new Activitat[size];
        }
    };
}
