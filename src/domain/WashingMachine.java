package domain;

import domain.ElectronicsProduct;

public class WashingMachine extends ElectronicsProduct {

    public int warrantyPeriod; // zemanet muddeti

    public WashingMachine(int id, String name, double price) {
        super(id, name, price);
    }

    public WashingMachine(int id, String name, double price, int warrantyPeriod) {
        super(id, name, price);
        this.warrantyPeriod = warrantyPeriod;
    }

    public void extendWarranty(int year) {
        warrantyPeriod += year;
    }

}
