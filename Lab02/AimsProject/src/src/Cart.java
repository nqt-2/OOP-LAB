package src;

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
	
	public void removeDigitalVideoDisc(DigitalVideoDisc disc) {
		for(int i = 0; i < this.qtyOrdered; i++) {
			if(this.itemsOrdered[i] == disc) {
				for(int j = i + 1; j < this.qtyOrdered; j++) {
					this.itemsOrdered[j-1] = this.itemsOrdered[j];
				}
				this.itemsOrdered[this.qtyOrdered - 1] = null;
				qtyOrdered--;
				System.out.println("Item removed!");
				return;
			}
		}
		System.out.println("Item not Found!");
		return;
	}
	
	public float totalCost() {
		float total = 0;
		for (int i = 0; i < this.qtyOrdered; i++) {
			total += itemsOrdered[i].getCost();
		}
		return total;
	}
	
	public void printItems() {
		System.out.print("The current Cart: ");
		for(int i = 0; i < this.qtyOrdered; i++) {
			System.out.print(itemsOrdered[i].getTitle() + ", ");
		}
		System.out.print("\n");
	}
}