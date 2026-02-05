
package edu.handong.csee.java.example;

import java.util.Arrays;
import java.util.Scanner;

public class SalesReporter {
	
	private double highestSales;//store the highestSales
	private double averageSales;//store the averageSales
	private Salesman[] team; //array store salesman
	private int numOfSalesman;//number the salesman

	public static void main(String[] args) {
		
		SalesReporter myReporter = new SalesReporter();
		myReporter.run();//create salesreporter
	}
	
	public void run() {
		getData();//get input data
		cacluateAverageSales(); //cacluate Average sales
		calculateHighestSales();//highest sales
		printOutResults();//print results
		
		sortByNameAndPrint();// sort by name and print
	}
	
	private void sortByNameAndPrint() {//sorts the  salesman array by name
		
		
		Arrays.sort(team);//sorts the team array
		
		System.out.println();
		
		for(Salesman sm: team) {//print name and sales
			System.out.println(sm.getName() +": " +sm.getSales());
		}
	}

	public void getData() {//get input data
	
		Scanner myScanner = new Scanner(System.in);
		
		System.out.println("Input the number sales men: ");// for number the salesman
		numOfSalesman = myScanner.nextInt();		
		
		team = new Salesman[numOfSalesman];//create array on number
		
		for(int i=0; i<numOfSalesman;i++) {//read data salesman
			
			myScanner.nextLine();//clear input
			
			System.out.println("Enter data for associate number" + (i+1));
			
			System.out.println("Enter name:");// enter salesman name
			String name = myScanner.nextLine();
			
			System.out.println("Enter Sales:");//enter the sales amount
			double sales = myScanner.nextDouble();
			
			team[i] = new Salesman();
			
			team[i].setName(name);
			team[i].setSales(sales);
		}
		myScanner.close();//close scanner
	}
	
	public void cacluateAverageSales() {//cacluate the average slaes
		
		double sum = 0;
		
		for(Salesman sm:team) {//add all sales
			sum = sum + sm.getSales();
		}
		
		averageSales = sum/team.length;//cacluate average
	}
	
	public void calculateHighestSales() {//find the hightest
		Double currentHighestValue = 0.0;
		
		for(Salesman sm:team) {//compare each sales
			if(currentHighestValue < sm.getSales()) {
				currentHighestValue = sm.getSales();
			}
		}
		
		highestSales = currentHighestValue;//store highest sales
	}
	
	public void printOutResults() {//Prints average, highest sales,
		
		System.out.println("Average: " + averageSales);
		System.out.println("Highest sales: " + highestSales);
		
		System.out.println("The Highest sales guy");
		
		for(Salesman sm:team) {//Print salesman with highest sales
			if(sm.getSales() == highestSales) {
				System.out.println("Name: " + sm.getName());
				System.out.println("Sales: " + sm.getSales());
			}
		}
		
		System.out.println("The other sales guy");
		for(Salesman sm:team) {// Print remaining salesmen
			if(sm.getSales()!= highestSales) {
				System.out.println("Name: " + sm.getName());
				System.out.println("Sales: " + sm.getSales());
			}
		}
	}

}