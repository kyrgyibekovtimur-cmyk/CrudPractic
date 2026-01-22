package models;

import enums.CarType;

import java.time.LocalDate;

public class Car {
    private long id;
    private String models;
    private String name;
    private double price;
    private LocalDate issuedDate;
    private CarType carType;

    public Car(long id, String models, String name, double price, LocalDate issuedDate, CarType carType) {
        this.id = id;
        this.models = models;
        this.name = name;
        this.price = price;
        this.issuedDate = issuedDate;
        this.carType = carType;
    }

    public Car() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getModels() {
        return models;
    }

    public void setModels(String models) {
        this.models = models;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public LocalDate getIssuedDate() {
        return issuedDate;
    }

    public void setIssuedDate(LocalDate issuedDate) {
        this.issuedDate = issuedDate;
    }

    public CarType getCarType() {
        return carType;
    }

    public void setCarType(CarType carType) {
        this.carType = carType;
    }

    @Override
    public String toString() {
        return "Car{" +
                "id=" + id +
                ", models='" + models + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", issuedDate=" + issuedDate +
                ", CarType=" + carType +
                '}';
    }
}

