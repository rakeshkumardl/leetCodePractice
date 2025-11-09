package upskill.tutedude.com;

public class SmartPhone {

	String model_name;
	String colour;
	String brand_name;
	int price;
	int screensize_inches;

	public void details() {
		System.out.println("The model name is : " + model_name);
		System.out.println("The brand name is : " + brand_name);
	}

	public void turnOn() {

		System.out.println("smart phone is turning on");
	}

	public void turnOff() {

		System.out.println("smart phone is turning off");

	}

	public void call() {

		System.out.println("smart phone is making call");

	}

}
