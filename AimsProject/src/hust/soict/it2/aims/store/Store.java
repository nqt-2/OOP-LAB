package hust.soict.it2.aims.store;

import hust.soict.it2.aims.disc.DigitalVideoDisc;

public class Store {
    public static final int MAX_NUMBERS_IN_STORE = 100;
    private DigitalVideoDisc[] itemsInStore = new DigitalVideoDisc[MAX_NUMBERS_IN_STORE];
    private int qtyInStore = 0;

    public void addDVD(DigitalVideoDisc dvd) {
        if (qtyInStore >= MAX_NUMBERS_IN_STORE) {
            System.out.println("The store is full!");
            return;
        }
        itemsInStore[qtyInStore++] = dvd;
        System.out.println("The item has been added!");
    }

    public void removeDVD(DigitalVideoDisc dvd) {
        for (int i = 0; i < qtyInStore; i++) {
            if (itemsInStore[i] == dvd) {
                for (int j = i + 1; j < this.qtyInStore; j++) {
                    this.itemsInStore[j - 1] = this.itemsInStore[j];
                }
                this.itemsInStore[this.qtyInStore - 1] = null;
                qtyInStore--;
                System.out.println("Item removed from store!");
                return;
            }
        }
        System.out.println("Item not found in store!");
    }
}
