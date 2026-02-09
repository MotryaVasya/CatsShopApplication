package models;

import java.util.Date;

public class CafeVisits {
    private int visit_id;
    private int reservation_id;
    private Date start_time;
    private Date end_time;
    private float cost;
    private Date created_at;

    public CafeVisits(int reservation_id, Date start_time, Date end_time, float cost, Date created_at) {
        this.reservation_id = reservation_id;
        this.start_time = start_time;
        this.end_time = end_time;
        this.cost = cost;
        this.created_at = created_at;
    }

    public int getVisit_id() {
        return visit_id;
    }

    public void setVisit_id(int visit_id) {
        this.visit_id = visit_id;
    }

    public int getReservation_id() {
        return reservation_id;
    }

    public void setReservation_id(int reservation_id) {
        this.reservation_id = reservation_id;
    }

    public Date getStart_time() {
        return start_time;
    }

    public void setStart_time(Date start_time) {
        this.start_time = start_time;
    }

    public Date getEnd_time() {
        return end_time;
    }

    public void setEnd_time(Date end_time) {
        this.end_time = end_time;
    }

    public float getCost() {
        return cost;
    }

    public void setCost(float cost) {
        this.cost = cost;
    }

    public Date getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }
}
