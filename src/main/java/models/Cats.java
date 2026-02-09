package models;

import java.util.Date;

public class Cats {
    private int cat_id;
    private String name;
    private String breed;
    private int age_months;
    private String gender;
    private String status;
    private String health_info;
    private String photo_url;
    private Date created_at;


    public Cats(String name, String breed, int age_months, String gender, String status, String health_info, String photo_url, Date created_at) {
        this.name = name;
        this.breed = breed;
        this.age_months = age_months;
        this.gender = gender;
        this.status = status;
        this.health_info = health_info;
        this.photo_url = photo_url;
        this.created_at = created_at;
    }
    public Cats(int cat_id, String name, String breed, int age_months, String gender, String status, String health_info, String photo_url, Date created_at) {
        this.cat_id = cat_id;
        this.name = name;
        this.breed = breed;
        this.age_months = age_months;
        this.gender = gender;
        this.status = status;
        this.health_info = health_info;
        this.photo_url = photo_url;
        this.created_at = created_at;
    }

    public Cats() {
    }

    public int getCat_id() {
        return cat_id;
    }

    public void setCat_id(int cat_id) {
        this.cat_id = cat_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public int getAge_months() {
        return age_months;
    }

    public void setAge_months(int age_month) {
        this.age_months = age_month;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getHealth_info() {
        return health_info;
    }

    public void setHealth_info(String health_info) {
        this.health_info = health_info;
    }

    public String getPhoto_url() {
        return photo_url;
    }

    public void setPhoto_url(String photo_url) {
        this.photo_url = photo_url;
    }

    public Date getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }
}
