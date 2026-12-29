package EmployeeManagementSystem;

public class Employee  {
	private int empId;
	private String name;
	private double salary;
	public Employee(int empId,String name,double salary) {
		this.empId=empId;
		this.name=name;
		this.salary=salary;
		}
	public int getempid() {
		return empId;
	}
	public void setempId(int empId) {
		this.empId=empId;
	}
	public String getname() {
		return name;
	}
	public void setname(String name) {
		this.name=name;
	}
	public double getsalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary=salary;
	}
	public void displayDetails() {
		System.out.println("Employee Id:"+ empId);
		System.out.println("Employee Name:"+ name);
		System.out.println("Employee salary:"+salary);
		
	}

}
