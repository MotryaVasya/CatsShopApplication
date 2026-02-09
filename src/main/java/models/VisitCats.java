package models;

import java.util.Date;

public class VisitCats {
    private int visit_cat_id;
    private int visit_id;
    private int cat_id;
    private String notes;
    private Date created_at;

    public VisitCats(int visit_id, int cat_id, String notes, Date created_at) {
        this.visit_id = visit_id;
        this.cat_id = cat_id;
        this.notes = notes;
        this.created_at = created_at;
    }

    public int getVisit_cat_id() {
        return visit_cat_id;
    }

    public void setVisit_cat_id(int visit_cat_id) {
        this.visit_cat_id = visit_cat_id;
    }

    public int getVisit_id() {
        return visit_id;
    }

    public void setVisit_id(int visit_id) {
        this.visit_id = visit_id;
    }

    public int getCat_id() {
        return cat_id;
    }

    public void setCat_id(int cat_id) {
        this.cat_id = cat_id;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Date getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }
}
