class Laptop {
    String cpu;
    int ram;
    String model;
    int hdd;
    int price;
    
    public Laptop(String cpu, int ram, String model, int hdd, int price) {
        this.cpu = cpu;
        this.ram = ram;
        this.model = model;
        this.hdd = hdd;
        this.price = price;
    }
    
    public void printInfo() {
        System.out.println("Model: " + model);
        System.out.println("CPU: " + cpu);
        System.out.println("RAM: " + ram + "GB");
        System.out.println("HDD: " + hdd + "TB");
        System.out.println("Price: $" + price);
        System.out.println("----------------------");
    }
        
    public static void main(String[] args) {
        Laptop laptop1 = new Laptop("i5", 16, "ASUS", 1, 50000);
        Laptop laptop2 = new Laptop("i7", 32, "DELL", 2, 100000);
        
        laptop1.printInfo();
        laptop2.printInfo();
    }
}