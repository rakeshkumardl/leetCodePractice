package upskill.tutedude.com;

public class Gadgets {

	public static void main(String[] args) {
		
		SmartPhone phone = new SmartPhone();
		
		phone.model_name = "Note Pro";
		phone.brand_name = "Samsung Galaxy";
		phone.price = 50000;
		phone.colour = "White Red pixl";
		phone.screensize_inches = 6;
		
		phone.turnOn();
		phone.details();
		phone.call();
		phone.turnOff();
		

	}

}
