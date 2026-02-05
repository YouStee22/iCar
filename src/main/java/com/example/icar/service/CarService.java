package com.example.icar.service;

import com.example.icar.dao.UsersCarsDao;
import com.example.icar.dao.UsersDao;
import com.example.icar.models.User;
import com.example.icar.models.exceptions.CarAlreadyExistsException;
import com.example.icar.dao.CarsDao;
import com.example.icar.models.Car;
import com.example.icar.models.exceptions.CarDoesNotExistException;
import com.example.icar.models.exceptions.UserDoesNotExistsException;
import com.example.icar.service.email.EmailClient;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class CarService {

    private final CarsDao carsDao;

    private final UsersCarsDao users_carsDao;

    private final UsersDao usersDao;

    private final EmailClient emailClient;

    public CarService(CarsDao carsDao, UsersCarsDao usersCars, UsersDao usersDao, EmailClient emailClient) {
        this.carsDao = carsDao;
        users_carsDao = usersCars;
        this.usersDao = usersDao;
        this.emailClient = emailClient;
    }

    public void signUserToCar(int userId, int carId) {
        List<Integer> usersIds = users_carsDao.usersToWhichCarBelongs(carId);
        Optional<User> userToAdd = usersDao.getUser(userId);

        if (!usersIds.isEmpty()) {
            List<User> ownersOfCar = usersDao.getUsersByIds(usersIds);
            for (User user : ownersOfCar) {
                System.out.println("Wysyłam do uzytkownika " + user.getEmail());
                emailClient.sendEmailWithRequestToAddCar(user, userToAdd.orElse(null), "token");
            }
        }

        users_carsDao.addUserToCar(userId, carId);
    }

    public void addCar(Car car) {                                                   //jak nie to globalny identyfikator - UUID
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
}
