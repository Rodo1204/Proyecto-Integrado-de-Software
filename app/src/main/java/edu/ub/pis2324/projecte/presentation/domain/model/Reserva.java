package edu.ub.pis2324.projecte.presentation.domain.model;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.firebase.firestore.Exclude;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class Reserva implements Parcelable {
    private Map<String, String> clientData;
    private Date checkIn;
    private Date checkOut;
    private String tipoHabitacion;
    private Hotel hotel;

    public Reserva(Map<String, String> clientData, Date checkIn, Date checkOut, String tipoHabitacion, Hotel hotel) {
        this.clientData = clientData;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.tipoHabitacion = tipoHabitacion;
        this.hotel = hotel;
    }

    public Reserva() {
    }

    public Map<String, String> getClientData() {
        return clientData;
    }

    public void setClientData(Map<String, String> clientData) {
        this.clientData = clientData;
    }

    public Date getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(Date checkIn) {
        this.checkIn = checkIn;
    }

    public Date getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(Date checkOut) {
        this.checkOut = checkOut;
    }

    public String getTipoHabitacion() {
        return tipoHabitacion;
    }

    public void setTipoHabitacion(String tipoHabitacion) {
        this.tipoHabitacion = tipoHabitacion;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.clientData.size());
        for (Map.Entry<String, String> entry : this.clientData.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        dest.writeLong(this.checkIn != null ? this.checkIn.getTime() : -1);
        dest.writeLong(this.checkOut != null ? this.checkOut.getTime() : -1);
        dest.writeString(this.tipoHabitacion);
        dest.writeParcelable(this.hotel, flags);
    }

    public void readFromParcel(Parcel source) {
        int clientDataSize = source.readInt();
        this.clientData = new HashMap<String, String>(clientDataSize);
        for (int i = 0; i < clientDataSize; i++) {
            String key = source.readString();
            String value = source.readString();
            this.clientData.put(key, value);
        }
        long tmpCheckIn = source.readLong();
        this.checkIn = tmpCheckIn == -1 ? null : new Date(tmpCheckIn);
        long tmpCheckOut = source.readLong();
        this.checkOut = tmpCheckOut == -1 ? null : new Date(tmpCheckOut);
        this.tipoHabitacion = source.readString();
        this.hotel = source.readParcelable(Hotel.class.getClassLoader());
    }

    protected Reserva(Parcel in) {
        int clientDataSize = in.readInt();
        this.clientData = new HashMap<String, String>(clientDataSize);
        for (int i = 0; i < clientDataSize; i++) {
            String key = in.readString();
            String value = in.readString();
            this.clientData.put(key, value);
        }
        long tmpCheckIn = in.readLong();
        this.checkIn = tmpCheckIn == -1 ? null : new Date(tmpCheckIn);
        long tmpCheckOut = in.readLong();
        this.checkOut = tmpCheckOut == -1 ? null : new Date(tmpCheckOut);
        this.tipoHabitacion = in.readString();
        this.hotel = in.readParcelable(Hotel.class.getClassLoader());
    }

    public static final Parcelable.Creator<Reserva> CREATOR = new Parcelable.Creator<Reserva>() {
        @Override
        public Reserva createFromParcel(Parcel source) {
            return new Reserva(source);
        }

        @Override
        public Reserva[] newArray(int size) {
            return new Reserva[size];
        }
    };

    @Exclude
    private int stability;

    @Exclude
    public int getStability() {
        return stability;
    }

    public void setStability(int stability) {
        this.stability = stability;
    }
}
