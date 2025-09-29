package org.example.carservice;

import org.example.carservice.model.Car;
import org.example.carservice.repository.CarRepository;
import org.example.carservice.service.impl.CarServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class CarServiceImplUnitTes {
    @Mock
    private CarRepository carRepository;

    @InjectMocks
    private CarServiceImpl carService;

    @Test
    void testCreateUser() {
        Car car = new Car(1, "BMW", "black", 5000000.0);
        when(carRepository.save(any())).thenReturn(car);
        Car result = carService.createCar(car);
        assertEquals("Nick",result.getModel());
    }

    @Test
    void testUpdateCar() {
        Car carexist = new Car(1, "BMW", "black", 5000000.0);
        when(carRepository.findById(1)).thenReturn(Optional.of(carexist));
        when(carRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));
        Car updatecar = carService.updateCar(1, new Car(null, "Lada", "black", 1000000.0));
        assertEquals("Lada",updatecar.getModel());

    }

    @Test
    void testDeleteUser() {
        when(carRepository.existsById(1)).thenReturn(true);
        boolean d = carService.deleteCar(1);
        assertEquals(true,d);
        verify(carRepository).deleteById(1);
    }

    @Test
    void testGetCarById_Found() {
        Car car = new Car(1, "BMW", "black", 5000000.0);

        when(carRepository.findById(1)).thenReturn(Optional.of(car));

        Car result = carService.getCarById(1);

        assertNotNull(result);
        assertEquals("BMW", result.getModel());
        verify(carRepository).findById(1);
    }

    @Test
    void testGetAllCars() {
        Car car1 = new Car(1, "BMW", "black", 5000000.0);
        Car car2 = new Car(2, "Honda", "black", 3000000.0);

        when(carRepository.findAll()).thenReturn(Arrays.asList(car1, car2));

        List<Car> result = carService.getAllCars();

        assertEquals(2, result.size());
        assertEquals("Toyota", result.get(0).getModel());
        assertEquals("Honda", result.get(1).getModel());
        verify(carRepository).findAll();
    }


}
