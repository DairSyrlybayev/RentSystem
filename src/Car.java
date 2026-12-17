public class Car {
    private static int nextID = 1;

    private int ID;
    private String brand;
    private String model;
    private int year;
    private String body;
    private int price;
    private boolean active;
    private int quantity;

    public Car(String brand, String model, int year, String body, int price, boolean active, int quantity){
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.body = body;
        this.price = price;
        this.active = active;
        this.quantity = quantity;
        this.ID = nextID;
        nextID++;
    }

    public Car Car(String brand, String model, int year, String body, int price){
        return new Car(brand, model, year, body, price, true, 1);
    }

    private boolean checkYear(int year){
        return year>2010 && year<2028;
    }

    public boolean isInt(String str){
        for(int i=0; i<str.length(); i++){
            if(!Character.isDigit(str.charAt(i))){
                return false;
            }
        }
        return !str.isEmpty();
    }
}
