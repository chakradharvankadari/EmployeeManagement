package EmployeeManagement;
import java.util.*;
public class Main {

	public static final Scanner sc = new Scanner(System.in);

	public static int readIntFromUser(){
		int n = Integer.parseInt(sc.nextLine());
		return n;
	}

	public static String readStringFromUser(){
		String s = sc.nextLine();
		return s;
	}

	public static void displayOperationalChoices(){
		System.out.print("\n1: Display All\n2: Update Employees Details\nEnter your choice: ");
	}

	public static void displayFieldChoices(){
		System.out.print("\n1: Name\n2: Age\n3: Department\n4: Designation\n5: Reporting To\nEnter your choice: ");
	}

	public static void displayCriteriaChoices(String s){
		System.out.printf("\n1: Equals\n2: Not Equals\n3: StartsWith\n4: EndsWith\n5: Contains\nEnter your criteria choice for (%s): ", s);
	}

	public static void displayCriteriaChoices(int n, String s){
		System.out.printf("\n1: Less Than\n2: Greater Than\n3: Equal To\n4: Not Equal To\nEnter your choice for (%s): ", s);
	}

	public static void main(String[] args) {
		try {
			EmployeeDB ee = new EmployeeDB();
			int operationChoice;
			do {
				displayOperationalChoices();
				operationChoice = readIntFromUser();
				switch (operationChoice) {
				// Display All The Employee Details
				case 1: {
					ee.displayAll();
					break;
				}
				// Update Details Of Employees
				case 2:{
					int updationPhaseChoice = 1;
					ArrayList<Employee> filtered_list = ee.getEmployeesList();
					while(updationPhaseChoice < 3) {
						switch(updationPhaseChoice) {
							// Add Filtering Criteria
							case 1:{
								displayFieldChoices();
								int fieldChoice = readIntFromUser();
									switch(fieldChoice) {
										// Filter By Employee Name
										case 1:{
											displayCriteriaChoices("Name");
											int choice = readIntFromUser();
											System.out.print("Enter name: ");
											String name = readStringFromUser();
											filtered_list = ee.filterByString(filtered_list, choice, name, Employee::getName);
											break;
										}
										// Filter By Age
										case 2:{
											displayCriteriaChoices(1, "Age");
											int choice = readIntFromUser();
											System.out.print("Enter age: ");
											int age = readIntFromUser();
											filtered_list = ee.filterByNumber(filtered_list, choice, age, Employee::getAge);
											break;
										}
										// Filter By Department
										case 3:{
											displayCriteriaChoices("Department");
											int choice = readIntFromUser();
											System.out.print("Enter dept: ");
											String dept = readStringFromUser();
											filtered_list = ee.filterByString(filtered_list, choice, dept, Employee::getDepartment);
											break;
										}
										// Filter By Designation
										case 4:{
											displayCriteriaChoices("Designation");
											int choice = readIntFromUser();
											System.out.print("Enter design: ");
											String designation = readStringFromUser();
											filtered_list = ee.filterByString(filtered_list, choice, designation, Employee::getDesignation);
											break;
										}
										// Filter By Reporting To
										case 5:{
											displayCriteriaChoices("ReportingTo");
											int choice = readIntFromUser();
											System.out.print("Enter report: ");
											String reportingTo = readStringFromUser();
											filtered_list = ee.filterByString(filtered_list, choice, reportingTo, Employee::getReprotingToName);
											break;
										}
									}
								break;
							}
							// Update Fields On Filtered List
							case 2:{
								System.out.println(filtered_list);
								displayFieldChoices();
								int fieldChoice= readIntFromUser();
								ee.updateField(filtered_list, fieldChoice, sc);
								System.out.println("Details updated successfully");
								break;
							}
						}
						if(updationPhaseChoice == 2) {
							break;
						}
						System.out.print("1: Add criteria choice\n2: Update: \nEnter Your Choice: ");
						updationPhaseChoice = readIntFromUser();
					}
					break;
				}
				case 3: {
					// Delete Employee
					String replacement_manager_name = null;
					System.out.print("Enter Employee id to delete: ");
					int id = readIntFromUser();
					System.out.print("Enter employee name: ");
					String name = readStringFromUser();
					System.out.print("Enter replacement_manager name: ");
					replacement_manager_name = readStringFromUser();
					ee.deleteEmployee(name, id, replacement_manager_name);
					System.out.println("Deletion successfull");
					break;
				}
				default:
					throw new IllegalArgumentException("Unexpected value: " + operationChoice);
				}
				
			}while(operationChoice < 7);
		} finally{
			sc.close();
		}
	}
}
