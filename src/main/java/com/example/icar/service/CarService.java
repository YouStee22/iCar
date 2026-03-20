package com.example.icar.service;

import com.example.icar.dao.UsersCarsDao;
import com.example.icar.dao.UsersDao;
import com.example.icar.models.User;
import com.example.icar.models.exceptions.CarAlreadyExistsException;
import com.example.icar.dao.CarsDao;
import com.example.icar.models.Car;
import com.example.icar.models.exceptions.CarDoesNotExistException;
import com.example.icar.models.exceptions.UserDoesNotExistsException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class CarService {

    private final CarsDao carsDao;

    private final UsersCarsDao users_carsDao;

    private final UsersDao usersDao;

    public CarService(CarsDao carsDao, UsersCarsDao usersCars, UsersDao usersDao) {
        this.carsDao = carsDao;
        users_carsDao = usersCars;
        this.usersDao = usersDao;
    }

    public void signUserToCar(int userId, int carId) {
        users_carsDao.addUserToCar(userId, carId);
    }

    @Transactional
    public void addCar(int userId, Car car) throws InterruptedException {         //moze mozna sleep i na dwa konta cos dodać    //jak nie to globalny identyfikator - UUID
        usersDao.lockUserRow(userId);

        if (carsDao.carExistByVin(car.getVin()))
            throw new CarAlreadyExistsException("Car with VIN " + car.getVin() + " already exists");

        carsDao.addCar(car);
    }

    public void removeCar(int userId, int carId) {
        if (!carsDao.carExistsById(carId)) {
            throw new CarDoesNotExistException("Car with VIN " + carId + " does not exist");
        }
        users_carsDao.removeCarFromUsersList(userId, carId);
    }

    public List<Car> getAllCars(int userId) {
        List<Integer> userCars = users_carsDao.getCarIdsByUserId(userId);
        List<Car> cars = carsDao.getAllCars();

        Set<Integer> userCarIds = new HashSet<>(userCars);

        return cars.stream()
                .filter(car -> !userCarIds.contains(car.getId()))
                .toList();
    }

    public List<Car> getAllCarsBasedOnId(int user_id) {
        if (!usersDao.existsUserById(user_id)) {
            throw new UserDoesNotExistsException("User " + user_id + " does not exist");
        }
        List<Integer> carIds = users_carsDao.getCarIdsByUserId(user_id);
        if (carIds == null || carIds.isEmpty()) {
            return List.of();
        }

        return carsDao.getCarsByIds(carIds);
    }

    public Car getCarById(int carId) {
        if (!carsDao.carExistsById(carId))
            throw new CarDoesNotExistException("Car with ID " + carId + " does not exist");

        return carsDao.getCarById(carId);
    }

    public List<User> getUsersThatBelongsToCar(int carId) {                     //obsluga błedu?
        List<Integer> usersIds = users_carsDao.getUserIdsByCarId(carId);
        List<User> owners = usersDao.getUsersBasicByIds(usersIds);
        System.out.println(owners);

        return owners;
    }

    public ResponseEntity<?> updateCar(@PathVariable int carId, @RequestBody Car car) {
        car.setId(carId);
        Car existing = carsDao.getCarById(carId);

        if (!existing.getVin().equals(car.getVin())) {
            return ResponseEntity
                    .badRequest()
                    .body("VIN cannot be modified");
        }

        int updated = carsDao.updateCar(car);
        if (updated == 0)
            return ResponseEntity.notFound().build();

        return ResponseEntity.noContent().build();
    }
}
