package com.mohan.spring_boot_learning.day23;

import org.springframework.beans.factory.annotation.Autowired;

public class Chip {
	private String chipName;
	
	@Autowired
	public void setChipName(String chipName) {
		this.chipName = chipName;
	}

	@Override
	public String toString() {
		return "Chip [chipName=" + chipName + "]";
	}
	
	
	
}
