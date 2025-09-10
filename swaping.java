
//using arthmetic operations
import java.util.Scanner;
class swaping
{
	public static void main(String args[])
	{
	int n1=2,n2=4;
	
	 System.out.println("n1 = " +n1 +" " + "n2=" + n2);

	 n1=n1+n2;
	 
 	 n2=n1-n2;

	 n1=n1-n2;
	
	 System.out.println("n1 = " +n1 + " " + "n2=" + n2);
	}
}
// without using arthmeticoperations

class swaping1
{
	public static void main(String args[])
	{
	int n1=2,n2=4,n3;
	
	n3 =n1;
	
	n1=n2;

	n2=n3;
	
	System.out.println("n1 = " + n1 + " " + " n2 =" + n2 );
	}
}
	
// print thier sum,product,division,modulus

class sums
{
	public static void main (String args[])
	{
	int n1 =4,n2=4;
	System.out.println(n1+n2);
	System.out.println(n1-n2);
	System.out.println(n1*n2);
	System.out.println(n1/n2);
	System.out.println(n1%n2);
	}
}



//

class printing
{
	public static void main (String args[])
	{
	System.out.println("Learn Programming..build abetter future");

	System.out.println("Learn Programming/build abetter future");
	}
}



// calculate total and percentage


class student
{
	public static void main (String args[])
	{
	int rollnumber =64;
	String name= "priya";
	char ch= 'A';
	String email ="Sai@gmail.com";
	int m1=10,m2=30,m3=40;
	int total =m1+m2+m3;
	double max_marks = 150;
  	double percentage = total/max_marks*100;
	
	System.out.println("Total :" + total);
	System.out.println("Percentage :" +percentage );
	}
}	

//

class product
{
	public static void main (String args[])
	{
	int product_code = 2;
	String name= "pens";
	int  price= 50;
	int quantity = 4;
	int total_amount=price*quantity;
	double discount =total_amount*7.5/100;

	System.out.println("TotalAmount : "  + total_amount);
	System.out.println("TotalAmount : "  + discount);
	}
}

// Employe salary details
 
class employe
{
	public static void main(String args[])
	{
	int id = 2;
	String name ="priya";
	int basic_salary = 50000;

	double traval_allowance =basic_salary*11.5/100;

	double dearness_allowance =basic_salary*3.5/100;

	double hra_allowance =basic_salary*15.5/100;

	double total_salary=basic_salary+ traval_allowance+ dearness_allowance+hra_allowance;

	double CGST = 9.0/100*total_salary;

	double SGST = 9.0/100*total_salary;

	double GST =CGST+SGST;
	
	double final_salary=GST+total_salary;

	System.out.println("Travel Allowance : " + traval_allowance);
	System.out.println("Dearness Allowance : " + dearness_allowance);
	System.out.println("Hra Allowance : " + hra_allowance);
	System.out.println("Total salary : " + total_salary);
	System.out.println("CGST is : " + CGST);
	System.out.println("SGST is : " + SGST);
	System.out.println("GST is : " + GST);
	System.out.println("Final salary is : " + final_salary);

	}
}

// squares&&cubes

class squares
{
	public static void main(String args[])
	{
	int num=3;

	double d=Math.pow(num,2);

	double d1=Math.pow(num,3);

	System.out.println("Square is :" + d );
	System.out.println("cube is :" + d1);
	}
}

// average of numbers

class average
{
	public static void main(String args[])
	{
	int n1=3,n2=2,n3=4;
	
	double avg_number = (n1+n2+n3)/3;

	System.out.println(" Average of three numbers : " + avg_number);
	}
}

//convrt hours to minutes

class hours
{
	public static void main(String args[])
	{
	int minutes =25,seconds=160,hour=2;
	double min_sec = minutes*60;
	double sec_min =seconds/60.0;
	double hour_min=hour*60;
	double min_hour=hour/60.0;
	System.out.println(min_sec);
 	System.out.println(sec_min);
	System.out.println(hour_min);
	System.out.println(min_hour);
	}
}
// greatest of two numbers
class greatestoftwo
{
	public static void main(String args[])
	{
	 int n1=89,n2=93;
	if(n1>n2)
	{
		System.out.println("Greatest number : " + n1);
	}
	else
	{
		System.out.println("Greatest number :" + n2);
	}
	}
}

//smallest of two numbers

class smallestoftwo
{
	public static void main(String args[])
	{
	 int n1=89,n2=93,n3=78;
	if(n1<n2 && n1<n3)
	{
		System.out.println("smallest number : " + n1);
	}
	else if(n2<n3)
	{
		System.out.println("smallest number :" + n2);
	}else{
		System.out.println("smallest number : " + n3);
	}
	}
}

// number +ve or -ve or zero

class compare
{
	public static void main(String args[])
	{
	 int n1=89;
	if(n1>0)
	{
		System.out.println("+ve number : " + n1);
	}
	else if(n1<0)
	{
		System.out.println("-ve number :" + n1);
	}else{
		System.out.println(" it is zero : " + n1);
	}
	}
}

// checking alphabet number or zero  or symbol
class check
{
	public static void main(String args[])
	{
	 char ch ='@';
	if(ch>'0')
	{
		System.out.println("numbers : " + ch);
	}
	else if(ch>='A' && ch<='Z')
	{
		System.out.println("Alphabet letter :" + ch);
	}else{
		System.out.println("Symbol : " + ch);
	}
	}
}

//upper case,lower case number or symbol

class checking
{
	public static void main(String args[])
	{
	 char ch ='D';
	
	if(ch>='a' && ch<='z')
	
		System.out.println("lower letter : " + ch);
	
	else if(ch>='A' && ch<='Z')
	
		System.out.println("upper letter :" + ch);
	else if(ch>'0' && ch<='9')
	
		System.out.println("numbers : " + ch);
	else
	
		System.out.println("Symbol : " + ch);
	
	}
}


// Vowel or consonent

class checking1
{
	public static void main(String args[])
	{
	 char ch ='j';
	 if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
	 
		System.out.println("Vowels : " + ch);
	 else
	 	System.out.println("consonent : " + ch);
	 }
}
	
// space or null

class checking2
{
	public static void main(String args[])
	{
	 char ch ='\00';
	 if(ch=='\00')
	 
		System.out.println("it is a null value : " + ch);
	 else
		System.out.println("space value ");
	
	}
}	 

// eligible for voting

class checking3
{
	public static void main(String args[])
	{
	 int n1=19;
	 String nationality = "indian";
	  if(n1>=18 && nationality=="indian")
	  	System.out.println("Allow to voting");
	  else
		System.out.println("Not eligiable");
	}
}

//eligiable for drive
class checking4
{
	public static void main(String args[])
	{
	 int marks=90;
	 int attendance=70;
	 if(marks>=60 && attendance>=75)
		System.out.println("eligiable for drive");
	 else
		System.out.println("not eligiable for voting");
	}
}
//upper to lower && lower to upper
class checking5
{
	public static void main(String args[])
	{
	 char ch ='J';
	if(ch>='A' &&ch<='Z')
	{
		ch=(char)(ch+32);
		System.out.println("lower case :"+ch);
	}
	if(ch>='a' &&ch<='z')	
	{
		ch=(char)(ch-32);
		System.out.println("upper case :"+ch);
	}
	
	}
}

// if the number is singlenumber or twodigitnumber or threedigitnumber


class checking6
{
	public static void main(String args[])
	{
	int n1=39;
	if(n1>=0 && n1<=9)
	
		System.out.println("single digit number:"+n1);
	
	else if(n1>=10 && n1<=99)	
	
		System.out.println("two digit number :"+n1);

	else if(n1>=100 && n1<=999)
	
		System.out.println("three digit number :"+n1);

	}
}

//print the month

class checking7
{
	public static void main(String args[])
	{
	 int month=7; 
	 switch(month)
	 {
	case 1:
		System.out.println("january");
		break;
	case 2:
		System.out.println("february");
		break;
	case 3:
		System.out.println("march");
		break;
	case 4:
		System.out.println("april");
		break;
	case 5:
		System.out.println("may");
		break;
	case 6:
		System.out.println("june");
		break;
	case 7:
		System.out.println("july");
		break;
	case 8:
		System.out.println("august");
		break;
	case 9:
		System.out.println("september");
		break;
	case 10:
		System.out.println("october");
		break;
	case 11:
		System.out.println("november");
		break;
	case 12:
		System.out.println("december");
		break;
	}
	}
}

// print the week

class checking8
{
	public static void main(String args[])
	{
	 int week=7; 
	 switch(week)
	 {
	case 1:
		System.out.println("monday");
		break;
	case 2:
		System.out.println("tuesday");
		break;
	case 3:
		System.out.println("wednesday");
		break;
	case 4:
		System.out.println("thursday");
		break;
	case 5:
		System.out.println("friday");
		break;
	case 6:
		System.out.println("saturday");
		break;
	case 7:
		System.out.println("sunday");
		break;
	}
	}
}

// print +ve or -ve

class checking9
{
	public static void main(String args[])
	{
	 int n1=23;
	 if(n1>=0)
		System.out.println("+ve number : " + n1);
	 else if(n1<=0)
		System.out.println("-ve number : " + n1);
	}
}
// even or odd

class print1
{
	public static void main(String args[])
	{
	 int n1=678;
	 if(n1%2==0)
		System.out.println("evennumber : " + n1);
	 else 
		System.out.println("odd number : " + n1);
	}
}

// eligiable for vote or not

class print2
{
	public static void main(String args[])
	{
	 int n1=20;
	 if(n1>=18)
		System.out.println("eligiable for voting: " + n1);
	 else 
		System.out.println("not eligiable for voting: " + n1);
	}
}
// two number are equal or not

class print3
{
	public static void main(String args[])
	{
	 int n1=10,n2=20;
	 if(n1==n2)
		System.out.println("The number is equal " );
	 else 
		System.out.println("The number is not equal ");
	}
}

// if a number is divisiable by another number

class print4
{
	public static void main(String args[])
	{
	 double n1=100,n2=20;
	 if(n1%n2==0)
		System.out.println(n1 + " is divisible by " + n2);
	 else 
		System.out.println(n1 + " is not  divisible " + n2);
	}
}
// check if a number  divisible by 10 or not

class print5
{
	public static void main(String args[])
	{
	 double n1=18;
	 if(n1%10==0)
		System.out.println(n1 + " is divisible by " + 10);
	 else 
		System.out.println(n1 + " is not  divisible " + 10);
	}
}
// check if anumber is multiple of 10

class print6
{
	public static void main(String args[])
	{
	 double n1=1;
	 if(n1%10==0)
		System.out.println(n1 + " is multiple by " + 10);
	 else 
		System.out.println(n1 + " is not  multiple by " + 10);
	}
}
// check if a number is greater than 53

class print7
{
	public static void main(String args[])
	{
	 Scanner sc = new Scanner(System.in);

	 System.out.println("Enter the number :  ");

	 int n1=sc.nextInt();

	 if(n1>53)
		System.out.println(n1 + " greater than 53");
	 else 
		System.out.println(n1 + " less than 53");
		
		sc.close();
	}
}

// check weather 2 strings equal or not

class print8
{
	public static void main(String args[])
	{
	 Scanner sc = new Scanner(System.in);

	 System.out.println("Enter the word1 :  ");
	 String  w1=sc.next();

	 System.out.println("Enter the word2 :  ");
	 String  w2=sc.next();

	 if(w1.equals(w2))
		System.out.println(w1 + " is equal to " +  w2);
	 else 
		System.out.println(w1 + "is not equal to " +  w2);
		
		sc.close();
	}
}

// check if acharacter is equal or not

class print9
{
	public static void main(String args[])
	{
	 Scanner sc = new Scanner(System.in);

	 System.out.println("Enter the character :  ");
	 char  c =sc.next().charAt(0);
	  if(c=='c')
		System.out.println(" " + c + " Both are equal");
	  else
		System.out.println("Not equall");
		sc.close();
	}
}
//check if anumber is square of another number


class print10
{
	public static void main(String args[])
	{
	 Scanner sc = new Scanner(System.in);

	 System.out.println("Enter the number1 :  ");
	 int  n1 =sc.nextInt();

	 System.out.println("Enter the number2 :  ");
	 int  n2 =sc.nextInt();

	  if(n1==n2*n2)
		System.out.println(n1 + "number is square of  number" + n2);
	  else
		System.out.println(n1 + "number is not square of number " + n2);
		sc.close();
	}
}

//single digit or double digit or 3rd digit

class print11
{
	public static void main(String args[])
	{
	int num= 16;

	if(num>=10 && num<=99)
	{
		if(num%2==0)
		{
			System.out.println("it is a even 2 digit number");
	
		}else{
			System.out.println("it is odd 2 digit number");
		}
	}
	else
	{
		double n1= Math.sqrt(num);
		if(n1==num)
		{
			System.out.println("It is a perfect Square");
		}
		else{
			System.out.println(" not a perfect square");
		}
	}
	}
}


////single digit or double digit or 3rd digit

class print13
{
	public static void main (String args[])
	{
	int num=45;
	if(num>=0 && num<=9)
	{
	 System.out.println("it is single digit");
	}else if(num>=10 && num <=99)
	{
	  System.out.println("it is a 2 digit number");
	}else if(num>=100 && num<=999)
	{
	 System.out.println("it is a 3 digit number ");
	}else
	{
	System.out.println("It is more than 3 digit number ");
	}
	}
}


// student application


class print14
{
	public static void main (String args[])
	{
	String name = "sai";
	int m1=10,m2=13,m3=14,m4=16;
	int total_marks	=m1+m2+m3+m4;
	double p =total_marks/80.0*100;

	if(p>=35 && p<=50)
	{
	 System.out.println("third class");
	}else if(p>=51 && p<=60)
	{
	  System.out.println("second class");
	}else if(p>=61 && p<=80)
	{
	 System.out.println(" first class");
	}else if(p>=81)
	{
	System.out.println(" distintion");
	}else
	System.out.println("fail");
	}
}

// product application

class print15
{
	public static void main (String args[])
	{
	String product = "pens";
	int quantity = 2;
	int cost = 1000;
	double total_bill = cost*quantity;
	double final_bill;
	double discount;
	if(total_bill>=1000 && total_bill<=2000)

		discount=10/100.0*total_bill;

	else if(total_bill>2000 && total_bill<=3000)

		discount=20/100.0*total_bill;

	else if(total_bill>3000 && total_bill<=4000)

		discount=30/100.0*total_bill;

	else if(total_bill>4000 && total_bill<=5000)

		discount=40/100.0*total_bill;

	else if(total_bill>5000)

		discount=55/100.0*total_bill;

	else 
		discount=5/100.0*total_bill;

	final_bill=total_bill-discount;
	System.out.println(final_bill);
	}
}

// student apllication

class student1
{
	public static void main (String args[])
	{
	int roll_number=23;
	String name = "sai";
	String section ='A';
	String email="sai@gmail.com";
	int m1=40,m2=30,m3=30;
	int total_marks	=m1+m2+m3;
	double p =total_marks/150.0*100;

	double fee=100000;
	double scholarship;
	double donation;
	double total_fees;
	
	double CGST 
	double SGST 
	
	
	if(roll_number<=100)
		
		System.out.println("old admission");
	else
		System.out.println("new admission");

	if(m1<=35||m2<=35||m3<=35)
	
	 	System.out.println("FAlid in one subject");
	
	else 
		System.out.println("passed all subjects");

	if(section=='B')
	{
		section="A";	

		System.out.println("Upadated to A section : "+ section);
	}
	else
	{
	 	System.out.println("same section");
	if(p>80)
	{
		scholarship=10/100*fees;
		donation=0;	
		section="cream";
	}
	else
	{
		scholarship=0;
		donation=5000;
	}
	

		total_fees=fees+scholarship+donation;
		CGST=5.0/100*total_fees;
		SGST=5.0/100*total_fees;
		GST=CGST+SGST;
		final_fee= total_fees+gst;

		System.out.println("CGST is :" + CGST);
		System.out.println("SGST is :" + SGST);
		System.out.println("Final Amount to Pay: " + (total_fees + CGST + SGST));
	}
}


//


class student2
{
	public static void main (String args[])
	{
	int roll_number=23;
	String name = "sai";
	char section ='A';
	String email="sai@gmail.com";
	int m1=40,m2=30,m3=30;
	int total_marks	=m1+m2+m3;
	double p =total_marks/150.0*100;

	double fees=50000;
	double scholarship =10.0;
	double donation=0;
	double total_fees=0;
	
	if(m1<=35||m2<=35||m3<=35)
	
	 	System.out.println("FAlid in one subject");
	
	else 
		System.out.println("passed all subjects");


	}
}

//


class student3
{
	public static void main (String args[])
	{
	int roll_number=23;
	String name = "sai";
	char section ='A';
	String email="sai@gmail.com";
	int m1=40,m2=30,m3=30;
	int total_marks	=m1+m2+m3;
	double p =total_marks/150.0*100;

	if(roll_number<=100)
		
		System.out.println("old admission");
	else
		System.out.println("new admission");
	}
}

//


class student4
{
	public static void main (String args[])
	{
	int roll_number=23;
	String name = "sai";
	char section ='A';
	String email="sai@gmail.com";
	int m1=40,m2=30,m3=30;
	int total_marks	=m1+m2+m3;
	double p =total_marks/150.0*100;

	if(p==80)
		
		System.out.println("just missed scholarship");
	else
		System.out.println("no");
	}
}

















































	 



































































































