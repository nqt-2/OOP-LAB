package hust.soict.it2.aims;

import hust.soict.it2.aims.cart.Cart;
import hust.soict.it2.aims.disc.DigitalVideoDisc;

public class Aims {

	public static void main(String[] args) {
		Cart anOrder = new Cart();
		DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
		DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "Geogre Lucas", 98, 24.95f);
		anOrder.addDigitalVideoDisc(dvd1);
		anOrder.addDigitalVideoDisc(dvd2);
		System.out.print("The total cost is: ");
		System.out.println(anOrder.totalCost());
		DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladdin", "Animation", "John Musker", 89, 18.89f);
		anOrder.addDigitalVideoDisc(dvd3);
		anOrder.print();
		anOrder.removeDigitalVideoDisc(dvd3);
		anOrder.print();
	}

}
