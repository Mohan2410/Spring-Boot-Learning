package com.mohan.spring_boot_learning.day02;

import org.hibernate.event.internal.DefaultPersistEventListener;

//With Inheritance

abstract class Engine{
	public abstract int EngineStatus(int mode);
}

class DummySuccessEngine extends Engine{
	@Override
	public int EngineStatus(int carType) {
		return 101;
	}
}
class DummyBreakApplied extends Engine{
	@Override
	public int EngineStatus(int carType) {
		return 102;
	}
}

class DummyFuelApplied extends Engine{
	@Override
	public int EngineStatus(int carType) {
		return 103;
	}
}
class Car extends DummyFuelApplied{
	int carType;
	
	public Car(int carType) {
		this.carType = carType;
	}
	public void drive() {
		int mode = EngineStatus(carType);
		
		if(mode==101) {
			System.out.println("Car started successfully");
		}else if(mode == 102) {
			System.out.println("Break issue");
		}else if(mode == 103) {
			System.out.println("Petrol level decrease");
		}else {
			System.out.println("Something else");
		}
	}
}
public class Program01_WithInheritance {
	public static void main(String[] args) {
		int automatic = 1;
		int manual = 2;
		int luxury = 3;
		
		Engine e1 = new DummyBreakApplied();
		Engine e2 = new DummyFuelApplied();
		Engine e3 = new DummySuccessEngine();
		
		Car tesla = new Car(automatic);
		Car bmw = new Car(manual);
		Car porshe = new Car(luxury);
		
		tesla.drive();
		bmw.drive();
		porshe.drive();
	}
}
