package com.nit;

public class Address {

    private int houseNumber;
    private String street;
    private String city;
    private String state;
    private int pincode;

    public Address(int houseNumber, String street, String city,
                   String state, int pincode) {

        this.houseNumber = houseNumber;
        this.street = street;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
    }

    @Override
    public String toString() {

        return "\nHouse Number : " + houseNumber
                + "\nStreet       : " + street
                + "\nCity         : " + city
                + "\nState        : " + state
                + "\nPincode      : " + pincode;
    }
}