package employee_type;
import employee_salary.*;
public class ServiceDesk {
    private String name;
    private String degignation;
    private double salary;
    private char band;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDegignation() {
		return degignation;
	}
	public void setDegignation(String degignation) {
		this.degignation = degignation;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public char getBand() {
		return band;
	}
	public void setBand(char band) {
		this.band = band;
	}
    public void employee_details()
    {
    	AssignSalary ob= new AssignSalary();
    	salary=ob.getSalary(degignation);
    	Incrsalary ob1=new Incrsalary();
    	salary=ob1.getIncrement(salary, band);
    	
    	System.out.println("ServiceDesk details---------->>>>> ");
    	System.out.println("name = "+name+" degicnation = "+degignation+" salary = "+salary+" band = "+band);
    }
    
}

