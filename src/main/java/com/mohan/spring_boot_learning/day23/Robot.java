package com.mohan.spring_boot_learning.day23;

import org.springframework.beans.factory.annotation.Autowired;

public class Robot {
    private Chip chip;
    private Motar motar;

    public Robot() {
        System.out.println("Robot class default constructor");
    }

    @Autowired
    public void setChip(Chip chip) {
        System.out.println("Chip setter method");
        this.chip = chip;
    }

    @Autowired
    public void setMotar(Motar motar) {
        System.out.println("Motar setter method");
        this.motar = motar;
    }

    @Override
    public String toString() {
        return "Robot [chip=" + chip + ", motar=" + motar + "]";
    }
}