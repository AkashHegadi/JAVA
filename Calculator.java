class Calculator
{
	public static void main(String[] args)
	{
		/*variable Declaration & Initilization*/
		int num1=100;
		int num2=15;
		int sum = num1+num2;
		int diff=num1-num2;
		int pro=num1*num2;
		double qu=num1/num2;
		double  rema=num1%num2;


		/*print statements*/
		System.out.println(sum);
		System.out.println(diff);
		System.out.println(pro);
		System.out.println(qu);
		System.out.println(rema);

		if(rema%2 ==0)
		{
			System.out.println("even");
		}
		else
		{
			System.out.println("odd");

		}

	}
}