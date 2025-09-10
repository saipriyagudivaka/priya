//chapter 2
// sum of digits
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

// counting
class c12
{
	public static void main(String args[])	
	{
	int num=456,count=0,rem1=0;
	while(num!=0)
	{
	rem1=num%10;
	count++;
	num/=10;
	}
	System.out.println(count);
	}
}
// squares of numbers
class c13
{
	public static void main(String args[])	
	{
	int num=456,square=0,rem1=0;
	while(num!=0)
	{
	rem1=num%10;
	square=rem1*rem1;
	System.out.println(rem1 + " " + square);
	num/=10;
	}
	}
}

// palindrome or not

class c14
{
	public static void main(String args[])	
	{
	int num=456,rev1=0,rem1=0,num1=num;
	while(num!=0)
	{
	rem1=num%10;
	rev1=rev1*10+rem1;
	num/=10;
	}
	System.out.println(rev1==num1?"P":"N");
	}
}
		
// reverse of number

class c15
{
	public static void main(String args[])	
	{
	int num=456,rev1=0,rem1=0;
	while(num!=0)
	{
	rem1=num%10;
	rev1=rev1*10+rem1;
	num/=10;
	}
	System.out.println("Reverse of number : " +rev1);
	}
}

// armstrong or not
class c16
{
	public static void main(String args[])	
	{
	int num=456,rev1=0,rem1=0,num1=num,sum=0,count=0;
	while(num!=0)
	{
	rem1=num%10;
	count++;
	sum=sum+(int)Math.pow(rem1,count);
	num/=10;
	}
	System.out.println(sum==num1?"A":"N");
	}
}

// how many odd digits

class c17
{
	public static void main(String args[])	
	{
	int num=456,rem1=0,count=0;
	while(num!=0)
	{
	rem1=num%10;
	if(rem1%2!=0)
	count++;
	num/=10;
	}
	System.out.println("odd digit count :" + count);
	
	}
}
// minimum digit of a given number
	
class c18
{
	public static void main(String args[])	
	{
	int num=156,min=9,rem1=0,minnumber=0;
	while(num!=0)
	{
	rem1=num%10;
	if(rem1<min)
 	minnumber=rem1;
	num/=10;
	}
	System.out.println(minnumber);
	}
}

// when ever the zero came in  number before digits are sum
class c19
{
	public static void main(String args[])	
	{
	int num=607564,rem1=0,sum=0;
	while(num!=0)
	{
	rem1=num%10;
	if(rem1==0)
	break;
	sum=sum+rem1;
	num/=10;
	}
	System.out.println(num + " " +sum);
	}
}
// print the digit in 4th position
class c21
{
	public static void main(String args[])	
	{
	int num=607564,rem1=0,count=0,number=0;
	while(num!=0)
	{
	rem1=num%10;
	count++;
	if(count==4)
	break;
	num/=10;
	}
	System.out.println(rem1);
	}
}
// sum of digits in odd position
class c22
{
	public static void main(String args[])	
	{
	int num=607564,rem1=0,count=0,sum=0;
	while(num!=0)
	{
	rem1=num%10;
	count++;
	if(count%2!=0)
	sum=sum+rem1;
	num/=10;
	}
	System.out.println(sum);
	}
}
// check weather 7 digit present or not in the number

class c23
{
	public static void main(String args[])	
	{
	int num=607564,rem1=0,count=0;
	while(num!=0)
	{
	rem1=num%10;
	num/=10;
	if(rem1==7)
	{
	System.out.println("7 is present");
	break;
	}
	}
	}
}

// given  number 7 digit is present or not

class c24
{
	public static void main(String args[])	
	{
	int num=607564,rem1=0,count=0;
	boolean status=false;
	while(num!=0)
	{
	rem1=num%10;
	if(rem1==7)
	{
	 status=true;
	 break;
	}
	 num/=10;
	}
	System.out.println(status==true?"present":"not present");
	}
}

// sum of first and last digit

class c25
{
	public static void main(String args[])	
	{
	int num=607564,rem1=0,count1=0,sum=0;
	int temp =num%10;
	while(num!=0)
	{
	rem1=num%10;
	num/=10;
	}
	System.out.println(temp+rem1);
	}
}

//using counts sum of 1st and 4th digit

class c26
{
	public static void main(String args[])	
	{
	int num=607564,rem1=0,count1=0,sum=0,temp1=0;
	int temp=num%10;
	while(num!=0)
	{
	count1++;
	rem1=num%10;
	if(count1==4)
	{
	temp1=rem1;
	break;
	}
	num/=10;
	}
	System.out.println(temp+temp1);
	}
}
	
//number count is 4  check if it odd or even number
class c27
{
	public static void main(String args[])	
	{
	int num=607564,rem1=0,count=0,temp=0;
	while(num!=0)
	{
	rem1=num%10;
	count++;
	if(count==4)
 	temp=rem1;
	num/=10;
	}
	System.out.println(temp%2==0?"even":"odd");
	}
}
 // sum of odd digits

class c28
{
	public static void main(String args[])	
	{
	int num=67564,rem1=0,count=0,sum=0;
	while(num!=0)
	{
	rem1=num%10;
	if(rem1%2!=0)
	sum=sum+rem1;
	num/=10;
	}
	System.out.println("Sum of odd digits:"+sum);
	}
}	
	
// sum of even digits
class c29
{
	public static void main(String args[])	
	{
	int num=67564,rem1=0,sum=0;
	while(num!=0)
	{
	rem1=num%10;
	if(rem1%2==0)
	sum=sum+rem1;
	num/=10;
	}
	System.out.println("Sum of even digits:"+sum);
	}
}

// calculate how many odd digits are in a number
	

class c30
{
	public static void main(String args[])	
	{
	int num=67564,rem1=0,count=0,oddcount=0;
	while(num!=0)
	{
	rem1=num%10;
	if(rem1%2!=0)
	count++;
	num/=10;
	}
	System.out.println("odd numbers count :" +count);
	}
}
	
// sum of these numbers 9 ,8 , 7

class c31
{
	public static void main(String args[])	
	{
	int num=4788349,rem1=0,count=0,sum=0;
	while(num!=0)
	{
	rem1=num%10;
	count++;
	if(count==1 || count==4 || count==6)
	sum=sum+rem1;
	num/=10;
	}
	System.out.println(sum);
	}
}
	
//calculating 1 and 5 th count sum , 2 and 4 count sum add 2 sums and multiply with 3 count number 


class c32
{
	public static void main(String args[])	
	{
	int num=56743,rem1=0,count=0,sum1=0,sum2=0,temp=0;
	while(num!=0)
	{
	rem1=num%10;
	count++;
	if(count==1 || count==5 )
	sum1=sum1+rem1;
	if(count==2 || count==4)
	sum2=sum2+rem1;
	if(count==3)
	 temp=rem1;
	num/=10;
	}
	System.out.println(sum1 + " " + sum2 + " " + temp);
	int finalnumber=sum1*sum2+temp;
	System.out.println(finalnumber);
	}
}


//sum of min and max digits in a number
class c33
{
	public static void main(String args[])	
	{
	int num=15649,min=9,max=0,rem1=0,rem2=0;
	int sum=0,num1=num;
	while(num!=0)
	{
	rem1=num%10;
	if(rem1<min)
 	min=rem1;
	num/=10;
	}
	System.out.println("minnumber : " +min);
	while(num1!=0)
	{
	rem2=num1%10;
	if(rem2>max)
 	max=rem2;
	num1/=10;
	}
	System.out.println("maxnumber : " + max);
	sum=min+max;
	System.out.println("sum  of min and max numbers: " + sum );
	}
}
		
// sum of first and last digit

class c34
{
	public static void main(String args[])	
	{
	int num=15648,rem1=0,rem2=0,rem=0,rev=0;
	int sum=0;
	rem1=num%10;
	while(num!=0)
	{
	rem2=num%10;
	rev=rev*10+rem2;
	num/=10;
	}
	rem=rev%10;
	System.out.println(rem1 + " " + rem);
	sum=rem1+rem;
	System.out.println("sum of first and last digit : " + sum);
	}
	
}
	
//number=145689 summ odd position numbers and mui even position  numbers and add both of number and wheather the number is armstrong or not

class c35
{
	public static void main(String args[])	
	{
	int num=145689,rem1=0,rem2=0,count=0,sum=0,mul=1;
	int number=0,num1=0,count1=0;
	while(num!=0)
	{
	count++;
	rem1=num%10;
		if(count%2!=0)
		{
		sum=sum+rem1;
		}
		else
		{		
		mul=mul*rem1;
		}
			
	num/=10;
	}
	System.out.println(sum);
	System.out.println(mul);

	number=sum+mul;
	System.out.println(sum + "+"+ mul + " = "+number);
	num1=number;
	while(number!=0)
	{
	rem2=number%10;
	count1++;
	sum=sum+(int)Math.pow(rem2,count);
	number/=10;
	}
	System.out.println(sum==num1?"A":"N");
	}
}

// given number is 149867 and split into 2 numbers 149 and 867 and add those numbers then take 2 numbers multiplication then print one by one

class c36
{
	public static void main(String args[])
	{
	int num=149867,num1=0,sum1=0,sum2=0,sum=0,mul=1,count=0,number=num;
	int rem1=0,rem2=0,rem3=0,n1=0,n2=0;
	while(num!=0)
	{
	count++;
	num/=10;
	}
	num1=(int)Math.pow(10,count/2);
	n1=number/num1;
	n2=number%num1;
	System.out.println("number1:" + n1 + "number2:" + n2);
	while(n1!=0)
	{
	rem1=n1%10;
	sum1=sum1+rem1;
	n1/=10;
	}
	System.out.println("First number sum:"+ sum1);
	while(n2!=0)
	{
	rem2=n2%10;
	sum2=sum2+rem2;
	n2/=10;
	}
	System.out.println("First number sum:"+ sum2);
	mul=sum1*sum2;
	System.out.println("Multiplication of 2 numbers:"+mul);
	while(mul!=0)
	{
	rem3=mul%10;
	mul/=10;
	System.out.println(rem3);
	}
	}
}

//14567 add 7 and 1 and 6 add 4 print 5 as it is

class c37
{
	public static void main(String args[])
	{
	int num=45629,count=0,rev=0,num1=num,start=0,end=0;
	while(num!=0)
	{
	count++;
	rev=rev*10+num%10;
	num/=10;
	}
	num=num1;
	start=1;
	end=count/2;
	while(start<=end)
	{
	System.out.println((num%10)+(rev%10));
	num/=10;
	rev/=10;
	start++;
	}
	if(count%2!=0){
	System.out.println(num%10);
	}
	}
}

// check the number is armstrong are not if the number is armstron then reverse it then after check the is armstron g are not then it is armstrong print twisted armstrong

class c38
{
	public static void main(String args[])
	{
	int num=153,sum=0,num1=num,num2=num,count=0,rem1=0,rev=0;
	while(num!=0)
	{
	num/=10;
	count++;
	}
	while(num1!=0)
	{
	rem1=num1%10;
	sum=sum+(int)Math.pow(rem1,count);
	num1/=10;
	}
	System.out.println(sum==num2?"A":"N");
	while(num2!=0)
	{
	 rev=rev*10+num2%10;
	 num2/=10;
	}
	System.out.println(num2==rev?"Twisted Armstrong ":"Not twisted Armstrong");
	}
}

// print the perfect square  in a single digit number

class c39
{
	public static void main(String args[])
	{
	int num=4892,rem=0,square=0;
	while(num!=0)
	{
	rem=num%10;
	 square = (int)Math.sqrt(rem);
		if(rem==square*square)
		{
		System.out.println("perfect square:" + rem);
		}
	num/=10;
	}
	}
}

// print the perfect square  in a two digit number

class c40
{
	public static void main(String args[])
	{
	int num=12892549,rem=0,square=0;
	while(num!=0)
	{
	rem=num%100;
	 square = (int)Math.sqrt(rem);
		if(rem==square*square)
		{
		System.out.println("perfect square:" + rem);
		}
	num/=100;
	}
	}
}

// check the number is palindrome or not if it is palindrome check armstrong are not

class c41
{
	public static void main(String args[])
	{
	int num=1221,rev=0,rem=0,num1=num,sum=0,rem1=0,count=0;
	while(num!=0)
	{
	rem=num%10;
	rev=rev*10+rem;
	num/=10;
	}
	System.out.println(num1==rev?"P":"N");
	while(num1!=0)
	{
	count++;
	rem1=num1%10;
	sum=sum+(int)Math.pow(rem1,count);
	num1/=10;
	}
	System.out.println(num1==sum?"A":"N");
	}
}

//print how many times repeat the count

class c42
{
	public static void main(String args[])
	{
	int num=24252,count=0,rem=0; 
	while(num!=0)
	{
	rem=num%10;
	if(rem==2)
	{
	 count++;
	}
	num/=10;
	}
	System.out.println("Count of 2 digit :"+ count);
	}
}

// the sum of 1st half is equal to the sum of second half

class  c43
{	public static void main(String args[])
	{
	int num=123321,n1=0,n2=0,count=0,num1=0,number=num,sum1=0,sum2=0;
	while(num!=0)
	{
	count++;
	num/=10;
	}
	System.out.println(count);
	num1=(int)Math.pow(10,count/2);
	n1=number/num1;
	n2=number%num1;
	System.out.println("number1 :"+ n1 +"number2 :"+ n2);
	while(n1!=0)
	{
	sum1=sum1+n1%10;
	n1/=10;
	}
	System.out.println("sum of number 1 :"+ sum1);
	while(n2!=0)
	{
	sum2=sum2+n2%10;
	n2/=10;
	}
	System.out.println("sum of number 2 :"+ sum2);
	System.out.println(sum1==sum2?"Lucky number":"not a lucky number");
	}
}
//program to print each digit of number in words
class c44
{	public static void main(String args[])
	{
	int num=123,rem=0,rev=0,rem1=0;
	while(num!=0)
	{
	rem=num%10;
	rev=rev*10+rem;
	num/=10;
	}
	System.out.println(rev);
	
	while(rev!=0)
	{
	rem1=rev%10;
	switch(rem1)
	{
	case 1:System.out.println("one");break;
	case 2:System.out.println("two");break;
	case 3:System.out.println("three");break;
	case 4:System.out.println("four");break;
	case 5:System.out.println("five");break;
	case 6:System.out.println("six");break;
	case 7:System.out.println("seven");break;
	case 8:System.out.println("eight");break;
	case 9:System.out.println("nine");break;
	default :System.out.println("zero");
	}
	rev/=10;
	}
	}
}

//print each digit of number in words

class c45
{
	public static void main(String args[])
	{
	int num=134562,rem=0,num1=num;

	while(num!=0)
	{
	rem=num%10;
	System.out.println(rem==6?"digit found":"digit not found");
	}
	num/=10;
	}
}

//how many digits are there in a given number that are divisiable by 4

class c46
{
	public static void main(String args[])
	{
	int num =43,rem=0,count=0;
	while(num!=0)
	{
	rem=num%10;
	if(rem%4==0)
	{
	count++;
	}
	num/=10;
	}
	System.out.println(count);
	}
}
//to print the sum of alternate digits in a number

class c47
{
	public static void main (String args[])
	{
	int num=657582,rem=0,count=0,sum=0;
	while(num!=0)
	{
	rem=num%10;
	count++;
	if(count%2!=0)
	{
	sum=sum+rem;
	}
	num/=10;
	}
	System.out.println(sum);
	}
}
//check wheather all digits of a number are the same or not

class c48
{
	public static void main(String args[])
	{
	int num=988,rem=0,rem1=0;
	boolean allsame= true;
	rem1=num%10;
	while(num!=0)
	{
	rem=num%10;
		if(rem1==rem)
		{
		allsame=false;
		break;
		}
	num/=10;
	}
	if(allsame)
	System.out.println("all digits are same");
	else
	System.out.println("all digits are not same");
	
	}
}
	
//how many odd digits are there in number

class c49
{
	public static void main (String args[])
	{
	int num=657582,rem=0,count=0;
	while(num!=0)
	{
	rem=num%10;
		if(rem%2!=0)
		count++;
	num/=10;
	}
	System.out.println(count);
	}
}
	
//minimum digit in a number

class c50
{
	public static void main (String args[])
	{
	int num=9752,rem=0,min=9;
	while(num!=0)
	{
	rem=num%10;
	if(rem<min)
	{
	min=rem;
	}
	num/=10;
	}
	System.out.println("minimum_number :"+ min);
	}
}
//sum of min and max numbers
class c51
{
	public static void main(String args[])
	{
	int num =532987,min=9,max=0,rem1=0,rem2=0,sum=0,num1=num;
	while(num!=0)
	{
	rem1=num%10;
	if(rem1<min)
	min=rem1;
	num/=10;
	}
	System.out.println(min);
	while(num1!=0)
	{
	rem2=num1%10;
	if(rem2>max)
	max=rem2;
	num1/=10;
	}
	System.out.println(max);
	sum=min+max;
	System.out.println("sum of min and max numbers : " + sum);
	}
}

//print sum of all digits except first and last digit
class c52
{	
	public static void main(String args[])
	{
	int num=34127,rev=0,rem1=0,rem2=0,pro=1;
	num=num/=10;
	while(num!=0)
	{
	rem1=num%10;
	rev=rev*10+rem1;
	num/=10;
	}
	rev=rev/=10;
	System.out.println(rev);
	while(rev!=0)
	{
	rem2=rev%10;
	pro*=rem2;
	rev/=10;
	}
	System.out.println("product of middle digits :" + pro);
	}
}
// digit 6 is present in the given number
class c53
{
	public static void main(String args[])
	{
	int num=979,count=0,rem=0;
	boolean digitfound =false;
	while(num!=0)
	{
	rem=num%10;
	if(rem==6)
	{
	digitfound=true;
	}
	num/=10;
	}
	if(digitfound)
	System.out.println("digit is found");
	else
	System.out.println("digit not found");
	}
}

//sum of  odd digits even or not
class c54
{
	public static void main(String args[])
	{
	int num=564567,sum=0,rem=0;
	while(num!=0)
	{
	rem=num%10;
	if(rem%2!=0)
	sum+=rem;
	num/=10;
	}
	System.out.println(sum);
	System.out.println(sum%2==0?"even":"odd");
	}
}
//

//sum of  even digits are perfect square or not
class c55
{
	public static void main(String args[])
	{
	int num=564567,sum=0,rem=0;
	while(num!=0)
	{
	rem=num%10;
	if(rem%2==0)
	sum+=rem;
	num/=10;
	}
	System.out.println(sum);
	System.out.println(sum==(int)Math.sqrt(sum)?"perfectsquare":"not perfectsquare");
	}
}
// print no of even and no of odd numbers present in a given number
class c56
{
	public static void main(String args[])
	{
	int num=5478468,count1=0,count2=0,rem=0;
	while(num!=0)
	{
	rem=num%10;
	if(rem%2==0)
	count1++;
	else
	count2++;
	num/=10;
	}
	System.out.println("evencount : "+ count1 +" oddcount :"+ count2);
	}
}
// print odd digits in a number and even digits also
class c57
{
	public static void main(String args[])
	{
	int num=46123587,rem1=0;
	while(num!=0)
	{
	rem1=num%10;
	if(rem1%2==0)
	System.out.println("even number :" +rem1);
	else
	System.out.println("odd number :" +rem1);
	num/=10;
	}
	}
}
// 472 add 1 to each digit if the resulttant  output is 583
	
class c58 
{
	public static void main(String args[])
	{
	int num=472,rem1=0,rem=0,rem2=0,rev=0,remn=0,num1=num;
	while(num!=0)
	{
	rem1=num%10;
	rev=rev*10+rem1;
	num/=10;//274
	}
	System.out.println( "normal number :" + rev);
	while(rev!=0)
	{
	rem2=rev%10;
	rem=rem2+1;//5//8//3
	System.out.print(rem);
	rev/=10;
	}
	}
}

// adding one and print the number number =10,it will print 0 

class c59
{
	public static void main(String args[])
	{
	int num=479,rem=0,rev=0,rem1=0,rev1=0,rem2=0,copy=0,rem3=0;
	while(num!=0)
	{
	rem=num%10;
	rev=rev*10+rem;
	num/=10;
	}
	System.out.println(rev);
	while(rev!=0)
	{
	rem1=rev%10;
	rem2=rem1+1;
	if(rem2==10)
	{
	rem3=rev*10;
	rem2=rem3%10;
	}
	System.out.println(rem2);
	rev/=10;
	}
	
	}
}

// same model 

class c60
{
	public static void main(String args[])
	{
	int num=12391,rem=0,rem1=0,rev=0,rev1=0,rem2=0;
	while(num!=0)
	{
	rem=num%10;
	rev=rev*10+rem;
	num/=10;
	}
	while(rev!=0)
	{
	rem1=rev%10;
	rev1=rem1+1;
		if(rev1==10)
		{
			rem2=rev*10;
			rev1=rem2%10;
		}
	System.out.print(rev1);
	rev/=10;
	}
	}
}
// strictly increasing or decresingorder number =12345
class c61
{
	public static void main(String args[])
	{
	int num=1325,rem=0,rem1=0,rem2=0,rev=0,rev1=0;
	while(num!=0)
	{
	rem=num%10;
	rev=rev*10+rem;//5231
	num/=10;
	}
	rev1=rev%10;//1
	while(rev!=0)
	{
	rem1=rev%10;//
	rev/=10;
	rem2=rev%10;
	}
	System.out.println(rem1<rev?"increasing":"decreasing");
	}
}

//remove the 0s in number
class c62
{
	public static void main(String args[])
	{
	int num=7807609,rem=0,rem1=0,rev=0,result=0;
	while(num!=0)
	{
	rem=num%10;
	if(rem!=0){
	rev=rev*10+rem;
	}
	num/=10;
	}
	while(rev!=0)
	{
	rem1=rev%10;
	result=result*10+rem1;
	rev/=10;
	}
	System.out.println(result);
	}
}

// reverse order with words
class c63
{
	public static void main (String args[])
	{
	int num=567,rev=0,rem=0,rem1=0;
	while(num!=0)
	{
	rem=num%10;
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
	default: System.out.println("zero");
	}
	num/=10;
	}
	}
}
	
//swap 1st and last digits
class c64
{
	public static void main (String args[])
	{
	int num=12345,rev=0,rev1=0,rem=0,rem1=0,rem2=0,remn=0;
	rem1=num%10;
	rem2=num/10000;

	System.out.println("last : " +rem1+ "first :"+rem2);

	while(num!=0)
	{
	rem=num%10;
	rev=rev*10+rem;	
	num/=10;
	}
	System.out.println(rev);//54321

	while(rev!=0)
	{
	remn =rev%10;
	if(remn==rem2)
	  remn=rem1;

	else if(remn==rem1)
		remn=rem2;
	rev1=rev1*10+remn;
	rev/=10;
	}
	System.out.println(rev1);
	}
}
//
class c65
{	public static void main(String args[])
	{
	int num=12345,first=0,last=0,rev=0,rev1=0,rev2=0,rem=0,rem1=0,rem2=0,num1=num,num2=num;
	last=num%10;
	while(num>10)
	{
	num/=10;
 	first=num;
	}

	while(num1!=0)
	{
	rem=num1%10;
	rev=rev*10+rem;
	num1/=10;
	}

	while(num2!=0)
	{
	rem1=num2%10;
		if(rem1==first)
		rem1=last;
		else if(rem1==last)
		rem1=first;
	rev1=rev1*10+rem1;
	num2/=10;
	}
	System.out.println(rev1);
	while(rev1!=0)
	{
	rem2=rev1%10;
	rev2=rev2*10+rem2;
	rev1/=10;
	}
	System.out.println(rev2);
	}
	
}	
	
//harshed number example=21 you have sum the all digits 2+1=3 and num%sum==0 it is a harshed number
class c66
{
	public static void main (String args[])
	{
	int num=21,rem=0,sum=0,num1=num;
	while(num!=0)
	{
	rem=num%10;
	sum=sum+rem;
	num/=10;
	}
	System.out.println(num1%sum==0?"harshed number":"not harshed number");
	}
}
















		
