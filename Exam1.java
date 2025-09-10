// exam question && answers
class Exam1
{
	public static void main(String args[])
	{
		String designation="Developer";
		int salary =0;
		if(designation=="Manager")
			salary=70000;
		else if(designation=="Developer")
			salary=50000;
		else if(designation=="Tester")
			salary=40000;
		else
			salary=30000;
		System.out.println(salary);
	}
}

class Exam2
{
	public static void main(String args[])
	{
		int experience=6;
		int bonus=10000;
		if(experience>5)
			System.out.println("Bonus = "+bonus);
		else 
			System.out.println("No Bonus ");
	}
}

class Exam3
{
	public static void main(String args[])
	{
		String designation="Tester";
		int experience=8;
		if(designation=="Developer")
		{
			if(experience>3)
			{
			 	System.out.println("Eligible For Promotion");
			}
		}
	}
}

class Exam4
{
	public static void main(String args[])
	{
		String designation="ester";
		int experience=8,total_salary=0,salary=0,bonus=10000;
		if(designation=="Manager")
			salary=70000;
		else if(designation=="Developer")
			salary=50000;
		else if(designation=="Tester")
			salary=40000;
		else
			salary=30000;
		System.out.println("Basic Salary = "+salary);

		if(experience>5)
		{
			if(designation=="Manager" || designation=="Tester" || designation=="Tester" ||(designation!="Manager" && designation!="Tester" && designation!="Tester"))
			{
				total_salary=salary+bonus;
			}
		}
		System.out.println("Total Salary + Bonus = "+total_salary);
	}
}

class Exam5
{
	public static void main(String args[])
	{
		String location="Metro";
		int city_allowance=5000;
		if(location=="Metro")
		{
			System.out.println(city_allowance);
		}else
		{
			System.out.println("No Allowance");
		}
	}
}


class Exam6
{
	public static void main(String args[])
	{
		String designation="Tester" , location="Metro";
		int experience=8, final_salary=0, salary=0, bonus=10000 , city_allowance=5000;
		if(designation=="Manager")
			salary=70000;
		else if(designation=="Developer")
			salary=50000;
		else if(designation=="Tester")
			salary=40000;
		else
			salary=30000;
		System.out.println("Basic Salary = "+salary);

		if(experience>5)
		{
			if(designation=="Manager" || designation=="Tester" || designation=="Tester" ||(designation!="Manager" && designation!="Tester" && designation!="Tester"))
			{
				final_salary=salary+bonus;
			}
		}
		System.out.println("Salary After Bonus = "+final_salary);

		if(location=="Metro")
		{
			if(designation=="Manager" || designation=="Tester" || designation=="Tester" ||(designation!="Manager" && designation!="Tester" && designation!="Tester"))
			{
				final_salary+=city_allowance;
			}
		}
		System.out.println("Final Salary = "+final_salary);
	}
}
	
class Exam7
{
	public static void main(String args[])
	{
		int experience=4;
		String result=(experience>5)?("Bonus Applicable"):("No Bonus");	
	}
}

class Exam8
{
	public static void main(String args[])
	{
		String designation="Tester" , location="Metro";
		int experience=8, final_salary=0, salary=0, bonus=10000 , city_allowance=5000;
		if(designation=="Manager")
			salary=70000;
		else if(designation=="Developer")
			salary=50000;
		else if(designation=="Tester")
			salary=40000;
		else
			salary=30000;
		System.out.println("Basic Salary = "+salary);

		if(experience>5)
		{
			if(designation=="Manager" || designation=="Tester" || designation=="Tester" ||(designation!="Manager" && designation!="Tester" && designation!="Tester"))
			{
				final_salary=salary+bonus;
			}
		}
		System.out.println("Salary After Bonus = "+final_salary);

		if(location=="Metro")
		{
			if(designation=="Manager" || designation=="Tester" || designation=="Tester" ||(designation!="Manager" && designation!="Tester" && designation!="Tester"))
			{
				final_salary+=city_allowance;
			}
		}
		System.out.println("Final Salary = "+final_salary);
		
		double tax=0;
		if(final_salary>100000)
		{
			tax=10.0/100*final_salary;
		}
		else if(final_salary<=100000 && final_salary>=50000)
		{
			tax=5.0/100*final_salary;
		}
		else
		{
			tax=0;
		}

		
	}
}

class Exam9
{
	public static void main(String args[])
	{
		String gender="Female";
		String designation="Developer";
		if(designation=="Manager" && gender=="Female")
			System.out.println("leadership woman");
	}
}

class Exam10
{
	public static void main(String args[])
	{
		int rating=4;
		if(rating==5)
		{
			System.out.println("Bonus = 15000");
		}
		else if(rating==4)
		{
			System.out.println("Bonus = 10000");
		}
		else if(rating==3)
		{
			System.out.println("Bonus = 5000");
		}
		else
		{
			System.out.println("No bonus");
		}
	}
}

class Exam11
{
	public static void main(String args[])
	{
		String designation="Developer";
		int salary =0;
		if(designation=="Manager")
			salary=70000;
		else if(designation=="Developer")
			salary=50000;
		else if(designation=="Tester")
			salary=40000;
		else
			salary=30000;
		System.out.println(salary);

		int experience=6;
		int bonus=10000, final_salary=0;
		if(experience>5)
			System.out.println("Bonus = "+bonus);
		else 
			System.out.println("No Bonus ");
		
		String location="Metro";
		int city_allowance=10000;
		if(location=="Metro")
		{
			if(designation=="Manager" || designation=="Tester" || designation=="Tester" ||(designation!="Manager" && designation!="Tester" && designation!="Tester"))
			{
				final_salary+=city_allowance;
			}
		}
		System.out.println("Final Salary = "+final_salary);
		
		int rating=4,Performance_Bonus=0;
		if(rating==5)
		{
			Performance_Bonus = 15000;
		}
		else if(rating==4)
		{
			Performance_Bonus = 10000;
		}
		else if(rating==3)
		{
			Performance_Bonus = 5000;
		}
		final_salary+=Performance_Bonus;


		double tax=0;
		if(final_salary>100000)
		{
			tax=10.0/100*final_salary;
		}
		else if(final_salary<=100000 && final_salary>=50000)
		{
			tax=5.0/100*final_salary;
		}
		else
		{
			tax=0;
		}
		
		System.out.println(tax);
		
		final_salary-=tax;
		System.out.println(final_salary);	
	}
}

class Exam12
{
	public static void main(String args[])
	{
		String dept="IT";
		int salary=0;
		if(dept=="IT")
			salary=60000;
		else if(dept=="HR")
			salary=45000;
		else if(dept=="Finance")
			salary=50000;
		else
			salary=35000;
	}
}

class Exam13
{
	public static void main(String args[])
	{
		String designation="Manager", location="Metro";
		int experience=14,bonus=20000;
		if(designation=="Manager" && location=="Metro" && experience>10)
		{
			System.out.println(bonus);
		}
	}
}

class Exam14 
{
	public static void main(String args[])
	{
		int age=70;
		System.out.println(age>55?("Eligible for Retirement Benefit"):("Not Eligible"));
	}
}

class Exam15
{
	public static void main(String args[])
	{
		String gender="female", dept="HR";
		int allowance=3000;
		if(gender=="female" && dept=="HR")
		{
			System.out.println(allowance);
		}
	}
}

class Exam16
{
	public static void main(String args[])
	{
		int salary=55000;
		if(salary>=80000)
			System.out.println("Senior");
		else if(salary>=50000 && salary <=79999)
			System.out.println("Mid Level");
		else
			System.out.println("Junior");
	}
}

class Exam17
{
	public static void main(String args[])
	{
		int age=20, salary=80000;
		if(age>30 && age<50)
		{
			if(salary>40000)
			{
				System.out.println("Eligible for free health insurance");
			}
		}
	}
}

class Exam18
{
	public static void main(String args[])
	{
		String designation="Manager";
		int sal=0;
		System.out.println((designation=="Manager")?(5000):((designation=="Developer")?(3000):(designation=="Tester")?(2000):(1000)));	
	}
}

class Exam19
{
	public static void main(String args[])
	{
		String dept="sales";
		int salary=0;
		switch(dept)
		{
			case "IT":
				salary=4000;System.out.println(salary);break;
			case "HR":
				salary=3000;System.out.println(salary);break;
			case "Finance":
				salary=3500;System.out.println(salary);break;
			case "Sales":
				salary=2000;System.out.println(salary);break;
			default:
				salary=1000;System.out.println(salary);break;
			
		}
	}
}

class Exam20
{
	public static void main(String args[])
	{
		char c='d';
		if(c>='A' && c<='Z'){
		if(c=='A' || c=='E' || c=='I' || c=='O' || c=='U')
		{
			System.out.println("Capital Vowels");
		}else 
		{
			System.out.println("Capital Consonants");
		}}
		else if(c>='a' && c<='z'){
		if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u')
		{
			System.out.println("Small Vowels");
		}
		else 
		{
			System.out.println("Small Consonants");
		}}
		else if(c>='0' && c<='9')
			System.out.println("Digits");
		else if(c==' ')
			System.out.println("Space");
		else
			System.out.println("Symbols");
	}
}