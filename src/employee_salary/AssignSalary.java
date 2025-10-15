package employee_salary;

public class AssignSalary {

	public double getSalary(String degicnation)
	
	{
		if(degicnation.equalsIgnoreCase("deginer"))
		{
			return 300000;
		}
		else if(degicnation.equalsIgnoreCase("developer"))
		{
			return 400000;
		}
		else if(degicnation.equalsIgnoreCase("HR"))
		{
			return 500000;
		}
		else if(degicnation.equalsIgnoreCase("mannager"))
		{
			return 800000;
		}
		else if(degicnation.equalsIgnoreCase("serviceDesk"))
		{
			return 200000;
		}
		return 0;
	}
	
}
