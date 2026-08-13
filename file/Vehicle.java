package file;

public class Vehicle {
    void start()
	{
		System.out.println("the vehile will start");
	}
	
	void stop()
	{
		System.out.println("the vehile will be stop");
	}

    public class Car extends Vehicle{
	
	void move()
	{
		System.out.println("car will move on 1st gear");
	}
    }

    public class Petrol extends Car {
	
	void speed()
	{
		System.out.println("the car will move using the  petrol ");
	}

}
public static void main(String[] args) {
		
		Vehicle v=new Vehicle();
		v.start();
		v.stop();
		
		System.out.println(" ");
		Car c=v.new Car();
		c.start();
		c.move();
		c.stop();
		
		System.out.println(" ");
		Petrol p =c.new Petrol();
		p.start();
		p.move();
		p.speed();
		p.stop();
	}

}


