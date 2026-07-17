// Experiment 2
// Develop a Mobile Phone Inventory System using different constructors to initialize mobile
// details and create duplicate object records.

class Mobile_Phone{
    String brand;
    String model;
    String color;
    int RAM;
    int storage;

    Mobile_Phone(){
        this.brand = "Unknown";
        this.model = "Unknown";
        this.color = "Unknown";
        this.RAM = 0;
        this.storage = 0;
    }

    Mobile_Phone(String brand,String model,String color,int RAM, int storage){
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.RAM = RAM;
        this.storage = storage;
    }

    Mobile_Phone(Mobile_Phone obj2){
        this.brand = obj2.brand;
        this.model = obj2.model;
        this.color = obj2.color;
        this.RAM = obj2.RAM;
        this.storage = obj2.storage;
    }

    void display(){
        System.out.println("Brand Name: " + brand);
        System.out.println("Model Name: " + model);
        System.out.println("Color: " + color);
        System.out.println("RAM Type: " + RAM);
        System.out.println("Storage: " + storage);
    }
}

public class Day3{
    public static void main(String[] args){
        Mobile_Phone mobile1 = new Mobile_Phone();
        Mobile_Phone mobile2 = new Mobile_Phone("Samsung","Galaxy S26 Ultra 5G","Silver Shadow",12 ,256);
        Mobile_Phone mobile3 = new Mobile_Phone(mobile2);
        mobile1.display();
        mobile2.display();
        mobile3.display();
    }
}
