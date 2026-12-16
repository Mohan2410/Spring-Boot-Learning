package com.mohan.spring_boot_learning.day11;

class Robot {
	Chip chip;

	
	public Robot() {
		super();
		// TODO Auto-generated constructor stub
	}

	public void setChip(Chip chip) {
		this.chip = chip;
	}

	@Override
	public String toString() {
		return "Robot [chip=" + chip + "]";
	}
	
	
}
