package edu.ub.pis2324.projecte.presentation.domain.model;

import android.os.Parcel;
import android.os.Parcelable;

import com.google.firebase.firestore.Exclude;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import edu.ub.pis2324.projecte.R;

public class Client implements Parcelable {

    /* Attributes */
    private String username;
    private String password;
    private String email;
    private boolean esAdmin;
    private String photoURL;
    private Map<String, Reservable> wishlist;
    private List<Reserva> reservations;

    @Exclude
    private int stability;


    /**
     * Constructor.
     * @param username The username of the client.
     * @param password The password of the client.
     * @param email Correu electrònic del client.
     * @param esAdmin Si el client es admin o no.
     */
    public Client(String username, String password, String email, boolean esAdmin){
        this.username = username;
        this.password = password;
        this.email = email;
        this.esAdmin = esAdmin;
        this.photoURL = null;
        this.wishlist = new HashMap<>();
        this.reservations = new ArrayList<>();
    }

    /**
     * Constructor buit.
     */
    @SuppressWarnings("unused")
    public Client() { }

    /**
     * Gets the username of the client.
     * @return The username of the client.
     */
    public String getUsername() {
        return username;
    }

    /**
     * Gets the password of the client.
     * @return The password of the client.
     */
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public String getPhotoURL() {
        return photoURL;
    }

    public boolean isEsAdmin() {return esAdmin;}

    public Map<String, Reservable>  getWishlist() {
        return wishlist;
    }

    public void setWishlist(Map<String, Reservable>  llista) {
        wishlist = llista;
    }

    public List<Reserva> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reserva> reservations) {
        this.reservations = reservations;
    }

    public void addReservation(Reserva reserva) {
        reservations.add(reserva);
    }

    public void add(Reservable establimentId) {
        wishlist.put(establimentId.getName(), establimentId);
    }

    public void remove(Reservable establimentId) {
        wishlist.remove(establimentId.getName());
    }
    public boolean containsObject(Reservable establimentId){
        return wishlist.containsKey(establimentId.getName());
    }


    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.username);
        dest.writeString(this.password);
        dest.writeString(this.email);
        dest.writeByte(this.esAdmin ? (byte) 1 : (byte) 0);
        dest.writeString(this.photoURL);
        dest.writeInt(this.wishlist.size());
        for (Map.Entry<String, Reservable> entry : this.wishlist.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeParcelable(entry.getValue(), flags);
        }
    }

    public void readFromParcel(Parcel source) {
        this.username = source.readString();
        this.password = source.readString();
        this.email = source.readString();
        this.esAdmin = source.readByte() != 0;
        this.photoURL = source.readString();
        int wishlistSize = source.readInt();
        this.wishlist = new HashMap<String, Reservable>(wishlistSize);
        for (int i = 0; i < wishlistSize; i++) {
            String key = source.readString();
            Reservable value = source.readParcelable(Reservable.class.getClassLoader());
            this.wishlist.put(key, value);
        }
    }

    protected Client(Parcel in) {
        this.username = in.readString();
        this.password = in.readString();
        this.email = in.readString();
        this.esAdmin = in.readByte() != 0;
        this.photoURL = in.readString();
        int wishlistSize = in.readInt();
        this.wishlist = new HashMap<String, Reservable>(wishlistSize);
        for (int i = 0; i < wishlistSize; i++) {
            String key = in.readString();
            Reservable value = in.readParcelable(Reservable.class.getClassLoader());
            this.wishlist.put(key, value);
        }
    }

    public static final Parcelable.Creator<Client> CREATOR = new Parcelable.Creator<Client>() {
        @Override
        public Client createFromParcel(Parcel source) {
            return new Client(source);
        }

        @Override
        public Client[] newArray(int size) {
            return new Client[size];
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
