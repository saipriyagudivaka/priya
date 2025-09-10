//Question paper
import java.util.Scanner;
class employee
{
	public static void main(String args[])	
	{
	  int experience =6;
	  
	 System.out.println((experience>5)?("Bonus is applicable"):("No Bonus"));
	}
}

//

class printing
{
	public static void main(String args[])
	{
	char ch ='*';

	if(ch>='A'&&ch<='Z')
	{	
	   if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
		System.out.println("capital vowel");
	   else
		System.out.println("capital consonent");
	}
	else if(ch>='a'&&ch<='z')
	{
	   if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
		System.out.println("small vowel");
	   else
		System.out.println("small consonent");
	}
	else if(ch>='0'&&ch<='9')
		System.out.println("number");
	else if(ch==' ')
		System.out.println("space");
	else
		System.out.println("symbol");
	}
}

//
class employee1
{
	public static void main(String args[])	
	{
	 Scanner sc=new Scanner(System.in);
	 System.out.println("Enter salary :");
	  int salary =sc.nextInt();
	  int bonus = 10000;
	  int exp=8;
	  
	if(salary>=70000 && exp>5)
		System.out.println("Manager" );

	else if(salary>=50000 && exp>5)
		System.out.println("developer");

	else if(salary>=40000 && exp>5)
		System.out.println("tester");
	
	else
		System.out.println("other");

		int totalsalary= salary +bonus;
		System.out.println("Totalsalary  : " + totalsalary);

	sc.close();
	}
}


//

class employee2
{
	public static void main(String args[])	
	{
	 Scanner sc=new Scanner(System.in);
	 System.out.println("Enter experience :");
	  int exp =sc.nextInt();
	 int bonus = 10000;
	if(exp>5)
	
	 System.out.println("Bonus :" + bonus);

	else
	
	 System.out.println("no bonus");
	}
}
//
class employee3
{
	public static void main(String args[])	
	{
	 Scanner sc=new Scanner(System.in);

	 System.out.println("Enter experience :");

	    int exp =sc.nextInt();
	    String designation = "developer";

	      if(exp>3&&designation=="developer")
	
	      System.out.println("Eligiable for promotion");

	}
}

//
class employee4
{
	public static void main(String args[])
	{
	 Scanner sc=new Scanner(System.in);

	 System.out.println("Enter city:");

	    String location =sc.next();

	if(location.equals("metrocity"))
		System.out.println("He got 5000 city allowance");
	else
		System.out.println("No allowance");
	}
}
//

class employee5
{
	public static void main(String args[])	
	{
	 Scanner sc=new Scanner(System.in);
	 System.out.println("Enter salary :");
	 int salary =sc.nextInt();
  		int tax=0;
		int finalsalary;

	if(salary>100000)

		tax =(int)(salary*0.10);

	else if(salary>500000 && salary<=100000)

		tax =(int)(salary*0.05);
	else
		tax=0;

		int totalsalary= salary +tax;
		
		finalsalary = salary-tax;

		System.out.println("Salary entered: " + salary);
       	        System.out.println("Tax deducted : " + tax);
		System.out.println("Finalsalary  : "+finalsalary  );

	sc.close();

	}
}
//

class employee6
{
	public static void main(String args[])	
	{
	 Scanner sc=new Scanner(System.in);
	 System.out.println("Enter Employetype :");
	 String employetype =sc.nextLine();
	 char gender = 'F';
	
	  if(gender=='F' && employetype.equals("manager"))
		System.out.println("Leadership Women");
	   else
                System.out.println("no");
	}
}

//

class employee7
{
	public static void main(String args[])	
	{
	 Scanner sc=new Scanner(System.in);
	 System.out.println("Enter rating :");
	 int rating =sc.nextInt();
	
	int perbonus=0;
	if(rating==5)
	  perbonus=15000;
	else if(rating==4)
	  perbonus=10000;
	else if(rating==3)
	 perbonus=5000;
	else
	 System.out.println("No bonus");
	if(perbonus > 0)

	System.out.println("performance bonus :" + perbonus);

	sc.close();	

	}
}

//

class employee8
{
	public static void main(String args[])	
	{
	 Scanner sc=new Scanner(System.in);
	 System.out.println("Enter salary :");
	 int basicsalary =sc.nextInt();

	 String name="priya";
	 String desig="developer";
	 int exp =4;
	 String loc ="hybd";
	 int rat = 4;

	 int bonus=10000;
	 int cityallowance = 5000;
	 int perfomancebonus = 5000;
	 int tax= 10000;
	 int finalsalary =0;

	 if(basicsalary>=50000 && name.equals("priya") && desig.equals("developer")&&rat>=4&&loc.equals("hybd"))
	 
	 {
	  finalsalary=basicsalary+bonus+cityallowance+perfomancebonus-tax;
	 }
	 else
	 {
	 System.out.println("Salary less than 50000");
         }
	 System.out.println(finalsalary + " ");
	}
}
	
	
//





























