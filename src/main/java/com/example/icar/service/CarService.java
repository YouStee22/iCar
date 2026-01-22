package com.example.icar.service;

import com.example.icar.dao.users_cars.Users_cars;
import com.example.icar.models.CarAlreadyExistsException;
import com.example.icar.dao.CarDao;
import com.example.icar.models.car.Car;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class CarService {

    private final CarDao carDao;

    private final Users_cars users_cars;

    public CarService(CarDao carDao, Users_cars usersCars) {
        this.carDao = carDao;
        users_cars = usersCars;
    }

    public void signUserToCar(int userId, int carId) {
        users_cars.addUserToCar(userId, carId);
    }

    public void addCar(Car car) {                                                   //jak nie to globalny identyfikator - UUID
        if (carDao.carExistByVin(car.getVin())) {
            throw new CarAlreadyExistsException("Car with VIN " + car.getVin() + " already exists");
        }
        carDao.addCar(car);
    }

    public void removeCar(int userId, int carId) {  //zleeeeeeeeeeeee ma byc po id zytkownika z listy a nie cale autp
        users_cars.removeCarFromUsersList(userId, carId);
    }

    public List<Car> getAllCars(int userId) {
        List<Integer> userCars = users_cars.getCarIdsByUserId(userId);
        List<Car> cars = carDao.getAllCars();

        Set<Integer> userCarIds = new HashSet<>(userCars);

        return cars.stream()
                .filter(car -> !userCarIds.contains(car.getId()))
                .toList();
    }

    public List<Car> getAllCarsBasedOnId(int user_id) {
        List<Integer> carIds = users_cars.getCarIdsByUserId(user_id);
        if (carIds == null || carIds.isEmpty()) {
            return List.of();
        }

        return carDao.getCarsByIds(carIds);
    }

    public Car getCarById(int carId) {
        return carDao.getCarById(carId);
    }
}
