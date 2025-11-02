package com.example.navigationdrawer.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "deliveries")
public class Delivery {
    @PrimaryKey(autoGenerate = true)
    private int id;

    private String customerName;
    private String address;
    private String status;
    private String note;
    public String phone;
    public String date;

    public Delivery(String customerName, String address, String status, String note,String phone,String date) {
        this.customerName = customerName;
        this.address = address;
        this.status = status;
        this.note = note;
        this.phone=phone;
        this.date=date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }


    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
