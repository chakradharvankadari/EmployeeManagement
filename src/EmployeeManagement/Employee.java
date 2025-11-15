package EmployeeManagement;

public class Employee {
	int id;
	private String name;
	private int age;
	private String department;
	private String designation;
	private Employee reportingTo;
	
	public void setReportingTo(Employee reportingTo) {
		this.reportingTo = reportingTo;
	}

	public String getReprotingToName(){
		if (this.reportingTo != null) {
			return this.reportingTo.getName();
		} else {
			return "";
		}
	}

	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
	public String getDepartment() {
		return department;
	}
	public String getDesignation() {
		return designation;
	}
	public Employee getReportingTo() {
		return reportingTo;
	}

	Employee(int id, String name, int age, String departement, String designation, Employee reportingTo){
		this.name = name;
		this.id = id;
		this.department = departement;
		this.designation = designation;
		this.reportingTo = reportingTo;
		this.age = age;
	}

	@Override
	public String toString() {
		String rName = "None";
		if(this.reportingTo != null) {
			rName = this.reportingTo.name;
		}
		return this.id+" "+this.name+" "+this.age+" "+this.department+" "+this.designation+" "+rName;
	}

	public void update_name(String s) {
		this.name = s;
	}

	public void update_age(int age) {
		this.age = age;
	}

	public void update_department(String depart) {
		this.department = depart;
	}
	
	public void update_designation(String design) {
		this.designation = design;
	}
	public void update_reporting(Employee e) {
		this.reportingTo = e;
	}
}
