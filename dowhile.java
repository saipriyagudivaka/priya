//dowhile

class c1
{
	public static void main(String args[])
	{
	int num=774,sum=0;
	do
	{
	 sum=sum+num%10;
	 num/=10;
	}while(num!=0);
	System.out.println(sum);
	}
}
//

class c2
{
	public static void main(String args[])
	{
	int num =469874,rem=0,count=0,count1=0,num1=num;
	String s="yes";
	while(num!=0)
	{
	count++;
	num/=10;
	}
	do
	{
	rem=num1%10;
	count1++;
	System.out.println(rem%2==0?"even":"odd");
	if(count!=count1)
	{
	System.out.println("do you want to check another digit");
	}
	num1/=10;
	}while(num1!=0 && s=="yes");
	}
}

// take a number and split into 2digits use asci value print character
class c3
{
	public static void main(String args[])
	{
	int num=659990,count=0,rem=0,num1=num,rem1=0;
	while(num!=0)
	{
	count++;
	num/=10;
	}
	if(count%2==0)
	{
		while(num1!=0)
		{
			rem=num1%100;
			char ch =(char)rem;
			System.out.println(ch);
		num1/=100;
		}
	}
	}
}

//

class c4
{
	public static void main(String args[])
	{
	int num=1599877,count=0,rem=0,num1=num,temp=num,rem1=0,count1=0;
	while(num!=0)
	{
	count++;
	num/=10;
	}

	if(count%2==0)
	{
		while(num1!=0)
		{
			rem=num1%100;
			char ch =(char)rem;
			System.out.println(ch);
		num1/=100;
		}
	}
	else
	{
		count1=(count-3)/2;
		while(temp!=0 && count1>0)
		{
			count1--;
			rem1=temp%100;
			char ch1 =(char)rem1;
			System.out.println(ch1);
		temp/=100;
		}
		System.out.println(temp);
	}
	}
}

// find how many 0s and 1s
class c5
{
	public static void main(String args[])
	{
	int num=5012801,rem=0,count1=0,count2=0,count3=0;
	while(num!=0)
	{
	rem=num%10;
	if(rem==0)
	count1++;
	else if(rem==1)
	count2++;
	else
	count3++;
	num/=10;
	}
	System.out.println("count1: "+count1+"count2 : "+count2 +"count3 :"+count3);
	}
}









	
	


	