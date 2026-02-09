package models;

import java.util.Date;

public class Adoptions {
    private int adoption_id;
    private int cat_id;
    private int customer_id;
    private Date date;
    private String status;
    private Date created_at;


    public Adoptions(int cat_id, int customer_id, Date date, String status, Date created_at) {
        this.cat_id = cat_id;
        this.customer_id = customer_id;
        this.date = date;
        this.status = status;
        this.created_at = created_at;
    }

    public int getAdoption_id() {
        return adoption_id;
    }

    public void setAdoption_id(int adoption_id) {
        this.adoption_id = adoption_id;
    }

    public int getCat_id() {
        return cat_id;
    }

    public void setCat_id(int cat_id) {
        this.cat_id = cat_id;
    }

    public int getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(int customer_id) {
        this.customer_id = customer_id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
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
