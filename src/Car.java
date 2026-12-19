public class Car {
    private static int nextID = 1;

    private int ID;
    private String brand;
    private String model;
    private String plate;
    private int year;
    private String body;
    private int price;
    private boolean active;

    public Car(String brand, String model, String plate, int year, String body, int price, boolean active){
        this.brand = validateText(brand, "Brand");
        this.model = validateText(model, "Model");
        this.plate = validateText(plate, "Plate number");
        this.year = validateYear(year);
        this.body = validateText(body, "Body");
        this.price = validatePrice(price);
        this.active = active;
        this.ID = nextID++;
    }

    public Car(String brand, String model, String plate, int year, String body, int price){
        this(brand, model, plate, year, body, price, true);
    }

    public String getBrand(){return brand;}

    public void setBrand(String brand){this.brand = validateText(brand, "Brand");}


    public int getYear(){return year;}

    public void setYear(int year){this.year = validateYear(year);}


    public String getModel(){return model;}

    public void setModel(String model){this.model = validateText(model, "Model");}


    public String getPlate(){return plate;}

    public void setPlate(String plate){this.plate = validateText(plate, "Plate number");}


    public String getBody(){return body;}

    public void setBody(String body){this.body = validateText(body, "Body");}


    public int getPrice(){return price;}

    public void setPrice(int price){this.price = validatePrice(price);}


    public boolean isActive(){return active;}

    public void setActive(boolean active){this.active = active;}


    public int getId(){return ID;}

    private static String validateText(String value, String fieldName){
        if(value==null || value.trim().isEmpty()){
            throw new IllegalArgumentException(fieldName + " must not be empty");
        }
        return value.trim();
    }

    private int validateYear(int year){
        if(year<=2022 || year>=2027){
            throw new IllegalArgumentException("We only have cars manufactured after 2022 and before 2027");
        }
        return year;
    }

    private static int validatePrice(int price) {
        if (price<=0) {
            throw new IllegalArgumentException("Price must be a positive finite number");
        }
        return price;
    }

    @Override
    public String toString(){
        return String.format(
                "Car{ID=%d, brand='%s', model='%s', plate='%s', year=%d, body='%s', price=%d, active=%b}",
                ID, brand, model, plate, year, body, price, active
        );
    }
}
