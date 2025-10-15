package employee_data;
import employee_salary.*;
import employee_type.*;
import java.util.*;
public class Employee {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		do
		{
			System.out.println("enter the employee name::");
			String name=sc.nextLine();
			System.out.println("enter the employee band::");
			char band=sc.nextLine().charAt(0);
			System.out.println("enter the employee degicnation");
			String degicnation=sc.nextLine();
			
			if(degicnation.equalsIgnoreCase("deginer"))
			{
				Deginer ob1 =new Deginer();
				ob1.setName(name);
				ob1.setDegignation(degicnation);
				ob1.setBand(band);
				
			}
			else if(degicnation.equalsIgnoreCase("developer"))
			{
				Developer ob2 =new Developer();
				ob2.setName(name);
				ob2.setDegignation(degicnation);
				ob2.setBand(band);
				
			}
			else if(degicnation.equalsIgnoreCase("Hr"))
			{
				Hr ob3 =new Hr();
				ob3.setName(name);
				ob3.setDegignation(degicnation);
				ob3.setBand(band);
				
			}
			else if(degicnation.equalsIgnoreCase("mannager"))
			{
				Manager ob4 =new Manager();
				ob4.setName(name);
				ob4.setDegignation(degicnation);
				ob4.setBand(band);
				
			}
			else if(degicnation.equalsIgnoreCase("Servicedesk"))
			{
				ServiceDesk ob5 =new ServiceDesk();
				ob5.setName(name);
				ob5.setDegignation(degicnation);
				ob5.setBand(band);
				
			}
			System.out.println("press1 for continue---->>");
			System.out.println("press2 for exit---->>");
			int a=sc.nextInt();
			 if(a==1)
			{
				continue;
			}
			 else
			 {
				 System.exit(0);
			 }
		}while(true);
		

	}

}
