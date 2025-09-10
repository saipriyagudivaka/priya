class main
{
	public static void main(String args[])
	{
	  while(true)
	 {
		System.out.println("Hi Hello");
		
	 }
	}
}	
//
class main1
{
	public static void main(String args[])
	{
	  while(true)
	 {
		System.out.println("Hi Hello");
		break;
	 }
	}
}	
//

class main2
{
	public static void main(String args[])
	{
    	  int count=0;
	  boolean status=true;
	  while(status)
	 {
		System.out.println("Hi Hello");
		count++;
		break;
	 }
	      System.out.println(count);
	}
}
//

class main3
{
	public static void main(String args[])
	{
    	  int count=0,num=1567;
	  while(num!=0)
	  {
		System.out.println(num%10);
		num/=10;
		count++;
	  }
		System.out.println("Count : " + count);
	}
}
	
//


class main4
{
	public static void main(String args[])
	{
          int num=123;
		while(num!=0)
		{
			System.out.println(num%10+1);
			num/=10;
		}
	}
}

//

class main5
{
	public static void main(String args[])
	{
          int num=234,rem;
	  double square;
		while(num!=0)
		{
			rem=num%10;
			square =Math.sqrt(rem);
			System.out.println(square);
				num/=10;
		}
		
	}
}

//

class main6
{
	public static void main(String args[])
	{
          int num=234,rem,count=0;
		while(num!=0)
		{
			rem=num%10;
			count++;
			num/=10;
		}
			System.out.println(count);
	}
}

//

class main7
{
	public static void main(String args[])
	{
          int num=123,rem=0;
	  while(num!=0)
	  {
		rem=num%10;
		num/=10;
		System.out.println(num + " " +rem);
	  }
		System.out.println(num+ " " + rem);
	}
}

//

class main8
{
	public static void main(String args[])
	{
          int num=128,count=0;
		while(num!=0)
		{
			++count;
			num/=10;
			System.out.println(count);
		}
			System.out.println(count);
	}
}

//

class main9
{
	public static void main(String args[])
	{
          int num=49657840,rem,count=0;
		while(num!=0)
		{
			rem=num%100;
			count++;
			num/=100;

		System.out.println("reminders :"+ " " +rem);
		}
		System.out.println("number of pairs :" + count);
	}
}

//

class main11
{
	public static void main(String args[])
	{
          int num=346,rem=0,rev=0,temp=0;
		while(num!=0)
		{
			rev=rev*10+num%10;
			num/=10;
		}
		while(rev!=0)
		{
			rem=rev%10;
		switch(rem)	
		{
		case 1: System.out.println("one");break;
		case 2: System.out.println("two");break;
		case 3: System.out.println("three");break;
		case 4: System.out.println("four");break;
		case 5: System.out.println("five");break;
		case 6: System.out.println("six");break;
		case 7: System.out.println("seven");break;
		case 8: System.out.println("eight");break;
		case 9: System.out.println("nine");break;
		default : System.out.println("zero");
		}
		 rev/=10;
		}
	}
}

//

class main12
{
	public static void main(String args[])
	{
	 int num=432000,rem=0,rev=0,temp=num,count=0,count1=0,rev1=0,rem1=0;
	 while(num!=0)
	 {
	 rem=num%10;
	 rev=rev*10+rem;
	 count++;
	 num/=10;
	 }
	 System.out.println(rev);
	 System.out.println(count);

	 rev1=rev;
	 while(rev!=0)
	 {
	  rev/=10;
	  count1++;
	 }
	 System.out.println(count1);

	 while(rev1!=0)
	 {	
	 rem1=rev1%10;
	 switch(rem1)
	 {
	        case 1: System.out.println("one");break;
		case 2: System.out.println("two");break;
		case 3: System.out.println("three");break;
		case 4: System.out.println("four");break;
		case 5: System.out.println("five");break;
		case 6: System.out.println("six");break;
		case 7: System.out.println("seven");break;
		case 8: System.out.println("eight");break;
		case 9: System.out.println("nine");break;
		default : System.out.println("zero");
	  }
	   rev1/=10;
	}	
	   int diff= count-count1;
		//System.out.println(diff);

	 while(diff!=0)
	 {
		System.out.println("Zero");
	         diff--;
	 }

	}
}	 	

// given number is 
class main13
{
	public static void main(String args[])
	{
	 long num=52463455665877l,num1=0,num2=0,n1=0,n2=0,sum=0,rev=0,rem=0,count=0,temp=num;
	 System.out.println(num);
	 while(num!=0)
	{
	rem=num%10;
	count++;
	num/=10;
	}
	System.out.println(count/2);

	num1=(long)(Math.pow(10,count/2));
	n1=temp/num1;
	n2=temp%num1;
		 
	System.out.println(n1 + " " + n2);
	sum=n1+n2;
	System.out.println("Sum : " + sum);
	
	while(sum!=0)
	{
	 rem=sum%10;
	 rev=rev*10+rem;
	 sum/=10;
	}
	System.out.println(rev==sum?"P":"N");
	}
}

// the sum 		
		

















		



































