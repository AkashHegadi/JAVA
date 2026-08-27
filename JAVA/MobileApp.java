class MobileApp
{
	public static void main(String[] args)
	{
		Mobile m1 = new Mobile();
		System.out.println(m1.model);
		System.out.println(m1.brand);
		System.out.println(m1.colour);
		System.out.println(m1.price);
		
		System.out.println();
		Mobile m2 = new Mobile();
		m2.model = "nord ce2";
		m2.brand = "oneplus";
		m2.colour = "black";
		m2.price = 22000;
		System.out.println(m2.model);
		System.out.println(m2.brand);
		System.out.println(m2.colour);
		System.out.println(m2.price);
		
		System.out.println();
		Mobile m3 = new Mobile();
		m3.brand = "mi";
		m3.model = "note 10";
		m3.price = 10000;
		m3.colour = "red";
		System.out.println(m3.model);
		System.out.println(m3.brand);
		System.out.println(m3.colour);
		System.out.println(m3.price);
	}
}
		