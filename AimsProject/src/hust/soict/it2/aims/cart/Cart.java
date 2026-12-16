package hust.soict.it2.aims.cart;

import hust.soict.it2.aims.disc.DigitalVideoDisc;

public class Cart {
	private int qtyOrdered = 0;
	public static final int MAX_NUMBERS_ORDERED = 20;
	private DigitalVideoDisc itemsOrdered[] = 
			new DigitalVideoDisc[MAX_NUMBERS_ORDERED];

	public void addDigitalVideoDisc(DigitalVideoDisc disc) {
		if (this.qtyOrdered >= MAX_NUMBERS_ORDERED) {
			System.out.println("The cart is almost full!");
			return;
		}
		else {
			this.itemsOrdered[this.qtyOrdered++] = disc;
			System.out.println("The disc has been added!");
		}
	}
	public void addDigitalVideoDisc(DigitalVideoDisc[] dvdList) {
		if (dvdList.length <= 0) {
			System.out.println("Empty List!");
		}
		else {
			for (DigitalVideoDisc dvd : dvdList) {
				addDigitalVideoDisc(dvd);
			}
		}
	}
	public void addDigitalVideoDisc(DigitalVideoDisc dvd1, DigitalVideoDisc dvd2) {
		addDigitalVideoDisc(dvd1);
		addDigitalVideoDisc(dvd2);
	}
	// public void addDigitalVideoDisc(DigitalVideoDisc... dvds){
	// 	if(dvds.length <= 0){
	// 		System.out.println("Empty List!");
	// 	}
	// 	else{
	// 		for(DigitalVideoDisc dvd: dvds){
	// 			addDigitalVideoDisc(dvd);
	// 		}
	// 	}
	// }

	public void removeDigitalVideoDisc(DigitalVideoDisc disc) {
		for (int i = 0; i < this.qtyOrdered; i++) {
			if (this.itemsOrdered[i] == disc) {
				for (int j = i + 1; j < this.qtyOrdered; j++) {
					this.itemsOrdered[j - 1] = this.itemsOrdered[j];
				}
				this.itemsOrdered[this.qtyOrdered - 1] = null;
				qtyOrdered--;
				System.out.println("Item removed!");
				return;
			}
		}
		System.out.println("Item not Found!");
	}
	
	public float totalCost() {
		float total = 0;
		for (int i = 0; i < this.qtyOrdered; i++) {
			total += itemsOrdered[i].getCost();
		}
		return total;
	}
	
	public void print() {
		System.out.println("***********************CART***********************");
		System.out.println("Ordered Items:");
		for (int i = 0; i < this.qtyOrdered; i++) {
			System.out.println((i + 1) + ". " + itemsOrdered[i].toString());
		}
		System.out.println("Total cost: " + this.totalCost());
		System.out.println("***************************************************");
	}

	public void search(int id) {
		boolean found = false;
		for (int i = 0; i < this.qtyOrdered; i++) {
			if (itemsOrdered[i].getId() == id) {
				System.out.print("Match found: ");
				System.out.println(itemsOrdered[i].toString());
				found = true;
			}
		}
		if (!found) {
			System.out.println("No match found!");
		}
	}

	public void search(String title) {
		boolean found = false;
		for (int i = 0; i < this.qtyOrdered; i++) {
			if (itemsOrdered[i].isMatch(title)) {
				System.out.print("Match found: ");
				System.out.println(itemsOrdered[i].toString());
				found = true;
			}
		}
		if (!found) {
			System.out.println("No match found!");
		}
	}
}
