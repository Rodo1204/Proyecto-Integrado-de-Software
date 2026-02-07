package edu.ub.pis2324.projecte.presentation.domain.model;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import com.google.firebase.firestore.Exclude;

import java.util.Objects;

public class Reservable implements Parcelable {

    @Exclude
    private String id;
    private String name;
    private String nameLowerCase;
    private Adreca adreca;
    private float estrelles;
    private String descripcio;
    private String photoUrl;

    @Exclude
    private int stability;

    public Reservable(String name, String nameLowerCase, Adreca adreca, float estrelles, String descripcio, String photoUrl){
        this.name = name;
        this.nameLowerCase = nameLowerCase;
        this.adreca = adreca;
        this.estrelles = estrelles;
        this.descripcio = descripcio;
        this.photoUrl = photoUrl;
    }

    public Reservable(){}
    @Exclude
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNameLowerCase() {
        return nameLowerCase;
    }

    public void setNameLowerCase(String nameLowerCase) {
        this.nameLowerCase = nameLowerCase;
    }

    public Adreca getAdreca() {
        return adreca;
    }

    public void setAdreca(Adreca adreca) {
        this.adreca = adreca;
    }

    public float getEstrelles() {
        return estrelles;
    }

    public void setEstrelles(float estrelles) {
        this.estrelles = estrelles;
    }

    public String getDescripcio() {
        return descripcio;
    }

    public void setDescripcio(String descripcio) {
        this.descripcio = descripcio;
    }

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.id);
        dest.writeString(this.name);
        dest.writeString(this.nameLowerCase);
        dest.writeParcelable(this.adreca, flags);
        dest.writeFloat(this.estrelles);
        dest.writeString(this.descripcio);
        dest.writeString(this.photoUrl);
    }

    public void readFromParcel(Parcel source) {
        this.id = source.readString();
        this.name = source.readString();
        this.nameLowerCase = source.readString();
        this.adreca = source.readParcelable(Adreca.class.getClassLoader());
        this.estrelles = source.readFloat();
        this.descripcio = source.readString();
        this.photoUrl = source.readString();
    }

    protected Reservable(Parcel in) {
        this.id = in.readString();
        this.name = in.readString();
        this.nameLowerCase = in.readString();
        this.adreca = in.readParcelable(Adreca.class.getClassLoader());
        this.estrelles = in.readFloat();
        this.descripcio = in.readString();
        this.photoUrl = in.readString();
    }

    public static final Parcelable.Creator<Reservable> CREATOR = new Parcelable.Creator<Reservable>() {
        @Override
        public Reservable createFromParcel(Parcel source) {
            return new Reservable(source);
        }

        @Override
        public Reservable[] newArray(int size) {
            return new Reservable[size];
        }
    };

    @Exclude
    public int getStability() {
        return stability;
    }

    public void setStability(int stability) {
        this.stability = stability;
    }
}
