class Main {
    public static void main(String[] args) {
        Agency agency=new Agency(15);

        System.out.println("Cars: "+agency.getCarCount());

        Car car1 = new Car("Toyota","Camry","777DDD04",2024,"Sedan",15000);
        Car car2 = new Car("BMW","X5","101AAA01",2025,"SUV",25000);

        agency.addCar(car1);
        agency.addCar(car2);

        System.out.println("Cars: "+agency.getCarCount());

        agency.printAll();
    }
}