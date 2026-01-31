package com.example.icar;

import com.example.icar.models.Car;
import com.example.icar.service.CarService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping                         //przeniesc do headera
    public List<Car> getAllSignedCars(@RequestParam("user_id") int userId) {
        return carService.getAllCarsBasedOnId(userId);
    }

    @GetMapping("/getCars")
    public List<Car> getAllCarsExceptOwns(@RequestParam("userId") int userId) {
        return carService.getAllCars(userId);
    }

    @DeleteMapping("/delete")
    public void deleteCar(@RequestParam("carId") int carId, @RequestParam("userId") int userId) {
        carService.removeCar(userId, carId);
    }

    @PostMapping("/add")
    public void addCar(@RequestBody Car car) {
        carService.addCar(car);
    }
                                            //car jest redundannte
    @GetMapping("/car/{carId}")
    public Car getCarById(@PathVariable int carId) {
        return carService.getCarById(carId);
    }

    @PostMapping("/car/sign")
    public ResponseEntity<Void> signCarForUser(@RequestParam int userId, @RequestParam int carId) {
        carService.signUserToCar(userId, carId);
        return ResponseEntity.ok().build();
    }
}
