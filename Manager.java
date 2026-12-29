package EmployeeManagementSystem;

public class Manager extends Employee implements Bonus {
	private int teamSize;
	public Manager(int empId,String name,double salary,int teamSize){
		super(empId,name,salary);
		this.teamSize=teamSize;
		
	}
	public int getTeamSize() {
		return teamSize;
	}
	public void setTeamSize(int teamSize) {
		this.teamSize=teamSize;
	}
	@Override
	public void displayDetails() {
		System.out.println("-------Managet Deails-----");
		super.displayDetails();
		System.out.println("TeamSize:"+teamSize);
	}
	@Override
	public double calculateBonus() {
		return getsalary() *20/100;
	}
	

}
