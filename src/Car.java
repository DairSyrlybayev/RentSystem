public class Car {

    public enum Transmission {
        AUTOMATIC,
        MANUAL,
        CVT
    }

    public enum FuelType{
        PETROL,
        DIESEL,
        HYBRID,
        ELECTRIC
    }

    public enum CarStatus{
        AVAILABLE,
        RENTED,
        MAINTENANCE
    }

    private static int nextID=1;

    private final int carId;
    private String brand;
    private String model;
    private String numberPlate;
    private int year;
    private String body;
    private int price;
    private boolean active;

    private CarStatus status;
    private Transmission transmission;
    private FuelType fuelType;

    private String color;
    private int mileage;
    private double engineVolume;

    public Car(String brand,String model,String plate,int year,String body,int price,
               boolean active,CarStatus status,Transmission transmission,FuelType fuelType,
               String color,int mileage,double engineVolume){

        this.brand=validateText(brand,"Brand");
        this.model=validateText(model,"Model");
        this.numberPlate=validateText(plate,"Plate number");
        this.year=validateYear(year);
        this.body=validateText(body,"Body");
        this.price=validatePrice(price);
        this.active=active;

        this.status=validateStatus(status);
        this.transmission=validateTransmission(transmission);
        this.fuelType=validateFuelType(fuelType);

        this.color=validateText(color,"Color");
        this.mileage=validateMileage(mileage);
        this.engineVolume=validateEngineVolume(engineVolume);

        this.carId=nextID++;
    }

    public Car(String brand,String model,String plate,int year,String body,int price){
        this(brand,model,plate,year,body,price,true,CarStatus.AVAILABLE,
                Transmission.AUTOMATIC,FuelType.PETROL,"White",0,2.4);
    }

    public String getBrand(){return brand;}
    public void setBrand(String brand){this.brand=validateText(brand,"Brand");}

    public int getYear(){return year;}
    public void setYear(int year){this.year=validateYear(year);}

    public String getModel(){return model;}
    public void setModel(String model){this.model=validateText(model,"Model");}

    public String getPlate(){return numberPlate;}
    public void setPlate(String plate){this.numberPlate=validateText(plate,"Plate number");}

    public String getBody(){return body;}
    public void setBody(String body){this.body=validateText(body,"Body");}

    public int getPrice(){return price;}
    public void setPrice(int price){this.price=validatePrice(price);}

    public boolean isActive(){return active;}
    public void setActive(boolean active){this.active=active;}

    public int getId(){return carId;}

    public CarStatus getStatus(){return status;}
    public void setStatus(CarStatus status){this.status=validateStatus(status);}

    public Transmission getTransmission(){return transmission;}
    public void setTransmission(Transmission transmission){this.transmission=validateTransmission(transmission);}

    public FuelType getFuelType(){return fuelType;}
    public void setFuelType(FuelType fuelType){this.fuelType=validateFuelType(fuelType);}

    public String getColor(){return color;}
    public void setColor(String color){this.color=validateText(color,"Color");}

    public int getMileage(){return mileage;}
    public void setMileage(int mileage){this.mileage=validateMileage(mileage);}

    public double getEngineVolume(){return engineVolume;}
    public void setEngineVolume(double engineVolume){this.engineVolume=validateEngineVolume(engineVolume);}

    private static String validateText(String value,String fieldName){
        if(value==null||value.trim().isEmpty()){
            throw new IllegalArgumentException(fieldName+" must not be empty");
        }
        return value.trim();
    }

    private static int validateYear(int year){
        if(year<=2022 || year>=2027){
            throw new IllegalArgumentException("We only have cars manufactured after 2022 and before 2027");
        }
        return year;
    }

    private static int validatePrice(int price){
        if(price<=0){
            throw new IllegalArgumentException("Price must be positive");
        }
        return price;
    }

    private static CarStatus validateStatus(CarStatus status){
        if(status==null){
            throw new IllegalArgumentException("Status must not be null");
        }
        return status;
    }

    private static Transmission validateTransmission(Transmission transmission){
        if(transmission==null){
            throw new IllegalArgumentException("Transmission must not be null");
        }
        return transmission;
    }

    private static FuelType validateFuelType(FuelType fuelType){
        if(fuelType==null){
            throw new IllegalArgumentException("Fuel type must not be null");
        }
        return fuelType;
    }

    private static int validateMileage(int mileage){
        if(mileage<0){
            throw new IllegalArgumentException("Mileage cannot be negative");
        }
        return mileage;
    }

    private static double validateEngineVolume(double engineVolume){
        if(!Double.isFinite(engineVolume)||engineVolume<=0){
            throw new IllegalArgumentException("Engine volume must be positive");
        }
        return engineVolume;
    }

    public void rentCar(){
        if(status!=CarStatus.AVAILABLE){
            throw new IllegalStateException("Car is not available");
        }
        status=CarStatus.RENTED;
    }

    public void returnCar(){
        if(status!=CarStatus.RENTED){
            throw new IllegalStateException("Car is not rented");
        }
        status=CarStatus.AVAILABLE;
    }

    public int calculateRentalPrice(int days){
        if(days<=0){
            throw new IllegalArgumentException("Days must be positive");
        }
        return price*days;
    }

    @Override
    public String toString(){
        return String.format(
                "Car{ID=%d, brand='%s', model='%s', plate='%s', "+
                        "year=%d, body='%s', price=%d, active=%b, "+
                        "status=%s, transmission=%s, fuelType=%s, "+
                        "color='%s', mileage=%d, engineVolume=%.1f}",
                carId,brand,model,numberPlate,year,body,
                price,active,status,transmission,fuelType,
                color,mileage,engineVolume
        );
    }
}
