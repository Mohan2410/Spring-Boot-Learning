package com.nit;

public class Resume {
	String degree;
	int experience;
	
	Resume(){
		System.out.println("Resume class constructor called");
	}

	public Resume(String degree, int experience) {
		super();
		System.out.println("Resume class parameter");
		this.degree = degree;
		this.experience = experience;
	}

	public String getDegree() {
		return degree;
	}

	public void setDegree(String degree) {
		this.degree = degree;
	}

	public int getExperience() {
		return experience;
	}

	public void setExperience(int experience) {
		this.experience = experience;
	}

	@Override
	public String toString() {
		return "Resume [degree=" + degree + ", experience=" + experience + "]";
	}
	
	
	
}
