package servicesimpl;

import models.Car;
import services.CarService;

public class CarServiceImpl implements CarService {

    private Car[] cars = new Car[10];
    int count = 0;
    @Override
    public void createCar(Car car) {
        cars[count++]= car;
        if (car == null)
            throw new RuntimeException("car null bolboit");
        cars[count++] = car;
        System.out.println("car coshuldu: " + car.getName());
    }

    @Override
    public Car getCarById(long id) {
        for (Car car: cars){
            if(car.getId()==id){
                return car;

            }
        }throw new RuntimeException("mynday id menen car jok");

    }

    @Override
    public Car[] getAllCars() {
        return cars;
    }

    @Override
    public void updateCar(long id, Car newCar) {
        Car oldCar = getCarById(id);
        oldCar.setModels(newCar.getModels());
        oldCar.setName(newCar.getName());
        oldCar.setPrice(newCar.getPrice());
        oldCar.setIssuedDate(newCar.getIssuedDate());
        oldCar.setCarType(newCar.getCarType());
        System.out.println("Car janyrdy"+oldCar.getName());



    }

    @Override
    public void deleteCarById(long id) {
        if (id <= 0) throw new IllegalArgumentException("Id <= 0 bolboit");
        for (int i = 0; i < cars.length; i++) {
            if (cars[i] != null && cars[i].getId() == id) {
                System.out.println("car ochuruldy: " + cars[i].getName());
                cars[i] = null;
                return;
            }
        }
        throw new RuntimeException("library myndai id menen tabylgan jok");
            }

        }


