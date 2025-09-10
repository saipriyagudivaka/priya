//swithhcase
import java .util.*;
class case1
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");

		int number=sc.nextInt();
		
		switch(number)
		{
		case 1: System.out.println("here we are in case 1");break;
		case 2: System.out.println("here we are in case 2");break;
		case 3: System.out.println("here we are in case 3");break;
		case 4: System.out.println("here we are in case 4");break;
		case 5: System.out.println("here we are in case 5");break;
		case 6: System.out.println("here we are in case 6");break;	
		case 7: System.out.println("here we are in case 7");break;
		default:System.out.println("here we are in default");
		sc.close();
		}
	}
}

//

class case2
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter week");

		int week=sc.nextInt();
		
		switch(week)
		{
		case 1: System.out.println("here we are in  monday");break;
		case 2: System.out.println("here we are in  tuesday");break;
		case 3: System.out.println("here we are in  wednesday");break;
		case 4: System.out.println("here we are in  thursday");break;
		case 5: System.out.println("here we are in  friday");break;
		case 6: System.out.println("here we are in  saturday");break;	
		case 7: System.out.println("here we are in  sunday");break;
		default:System.out.println("here we are in default");
		sc.close();
		}
	}
}

// only switch case we have to declare int,char,short,String,byte  these are the datatypes only except

class case3
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");

		 int number=sc.nextInt();
		
		switch(number)
		{
		case 1: System.out.println("here we are in  monday");break;
		case 2: System.out.println("here we are in  tuesday");break;
		case 3: System.out.println("here we are in  wednesday");break;
		case 4: System.out.println("here we are in  thursday");
		case 5: System.out.println("here we are in  friday");
		case 6: System.out.println("here we are in  saturday");	
		case 7: System.out.println("here we are in  sunday");
		default:System.out.println("here we are in default");
		sc.close();
		}
	}
}

//

class case4
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter month");
		
		String month= sc.nextLine();
	     
		switch(month)
		{
		case "jan":System.out.println("january");break;
		case "feb":System.out.println("febuary");break;
		case "mar":System.out.println("march");break;
		case "apr":System.out.println("april");break;
		case "may":System.out.println("may");break;
		case "jun":System.out.println("june");break;
		case "jul":System.out.println("july");break;
		case "aug":System.out.println("august");break;
		case "sep":System.out.println("september");break;
		case "oct":System.out.println("october");break;
		case "nov":System.out.println("november");break;
		case "dec":System.out.println("december");break;
		}
	}
}
		








