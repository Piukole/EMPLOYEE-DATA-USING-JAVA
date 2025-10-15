package employee_salary;


public class Incrsalary {
	public double getIncrement(double salary, char band)
	{
		if(band=='A')
		{
			return (salary+(0.1*salary));
		}
		else if(band=='B')
		{
			return (salary+(0.07*salary));
		}
		else if(band=='C')
		{
			return (salary+(0.04*salary));
		}
		else if(band=='D')
		{
			return (salary+(0.01)*salary);
		}
		else if(band=='E')
		{
			return (salary-(0.03)*salary);
		}
		return 0;
	}

}

