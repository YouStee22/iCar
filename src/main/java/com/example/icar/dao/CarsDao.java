package com.example.icar.dao;

import com.example.icar.models.Car;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.customizer.BindList;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import java.util.List;

@RegisterBeanMapper(Car.class)
public interface CarsDao {

    @SqlUpdate("""
        INSERT INTO cars (photo, name, model, vin, fuel)
        VALUES (:photo, :name, :model, :vin, :fuel)
    """)
    void addCar(@BindBean Car car);

    @SqlQuery("SELECT * FROM cars WHERE id IN (<carIds>)")
    List<Car> getCarsByIds(@BindList("carIds") List<Integer> carIds);

    @SqlQuery("SELECT EXISTS(SELECT 1 FROM cars WHERE vin = :vin)")
    boolean carExistByVin(@Bind("vin") String vin);

    @SqlQuery("SELECT * FROM cars WHERE id = :id")
    Car getCarById(@Bind("id") int id);

    @SqlQuery("SELECT * FROM cars")
    List<Car> getAllCars();

    @SqlUpdate("DELETE FROM cars WHERE id = :carId")
    void removeCar(@Bind("carId") int carId);

    @SqlQuery("SELECT EXISTS(SELECT 1 FROM cars WHERE id = :id)")
    boolean carExistsById(@Bind("id") int id);

    @SqlUpdate("""
    UPDATE cars SET photo = :photo, name = :name, model = :model, registration = :registration, vin = :vin, fuel = :fuel, insurance_date = :insurance_date, 
        inspection_date = :inspection_date, first_registration = :first_registration, weight = :weight, curb_weight = :curb_weight, tires=:tires WHERE id = :id
    """)
    int updateCar(@BindBean Car car);
}
