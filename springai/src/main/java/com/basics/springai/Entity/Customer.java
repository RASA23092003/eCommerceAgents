package com.basics.springai.Entity;

public class Customer {

    private String id;
    private String name;
    private String email;
    private boolean vip;

    public Customer(String id, String name, String email, boolean vip) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.vip = vip;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public boolean isVip() {
        return vip;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", vip=" + vip +
                '}';
    }
}
