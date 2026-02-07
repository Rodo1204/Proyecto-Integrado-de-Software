package edu.ub.pis2324.projecte.presentation.domain.model;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.firebase.firestore.Exclude;

public class Adreca implements Parcelable {

    /* Attributes */
    private String carrer;
    private String numero;
    private String CP;
    private String poblacio;
    private String provincia;

    @Exclude
    private int stability;

    public Adreca(String carrer, String numero, String CP, String poblacio, String provincia) {
        this.carrer = carrer;
        this.numero = numero;
        this.CP = CP;
        this.poblacio = poblacio;
        this.provincia = provincia;
    }

    public Adreca() {
    }
    public String getCarrer() {
        return carrer;
    }

    public void setCarrer(String carrer) {
        this.carrer = carrer;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getCP() {
        return CP;
    }

    public void setCP(String CP) {
        this.CP = CP;
    }

    public String getPoblacio() {
        return poblacio;
    }

    public void setPoblacio(String poblacio) {
        this.poblacio = poblacio;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    @Exclude
    public int getStability() {
        return stability;
    }

    public void setStability(int stability) {
        this.stability = stability;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.carrer);
        dest.writeString(this.numero);
        dest.writeString(this.CP);
        dest.writeString(this.poblacio);
        dest.writeString(this.provincia);
    }

    public void readFromParcel(Parcel source) {
        this.carrer = source.readString();
        this.numero = source.readString();
        this.CP = source.readString();
        this.poblacio = source.readString();
        this.provincia = source.readString();
    }

    protected Adreca(Parcel in) {
        this.carrer = in.readString();
        this.numero = in.readString();
        this.CP = in.readString();
        this.poblacio = in.readString();
        this.provincia = in.readString();
    }

    public static final Parcelable.Creator<Adreca> CREATOR = new Parcelable.Creator<Adreca>() {
        @Override
        public Adreca createFromParcel(Parcel source) {
            return new Adreca(source);
        }

        @Override
        public Adreca[] newArray(int size) {
            return new Adreca[size];
        }
    };

    @Exclude
    public String getShortAddress() {
        return carrer + " " + numero + ", " + poblacio;
    }

}
