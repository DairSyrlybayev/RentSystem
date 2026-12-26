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

    public Car findCarById(int id){
        if(id<=0){
            throw new IllegalArgumentException("ID must be positive");
        }

        for(int i=0;i<carCount;i++){
            if(cars[i].getId()==id){
                return cars[i];
            }
        }
        return null;
    }

    public boolean removeCarById(int id){
        if(id<=0){
            throw new IllegalArgumentException("ID must be positive");
        }

        for(int i=0;i<carCount;i++){
            if(cars[i].getId()==id){
                for(int j=i;j<carCount-1;j++){
                    cars[j]=cars[j+1];
                }
                cars[carCount-1]=null;
                carCount--;
                return true;
            }
        }
        return false;
    }

    public double calculateAveragePrice(){
        if(carCount==0){
            return 0;
        }

        int total=0;
        for(int i=0;i<carCount;i++){
            total+=cars[i].getPrice();
        }
        return (double)total/carCount;
    }

    public int countCarsByStatus(Car.CarStatus status){
        if(status==null){
            throw new IllegalArgumentException("Status cannot be null");
        }

        int count=0;
        for(int i=0;i<carCount;i++){
            if(cars[i].getStatus()==status){
                count++;
            }
        }
        return count;
    }

    public void printCarsByStatus(Car.CarStatus status){
        if(status==null){
            throw new IllegalArgumentException("Status cannot be null");
        }

        for(int i=0;i<carCount;i++){
            if(cars[i].getStatus()==status){
                System.out.println(cars[i]);
            }
        }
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
