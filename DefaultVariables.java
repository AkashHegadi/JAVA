class DefaultVariables
{
	byte b; // 0
	short s; // 0
	int i; // 0
	long l; //0l
	float f; // 0.0f
	double d; // 0.0
	boolean check; // false
	char c; //null char(\M0000) ASCII-O
	String str; // NULL
	
	public static void main(String[] args)
	{
		DefaultVariables df=new DefaultVariables();
		System.out.println("DefaultVariables : ");
		System.out.println(df.b);
		System.out.println(df.s);
		System.out.println(df.i);
		System.out.println(df.l);
		System.out.println(df.f);
		System.out.println(df.d);
		System.out.println(df.check);
		System.out.println(df.c);
		System.out.println(df.str);
	}
}