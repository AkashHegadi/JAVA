/*Creating Pen Object in a different class*/

class PenApp
{
	public static void main(String[] args)
	{
		Pen p1 = new Pen();
		System.out.println("pen model : " + p1.model);
		System.out.println("pen brand : " + p1.brand);
		System.out.println("pen colour : " + p1.colour);
		System.out.println("pen type : " + p1.type);
		System.out.println("pen price : " + p1.price);
	}
}
