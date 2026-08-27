class Car
{
	String model="mustang";
	String brand="Ford";
	int price=6000000;
	
	public static void main(String[] args)
	{
		System.out.println();

		Car c1=new Car();

		System.out.println("model : "+c1.model);
		System.out.println("brand : "+c1.brand);
		System.out.println("price : "+c1.price);

		System.out.println();

		Car c2=new Car();

		System.out.println("model : "+c2.model);
		System.out.println("brand : "+c2.brand);
		System.out.println("price : "+c2.price);
		
		System.out.println("end");
	}
}
