package com.example.icar;

import com.example.icar.models.car.Car;
import com.example.icar.service.CarService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
@CrossOrigin("*")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping
    public List<Car> getAllSignedCars(@RequestParam(required = false) String token, @RequestParam("user_id") int userId) {

        if (token == null || token.equals("null") || token.isEmpty()) {
            System.out.println("No token provided!");
            return null;
        }

        return carService.getAllCarsBasedOnId(userId);
    }

    @GetMapping("/getCars")
    public List<Car> getAllCarsExceptOwns(@RequestParam("userId") int userId, @RequestParam(required = false) String token) {

        if (token == null || token.equals("null") || token.isEmpty()) {
            System.out.println("No token provided!");
            return null;
        }

        return carService.getAllCars(userId);
    }

    @DeleteMapping("/delete")
    public void deleteCar(@RequestParam("carId") int carId, @RequestParam("userId") int userId, @RequestParam(required = false) String token) {
        if (token == null || token.equals("null") || token.isEmpty()) {
            System.out.println("No token provided!");
            return;
        }
        carService.removeCar(userId, carId);
    }

    @PostMapping("/add")
    public void addCar(@RequestBody Car car, @RequestParam(required = false) String token) {

        if (token == null || token.equals("null") || token.isEmpty()) {
            System.out.println("No token provided!");
        } else {
            carService.addCar(car);
        }
    }
                                            //car jest redundannte
    @GetMapping("/car/{carId}")                 //pow. dwoch parametor ?=2 & itd  requesParam!!!!       i usunac /car
    public Car getCarById(@PathVariable int carId, @RequestParam(required = false) String token) {

        if (token == null || token.equals("null") || token.isEmpty()) {
            System.out.println("No token provided!");
            return null;
        }

        return carService.getCarById(carId);
    }

    @PostMapping("/car/sign")
    public ResponseEntity<Void> signCarForUser(@RequestParam int userId, @RequestParam int carId, @RequestParam String token) {

        if (token == null || token.equals("null") || token.isEmpty()) {
            System.out.println("No token provided!");
            return null;
        }

        carService.signUserToCar(userId, carId);
        return ResponseEntity.ok().build();
    }
}
