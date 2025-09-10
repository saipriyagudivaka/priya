class palindrome
{
	public static void main(String args[])	
	{
		int num=121,rev=0,temp=num;
		while(num!=0)
		{
		  rev=rev*10+num%10;
		  num/=10;
		}
		String number = (rev==temp)?("P"):("N");
		System.out.println(number);
	}
}

//

class armstrong
{
	public static void main(String args[])
	{
		int num=370,temp=num,rem=0,rev=0;
		while(num!=0)
		{
		rem=num%10;
		rev=rev+rem*rem*rem;
		num/=10;
		}
		System.out.println(rev==temp?"A":"N");
	}
}
//
class armstrong1
{
	public static void main(String args[])
	{
		int num=370,count=0,temp=num,rem=0,sum=0,num1=num;
		while(num!=0)
		{
			num/=10;
			count++;
		}
			System.out.println(count);
		while(temp!=0)
		{
		 rem= temp%10;
		 sum=sum+(int)Math.pow(rem,count);
		 temp/=10;
		}
		System.out.println(num1==sum?"A":"N");
	}
}



















		

		
		
		