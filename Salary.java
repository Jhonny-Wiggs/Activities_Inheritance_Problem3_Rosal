package inheritanceProblem3;

import javax.swing.JOptionPane;

public class Salary extends Employee{
	double basicSalary;
	double hraPercent;
	
	Salary(String name, int id, double basicSalary, double hraPercent){
		this.name = name;
		this.id = id;
		this.basicSalary= basicSalary;
		this.hraPercent = hraPercent;
	}
	
	void displayInfo() {
		double hra = basicSalary * (hraPercent/100);
		double total = basicSalary + hraPercent;
		JOptionPane.showMessageDialog(null, "Name: " + name + "\nEmployee ID:" + id + "\nBasic Salary: " + basicSalary + "\nHRA: " + hra + "\nTotal Salary: " + total);
		
	}
}
