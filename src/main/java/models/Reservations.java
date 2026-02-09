package models;

import java.util.Date;

public class Reservations {
    private int reservation_id;
    private int customer_id;
    private Date datetime;
    private int guests;
    private String status;
    private Date created_at;

    public Reservations(int customer_id, Date datetime, int guests, String status, Date created_at) {
        this.customer_id = customer_id;
        this.datetime = datetime;
        this.guests = guests;
        this.status = status;
        this.created_at = created_at;
    }

    public int getReservation_id() {
        return reservation_id;
    }

    public void setReservation_id(int reservation_id) {
        this.reservation_id = reservation_id;
    }

    public int getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(int customer_id) {
        this.customer_id = customer_id;
    }

    public Date getDatetime() {
        return datetime;
    }

    public void setDatetime(Date datetime) {
        this.datetime = datetime;
    }

    public int getGuests() {
        return guests;
    }

    public void setGuests(int guests) {
        this.guests = guests;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }
}
