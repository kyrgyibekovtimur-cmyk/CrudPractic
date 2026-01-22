package services;

import models.Car;

public interface CarService {

    void createCar(Car car);

    Car getCarById(long id);
    Car[] getAllCars();
    void updateCar(long id, Car newCar);
    void deleteCarById(long id);

}
