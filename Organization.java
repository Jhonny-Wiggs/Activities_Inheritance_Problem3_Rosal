package inheritanceProblem3;

import javax.swing.JOptionPane;

public class Organization {

	public static void main(String[] args) {
		
		String name = JOptionPane.showInputDialog(null, "Enter Name: ");
		int id = Integer.parseInt(JOptionPane.showInputDialog(null, "Enter Name: "));
		double basicSalary = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter Name: "));
		double hraPercent = Double.parseDouble(JOptionPane.showInputDialog(null, "Enter House Rent Allowance: "));
		
		new Salary(name, id, basicSalary,hraPercent).displayInfo();
	}
}
