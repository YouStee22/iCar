package com.example.icar.service;


import com.example.icar.models.CarAlreadyExistsException;
import com.example.icar.dao.CarDao;
import com.example.icar.models.CarDoesNotExistException;
import com.example.icar.models.car.Car;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CarServiceTest {

    @Mock
    private CarDao carDao;

    @InjectMocks
    private CarService carService;

    @Test
    public void testAddingCarTest() {
        //given
        Car car = new Car(null, "BMW", "E46", "VIN", "Petrol");

        //when
        carService.addCar(car);

        //then
        verify(carDao).addCar(car);
    }

    @Test
    public void testAddingCarThatExistsTest() {
        //given
        Car car = new Car(null, "BMW", "E46", "VIN", "Petrol");
        when(carDao.carExistByVin(car.getVin())).thenReturn(true);

        // when + then
        assertThrows(CarAlreadyExistsException.class, () -> carService.addCar(car));

        // verify
        verify(carDao, times(1)).carExistByVin(car.getVin());
        verify(carDao, never()).addCar(any());
    }


    @Test
    void testGetCarByIdTest() {
        // given
        int carId = 1;
        Car expectedCar = new Car(null, "BMW", "E46", "VIN123", "Petrol");

        when(carDao.getCarById(carId)).thenReturn(expectedCar);

        // when
        Car actualCar = carService.getCarById(carId);

        // then
        assertEquals(expectedCar, actualCar);
        verify(carDao, times(1)).getCarById(carId);
    }

    @Test
    void testGetCarById_CarNotFound_ThrowsException() {
        // given
        int carId = 99;
        when(carDao.getCarById(carId)).thenReturn(null);

        // when + then
        assertThrows(CarDoesNotExistException.class, () -> carService.getCarById(carId));

        // verify
        verify(carDao, times(1)).getCarById(carId);
    }

    //to ge car with wrong id?



}
