
public class Restaurant {

	String i1 = "pannermasala";
	String i2 = "ShahiPanner";
	String i3 = "palakpaneer";
	String i4 = "Matarpanner";

	double qty;

	int item1 = 130;
	int item2 = 150;
	int item3 = 130;
	int item4 = 120;

	void display() {
		System.out.println("");
		System.out.println("                                                       HOTEL CITY LITE                ");
		System.out.println("                                               Malad West Mumbai Maharashtra          ");
		System.out.println(" ");
		System.out.println("                                        ------------------ RECEIPT -------------------");
		System.out.println(" ");
		System.out.println("                                        Name : AKASH M H             Invoice No : 7723");
		System.out.println("                                        Table :#100                Date : 12 Jul 2026");
		System.out.println(" ");
		System.out.println("                                        ----------------------------------------------");
		System.out.println("                                        item                       Price    Qty  Total");
		System.out.println("                                        ----------------------------------------------");
	}

	void display(int qty) {

		this.qty = qty;

		double Total1 = item1 * qty;
		double Total2 = item2 * qty;
		double Total3 = item3 * qty;
		double Total4 = item4 * qty;

		int Price1 = item1;
		int price2 = item2;
		int price3 = item3;
		int price4 = item4;

//		double Total1 = item1 * qty;
//		double Total2 = item2 * qty;
//		double Total3 = item3 * qty;
//		double Total4 = item4 * qty;
		System.out.println("                                        " + i1 + "              ₹" + Price1 + "       " + qty + "  ₹" + Total1);
		System.out.println("                                        " + i2 + "               ₹" + price2 + "       " + qty + "  ₹" + Total2);
		System.out.println("                                        " + i3 + "               ₹" + price3 + "       " + qty + "  ₹" + Total3);
		System.out.println("                                        " + i4 + "               ₹" + price4 + "       " + qty + "  ₹" + Total4);
	}

	void display(double  a) {
		double b = 0.0;
		
		double Total1 = item1 * qty;
		double Total2 = item2 * qty;
		double Total3 = item3 * qty;
	
		double Total4 = item4 * qty;
		double subtotal = b+Total1+Total2+Total3+Total4;
		
		double cgst = 8.25;
		double sgst = 8.25;
		
		double Total=subtotal+cgst+sgst;
		System.out.println("                                        ----------------------------------------------");
		System.out.println("                                                                   Sub-Total : ₹" + subtotal);
		System.out.println(" ");
		System.out.println("                                                                          CGST : ₹" + cgst);
		System.out.println("");
		System.out.println("                                                                          SGST : ₹" + sgst);
		System.out.println("                                                              ------------------------ ");
		System.out.println(" ");
		System.out.println("                                                                       Total : ₹" + Total);
		System.out.println(" ");
		System.out.println("                                       -----------------------------------------------");
		System.out.println(" ");
		System.out.println("                                       Payment Mode                               Cash");
		System.out.println(" ");
		System.out.println("                                       -----------------------------------------------");
		System.out.println(" ");
		System.out.println("                                                   THANK YOU. VISIT AGAIN             ");
		System.out.println(" ");
		System.out.println("                                                          THANK YOU                   ");
		System.out.println(" ");
		System.out.println("                                       -----------------------------------------------");
	}

    public static void main(String[] args) {
		Restaurant r1 = new Restaurant();
		
		r1.display();
		r1.display(2);
		r1.display(2.0);
	}

}
 
