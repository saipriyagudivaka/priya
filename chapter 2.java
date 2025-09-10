chapter 2

class c11
{
	public static void main(String args[])	
	{
	int num=456,sum=0,rem1=0;
	while(num!=0)
	{
	rem1=num%10;
	sum+=rem1;
	num/=10;
	}
	System.out.println(sum);
	}
}