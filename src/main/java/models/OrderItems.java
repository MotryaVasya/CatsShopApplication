package models;

import java.util.Date;

public class OrderItems {
    private int item_id;
    private int order_id;
    private int product_id;
    private int qty;
    private float price;
    private Date created_at;

    public OrderItems(int order_id, int product_id, int qty, float price, Date created_at) {
        this.order_id = order_id;
        this.product_id = product_id;
        this.qty = qty;
        this.price = price;
        this.created_at = created_at;
    }

    public int getItem_id() {
        return item_id;
    }

    public void setItem_id(int item_id) {
        this.item_id = item_id;
    }

    public int getOrder_id() {
        return order_id;
    }

    public void setOrder_id(int order_id) {
        this.order_id = order_id;
    }

    public int getProduct_id() {
        return product_id;
    }

    public void setProduct_id(int product_id) {
        this.product_id = product_id;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public Date getCreated_at() {
        return created_at;
    }

    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }
}
