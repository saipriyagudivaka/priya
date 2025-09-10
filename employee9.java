
import java.util.*;
class employee9
{
	public static void main(String args[])	
	{
	 Scanner sc = new Scanner(System.in);
	 System.out.println("Enter department :");
	 String department =sc.nextLine();
	
	 int finalsalary =0;

	 if(department.equals("IT"))
		finalsalary=60000;

	 else if(department.equals("HR"))
		finalsalary=45000;

	 else if(department.equals("finance"))
		finalsalary=50000;

 	 else if(department.equals("others"))
		finalsalary=35000;

	 System.out.println("Finalsalary :" +finalsalary);
	}
}

//
class employee10
{
	public static void main(String args[])	
	{
	 Scanner sc = new Scanner(System.in);
	 System.out.println("Enter department :");
	 String department =sc.nextLine();
	 System.out.println("Enter working :");
	 String working =sc.nextLine();
	 System.out.println("Enter exp :");
	  int exp=sc.nextInt();

		int bonus=0;

	if(department.equals("manager"))
	  if(exp>10 && working.equals("metro"))
	    
		bonus=20000;

	 else
	   System.out.println("no bonus");
	   	
		
	   System.out.println(bonus);
	}
}
			
// department allowance

class employe11 
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter department");

		String department=sc.nextLine();
		
		switch(department)
		{
		case "it": System.out.println("here  it department allowance is 4000 ");break;
		case "hr": System.out.println("here  hr department allowance is 4000 ");break;
		case "finance": System.out.println("here finance department allowance is 4000 ");break;
		case "sales": System.out.println("here  sales department allowance is 4000 ");break;
		case "others": System.out.println("here other department allowance is 1000");break;
		default:System.out.println("no allowance");
		sc.close();
		}
	}
}

//
class employe12
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Exeperiment:");

		int exp =sc.nextInt();
		
		String dep="manager";
		String loc="metrocity";


		if(exp>10 && dep.equals("manager") && loc.equals("metrocity"))
		{
			System.out.println("special bonus : 20000");
		}
	}
}

//
class employe13
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Age:");

		int age =sc.nextInt();
		
		if(age > 55)
		
			System.out.println("Eligiable for Retirement benefit");
		else
			System.out.println("Not Eligiable");
		
	}
}

//

class employe14
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Gender:");

		char gen =sc.next().charAt(0);
		
		String dep="HR";


		if(gen=='F' && dep.equals("HR"))
		
			System.out.println("gender based allowance  3000");
		else
			System.out.println("no gender based allowance");
	}
}

//

class employe15
{
	public static void main(String args[])	
	{
	 Scanner sc = new Scanner(System.in);
	 System.out.println("Enter salary :");
	 int salary =sc.nextInt();
	

	 if(salary>=80000)
		
		System.out.println("senior");

	 else if(salary>=50000 && salary<=79999)
		
		System.out.println("mid-level");

	 else if(salary<50000)
		
		System.out.println("junior");

 	}
}

//

class employe16
{
	public static void main(String args[])	
	{
	 Scanner sc = new Scanner(System.in);

	 System.out.println("Enter age :");

	 int age =sc.nextInt();
	 int salary = 50000;

	 if(age>30 && age<50)
	 {
		if(salary>40000)
			
		System.out.println("Eligiable for free health insurence");

		else
		
		System.out.println("not eligiable for insurence");
	}
	}
}	



		














		
