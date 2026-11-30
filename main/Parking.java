package main;

import java.util.ArrayList;

public class Parking {
	private static final double MAX_HEIGHT = 2.3;
	private static final int MAX_CAPACITY = 20;
	
	private ArrayList<Vehicle> vehicles = new ArrayList<>();
	
	public boolean isFull() {
		return vehicles.size() >= MAX_CAPACITY;
	}
	
	//현재 주차 차량 수
	public int getVehicleCount() {
		return vehicles.size();
	}
	
	//잔여 주차 공간
	public int getAvailableSpots() {
		return MAX_CAPACITY - vehicles.size();
	}
		
}
