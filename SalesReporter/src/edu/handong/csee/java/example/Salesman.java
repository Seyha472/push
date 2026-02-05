package edu.handong.csee.java.example;

public class Salesman implements Comparable<Salesman> {
	
	// Name of the salesman
	private String name;

	// Sales amount
	private double sales;
	
	// Returns the name 
	public String getName() {
		return name;
	}
	
	// Sets the name 
	public void setName(String name) {
		this.name = name;
	}
	
	// Returns the sales amount
	public double getSales() {
		return sales;
	}
	
	// Sets the sales amount
	public void setSales(double sales) {
		this.sales = sales;
	}

	// Compares two Salesman objects by name
	// This method is used when Arrays.sort() is called
	@Override
	public int compareTo(Salesman anotherSalesman) {
		
		// Sort salesmen in alphabetical order by name
		return name.compareTo(anotherSalesman.name);
	}
}
