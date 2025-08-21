package com.example.cartmate.models;

public class Order
{
    int orderid,orderimg,orderprice;
    String ordername;

    public Order(int orderid1, int orderimg1, int orderprice1, String ordername1)
    {
        this.orderid = orderid1;
        this.orderimg = orderimg1;
        this.orderprice = orderprice1;
        this.ordername = ordername1;
    }

    public int getOrderid() {
        return orderid;
    }

    public void setOrderid(int orderid) {
        this.orderid = orderid;
    }

    public int getOrderimg() {
        return orderimg;
    }

    public void setOrderimg(int orderimg) {
        this.orderimg = orderimg;
    }

    public int getOrderprice() {
        return orderprice;
    }

    public void setOrderprice(int orderprice) {
        this.orderprice = orderprice;
    }

    public String getOrdername() {
        return ordername;
    }

    public void setOrdername(String ordername) {
        this.ordername = ordername;
    }
}
