public class Agency {
    private Car[] cars;
    private int carCount;

    public Agency(int capacity){
        if(capacity<=0){
            throw new IllegalArgumentException("Capacity must be positive");
        }
        cars=new Car[capacity];
        carCount=0;
    }

    public int getCarCount(){return carCount;}

    public void addCar(Car car){
        if(car==null){
            throw new IllegalArgumentException("Car cannot be null");
        }
        if(carCount==cars.length){
            throw new IllegalStateException("Agency is full");
        }
        cars[carCount]=car;
        carCount++;
    }

    public void printAll(){
        if(carCount==0){
            System.out.println("Agency is empty");
            return;
        }
        for(int i=0;i<carCount;i++){
            System.out.println(cars[i]);
        }
    }
}