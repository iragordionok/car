package org.example.carservice.service.impl;

import org.example.carservice.model.Car;
import org.example.carservice.repository.CarRepository;
import org.example.carservice.service.CarService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CarServiceImpl implements CarService {
    private final CarRepository carRepository;

    public CarServiceImpl(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @Transactional
    public Car createCar(Car car) {
        return carRepository.save(car);
    }


    public Car getCarById(Integer id) {
        return carRepository.findById(id).orElse(null);
    }

    @Transactional
    public Car updateCar(Integer id, Car car) {
        Car existingCar = carRepository.findById(id).orElse(null);
        if (existingCar != null) {
            existingCar.setModel(car.getModel());
            existingCar.setColor(car.getColor());
            existingCar.setPrice(car.getPrice());
            return carRepository.save(existingCar);
        }
        return null;
    }

    @Transactional
    public boolean  deleteCar(Integer id) {
        if (carRepository.existsById(id)) {
            carRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Car> getAllCars() {
        return carRepository.findAll();
    }
}
