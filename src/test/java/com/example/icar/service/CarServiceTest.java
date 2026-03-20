package com.example.icar.service;


import com.example.icar.dao.UsersCarsDao;
import com.example.icar.dao.UsersDao;
import com.example.icar.models.exceptions.CarAlreadyExistsException;
import com.example.icar.dao.CarsDao;
import com.example.icar.models.exceptions.CarDoesNotExistException;
import com.example.icar.models.Car;
import com.example.icar.models.exceptions.UserDoesNotExistsException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.concurrent.*;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CarServiceTest {

    @Mock
    private CarsDao carsDao;

    @InjectMocks
    private CarService carService;

    @Mock
    private UsersCarsDao usersCarsDao;

    @Mock
    private UsersDao usersDao;

    private final Car car = new Car(null, "BMW", "E46", "VIN", "Petrol", null);

    @Test
    public void testAddingCarTest() throws InterruptedException {
        //given
        //Car defined as field
        //when
        carService.addCar(1,car);

        //then
        verify(carsDao).addCar(car);
    }

    @Test
    public void testAddingCarThatExistsTest() {
        //given
        //Car defined as field
        when(carsDao.carExistByVin(car.getVin())).thenReturn(true);

        // when + then
        assertThrows(CarAlreadyExistsException.class, () -> carService.addCar(1,car));

        // verify
        verify(carsDao, times(1)).carExistByVin(car.getVin());
        verify(carsDao, never()).addCar(any());
    }


    @Test
    void testGetCarByIdTest() {
        // given
        int carId = 1;
        //Car defined as field

        when(carsDao.carExistsById(carId)).thenReturn(true);
        when(carsDao.getCarById(carId)).thenReturn(car);

        // when
        Car actualCar = carService.getCarById(carId);

        // then
        assertEquals(car, actualCar);
        verify(carsDao, times(1)).getCarById(carId);
    }

    @Test
    void testGetCarByIdCarDoesNotExistThrowsException() {
        //given
        int carId = 99;

        //when + then
        when(carsDao.carExistsById(carId)).thenReturn(false);

        assertThrows(CarDoesNotExistException.class, () -> carService.getCarById(carId));

        verify(carsDao).carExistsById(carId);
        verify(carsDao, never()).getCarById(anyInt());
    }

    @Test
    void removeCarFromUserList() {
        // given
        int userId = 1;
        int carId = 10;

        when(carsDao.carExistsById(carId)).thenReturn(true);
        // when
        carService.removeCar(userId, carId);

        // then
        verify(usersCarsDao).removeCarFromUsersList(userId, carId);
        verifyNoMoreInteractions(usersCarsDao);
    }

    @Test
    void shouldThrowExceptionWhenCarDoesNotExist() {
        // given
        int userId = 1;
        int carId = 10;

        when(carsDao.carExistsById(carId)).thenReturn(false);

        // when + then
        assertThrows(CarDoesNotExistException.class, () -> carService.removeCar(userId, carId));

        verify(usersCarsDao, never()).removeCarFromUsersList(anyInt(), anyInt());
    }

    @Test
    void getAllCarsByIdTest() {
        int userId = 1;
        List<Integer> carIds = List.of(1);

        List<Car> expected = List.of(new Car(null, "BMW", "E46", "VIN", "Petrol", null));

        when(usersDao.existsUserById(userId)).thenReturn(true);
        when(usersCarsDao.getCarIdsByUserId(userId)).thenReturn(carIds);
        when(carsDao.getCarsByIds(carIds)).thenReturn(expected);

        List<Car> result = carService.getAllCarsBasedOnId(userId);

        assertEquals(expected, result);
    }

    @Test
    void getAllCarsByIdThatDoesNotExistThrowsException() {
        // given
        int userId = 99;

        when(usersDao.existsUserById(userId)).thenReturn(false);

        // when + then
        assertThrows(UserDoesNotExistsException.class, () -> carService.getAllCarsBasedOnId(userId));

        verify(usersDao).existsUserById(userId);
        verifyNoInteractions(usersCarsDao, carsDao);
    }

}
