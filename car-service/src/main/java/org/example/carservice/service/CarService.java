package org.example.carservice.service;

import org.example.carservice.model.Car;

import java.util.List;

public interface CarService {
    Car createCar(Car car);
    Car updateCar(Integer id, Car car);
    boolean deleteCar(Integer id);
    List<Car> getAllCars();
    Car getCarById(Integer id);
}
