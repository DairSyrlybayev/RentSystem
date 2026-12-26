class Main {
    public static void main(String[] args) {
        Agency agency=new Agency(5);

        System.out.println("Cars: "+agency.getCarCount());

        Car car1=new Car("Toyota","Camry","777DDD04",2024,"Sedan",15000);
        Car car2=new Car("BMW","X5","101AAA01",2025,"SUV",25000);

        Car car3=new Car("Hyundai","Tucson","222BBB02",2026,"SUV",18000,
                true,Car.CarStatus.AVAILABLE,Car.Transmission.AUTOMATIC,
                Car.FuelType.HYBRID,"Blue",500,2.0);

        car1.setBrand("Toyota");
        car1.setModel("Camry");
        car1.setPlate("777DDD04");
        car1.setYear(2024);
        car1.setBody("Sedan");
        car1.setPrice(16000);
        car1.setActive(true);
        car1.setStatus(Car.CarStatus.AVAILABLE);
        car1.setTransmission(Car.Transmission.AUTOMATIC);
        car1.setFuelType(Car.FuelType.PETROL);
        car1.setColor("Black");
        car1.setMileage(1000);
        car1.setEngineVolume(2.4);

        System.out.println("\nCar information:");
        System.out.println("ID: "+car1.getId());
        System.out.println("Brand: "+car1.getBrand());
        System.out.println("Model: "+car1.getModel());
        System.out.println("Plate: "+car1.getPlate());
        System.out.println("Year: "+car1.getYear());
        System.out.println("Body: "+car1.getBody());
        System.out.println("Price: "+car1.getPrice());
        System.out.println("Active: "+car1.isActive());
        System.out.println("Status: "+car1.getStatus());
        System.out.println("Transmission: "+car1.getTransmission());
        System.out.println("Fuel type: "+car1.getFuelType());
        System.out.println("Color: "+car1.getColor());
        System.out.println("Mileage: "+car1.getMileage());
        System.out.println("Engine volume: "+car1.getEngineVolume());

        agency.addCar(car1);
        agency.addCar(car2);
        agency.addCar(car3);

        System.out.println("\nCars: "+agency.getCarCount());

        System.out.println("\nAll cars:");
        agency.printAll();

        System.out.println("\nAverage price: "+agency.calculateAveragePrice());

        System.out.println("\nFind car:");
        System.out.println(agency.findCarById(car2.getId()));

        System.out.println("\nRental:");
        System.out.println("Price for 3 days: "+car1.calculateRentalPrice(3));

        car1.rentCar();

        System.out.println("Rented cars: "+agency.countCarsByStatus(Car.CarStatus.RENTED));

        agency.printCarsByStatus(Car.CarStatus.RENTED);

        car1.returnCar();

        System.out.println("Available cars: "+agency.countCarsByStatus(Car.CarStatus.AVAILABLE));

        System.out.println("\nRemove car:");

        System.out.println("Removed: "+agency.removeCarById(car2.getId()));

        System.out.println("Cars: "+agency.getCarCount());

        agency.printAll();

        System.out.println("\nEmpty agency:");
        Agency emptyAgency=new Agency(2);
        emptyAgency.printAll();
        System.out.println("Average price: "+emptyAgency.calculateAveragePrice());

        System.out.println("\nTesting full agency:");
        Agency smallAgency=new Agency(1);

        smallAgency.addCar(new Car("Hyundai","Tucson","111ADM01",2024,"SUV",12000));

        try{
            smallAgency.addCar(new Car("Kia","Rio","444DDD04",2025,"Sedan",10000));
        }catch(IllegalStateException e){
            System.out.println("Rejected: "+e.getMessage());
        }

        System.out.println("\nTesting validation:");

        try{
            new Car("Toyota","Camry","555EEE04",2020,"Sedan",15000);
        }catch(IllegalArgumentException e){
            System.out.println("Rejected: "+e.getMessage());
        }
    }
}
