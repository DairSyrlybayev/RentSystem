public class CarTest {
    public static void main(String[] args) {

        Car car1=new Car("Toyota","Camry","777DDD04",2023,"Sedan",15000);
        Car car2=new Car("BMW","X5","101AAA01",2026,"SUV",25000);

        check("Car brand is saved",car1.getBrand().equals("Toyota"));
        check("Car model is saved",car1.getModel().equals("Camry"));
        check("Car IDs are unique",car1.getId()!=car2.getId());

        check("Minimum year is accepted",car1.getYear()==2023);
        check("Maximum year is accepted",car2.getYear()==2026);
        check("Zero mileage is accepted",car1.getMileage()==0);

        car1.rentCar();
        check("Car can be rented",car1.getStatus()==Car.CarStatus.RENTED);

        car1.returnCar();
        check("Car can be returned",car1.getStatus()==Car.CarStatus.AVAILABLE);

        check("Rental price is calculated correctly",
                car1.calculateRentalPrice(3)==45000);

        Agency agency=new Agency(2);
        agency.addCar(car1);
        agency.addCar(car2);

        check("Cars are added",agency.getCarCount()==2);

        check("Car can be found by ID",
                agency.findCarById(car1.getId())==car1);

        check("Average price is correct",
                agency.calculateAveragePrice()==20000);

        check("Cars can be counted by status",
                agency.countCarsByStatus(Car.CarStatus.AVAILABLE)==2);

        check("Car can be removed",
                agency.removeCarById(car1.getId()));

        check("Car count updates after removal",
                agency.getCarCount()==1);

        // Invalid tests
        boolean invalidYear=false;

        try{
            new Car("Toyota","Camry","555EEE04",2020,"Sedan",15000);
        }catch(IllegalArgumentException e){
            invalidYear=true;
        }

        check("Invalid year is rejected",invalidYear);

        boolean invalidPrice=false;

        try{
            new Car("BMW","X5","666FFF04",2025,"SUV",-100);
        }catch(IllegalArgumentException e){
            invalidPrice=true;
        }

        check("Invalid price is rejected",invalidPrice);

        boolean invalidDays=false;

        try{
            car1.calculateRentalPrice(0);
        }catch(IllegalArgumentException e){
            invalidDays=true;
        }

        check("Invalid rental days are rejected",invalidDays);

        boolean fullAgency=false;
        Agency smallAgency=new Agency(1);
        smallAgency.addCar(car1);

        try{
            smallAgency.addCar(car2);
        }catch(IllegalStateException e){
            fullAgency=true;
        }

        check("Full agency rejects additional cars",fullAgency);
    }

    public static void check(String name,boolean result){
        System.out.println((result?"PASS: ":"FAIL: ")+name);
    }
}
