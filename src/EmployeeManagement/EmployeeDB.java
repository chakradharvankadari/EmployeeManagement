package EmployeeManagement;
import java.util.*;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
public class EmployeeDB {
	HashMap<String, Employee> employeeDB;
	public EmployeeDB() {
		this.employeeDB = new HashMap<String, Employee>();
		this.employeeDB.put("Sriram", new Employee(1, "Sriram", 45, "Management" , "CEO", null));
		this.employeeDB.put("Mukund", new Employee(2, "Mukund", 42, "HR" , "HR Manager", this.employeeDB.get("Sriram")));
		this.employeeDB.put("Sebastian", new Employee(3, "Sebastian", 38, "Finance" , "Finance Manager", this.employeeDB.get("Sriram")));
		this.employeeDB.put("Aashritha", new Employee(4, "Aashritha", 32, "Product Management" , "Dev Manager", this.employeeDB.get("Sriram")));
		this.employeeDB.put("Mohammad Rafi", new Employee(5, "Mohammad Rafi", 35, "HR" , "HR Lead", this.employeeDB.get("Mukund")));
		this.employeeDB.put("Anjali Kumar", new Employee(6, "Anjali Kumar", 29, "HR" , "HR Associate", this.employeeDB.get("Mohammad Rafi")));
		this.employeeDB.put("Joseph", new Employee(7, "Joseph", 40, "Finance" , "Finance Associate", this.employeeDB.get("Sebastian")));
		this.employeeDB.put("Ramachandra", new Employee(8, "Ramachandra", 27, "Product Development" , "Tech Lead", this.employeeDB.get("Aashritha")));
		this.employeeDB.put("Abhinaya Shankar", new Employee(9, "Abhinaya Shankar", 23, "Product Development" , "System Developer", this.employeeDB.get("Ramachandra")));
		this.employeeDB.put("Imran Khan", new Employee(10, "Imran Khan", 28, "Product Testing" , "QA Laed", this.employeeDB.get("Ramachandra")));
	}
	
	public void displayAll() {
		System.out.println("---------------------------------------------\nEmployees Details:\n");
		for(Entry<String, Employee> e : this.employeeDB.entrySet()) {
			System.out.println(e.getValue().toString());
		}
		System.out.println("---------------------------------------------");
	}
	public Boolean deleteEmployee(String name, int id, String replacement_manager_name) {
		Employee replacement_manager_object = null;
		if(replacement_manager_name != null) {
			for(Entry<String, Employee> e : this.employeeDB.entrySet()) {
				if(e.getKey().equals(replacement_manager_name)) {
					replacement_manager_object = e.getValue();
				}
			}
		}
		if(replacement_manager_object == null) {
			System.out.println("Replacement manager not given or Not available. So assigning to immediate Hierarchy...");
			replacement_manager_object = this.employeeDB.get(name).getReportingTo();
		}
		for(Entry<String, Employee> e : this.employeeDB.entrySet()) {
			if(e.getValue().getReportingTo() != null && e.getValue().getReportingTo().getName().equals(name)) {
				Employee temp = e.getValue();
				temp.setReportingTo(replacement_manager_object);
			}
		}
		this.employeeDB.remove(name);
		return true;
	}
	public ArrayList<Employee> getEmployeesList(){
		ArrayList<Employee> employeesList = new ArrayList<Employee>();
		for(Entry<String, Employee> employee : this.employeeDB.entrySet()) {
			employeesList.add(employee.getValue());
		}
		return employeesList;
	}

	// Filter By String - Method

	public ArrayList<Employee> filterByString(ArrayList<Employee> list, int choice, String value, Function<Employee, String> fieldAccessor){
		Predicate<Employee> condition;
		switch (choice) {
			case 1: {
				// Equals
				condition = emp -> fieldAccessor.apply(emp).equalsIgnoreCase(value);
				break;
			}
			case 2: {
				// Not Equals
				condition = emp -> !fieldAccessor.apply(emp).equalsIgnoreCase(value);
				break;
			}
			case 3: {
				// StartsWith
				condition = emp -> fieldAccessor.apply(emp).toLowerCase().startsWith(value.toLowerCase());
				break;
			}
			case 4: {
				// EndsWith
				condition = emp -> fieldAccessor.apply(emp).toLowerCase().endsWith(value.toLowerCase());
				break;
			}
			case 5: {
				condition = emp -> fieldAccessor.apply(emp).toLowerCase().contains(value.toLowerCase());
				break;
			}
			default :
				throw new IllegalArgumentException("Unexpected choice value: " + choice);
		}

		return list.stream().filter(condition).collect(Collectors.toCollection(ArrayList::new));
	}

	public ArrayList<Employee> filterByNumber(ArrayList<Employee> list, int choice, int value, Function<Employee, Integer> fieldAccessor){
		Predicate <Employee> condition;
		switch (choice) {
			case 1:{
				// Less Than
				condition = emp -> fieldAccessor.apply(emp) < value;
				break;
			}
			case 2:{
				// Greater Than
				condition = emp -> fieldAccessor.apply(emp) > value;
				break;
			}
			case 3:{
				// Equal To
				condition = emp -> fieldAccessor.apply(emp) == value;
				break;
			}
			case 4: {
				// Not Equal to
				condition = emp -> fieldAccessor.apply(emp) != value;
				break;
			}
			default :
				throw new IllegalArgumentException("Unexpected choice value: " + choice);
		}
		return list.stream().filter(condition).collect(Collectors.toCollection(ArrayList::new));
	}

	

	public void updateField(ArrayList<Employee> list, int field_choice, Scanner sc ) {
		int age = 0;
		String name = null;
		if(field_choice == 2) {
			System.out.print("Enter age Val: ");
			age = Integer.parseInt(sc.nextLine());
		}else {
			System.out.println("Enter value: ");
			name = sc.nextLine();
		}
		for(int i = 0; i < list.size(); i++) {
			switch (field_choice) {
			case 1: {
				list.get(i).update_name(name);
				break;
			}
			case 2:
			{
				list.get(i).update_age(age);
				break;
			}
			case 3: {
				list.get(i).update_department(name);
				break;
			}
			case 4: {
				list.get(i).update_designation(name);
				break;
			}
			case 5: {
				Employee empObj = this.employeeDB.get(name);
				list.get(i).update_reporting(empObj);
				break;
			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + field_choice);
			}
		}
	}
}
