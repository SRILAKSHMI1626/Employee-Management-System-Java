package EmployeeManagementSystem;

public class Developer extends Employee implements Bonus {
	private String programminglanguage;
	public Developer(int empId,String name,double salary,
			String programminglanguage) {
		
		super(empId,name,salary);
		this.programminglanguage=programminglanguage;
		
	}
	
	public String getprogramminglanguage() {
		return programminglanguage;
	}
	
	public void setprogramminglanguage(String programminglanguage) {
		this.programminglanguage=programminglanguage;
	}
	
	@Override
	public void displayDetails() {
		System.out.println("-------Developer Deails-----");
		super.displayDetails();
		System.out.println("programming language:"+programminglanguage);
	}
	
	@Override
	public double calculateBonus() {
		return getsalary() *10/100;
	}
	

}
