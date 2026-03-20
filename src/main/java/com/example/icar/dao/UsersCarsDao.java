package com.example.icar.dao;

import com.example.icar.models.Car;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import java.util.List;

@RegisterBeanMapper(Car.class)
public interface UsersCarsDao {
                                                    //zminic z users_cars na usersCars
    @SqlQuery("SELECT car_id FROM user_cars WHERE user_id = :userId")
    List<Integer> getCarIdsByUserId(@Bind("userId") int userId);
                                                                //rozdzielic np do userDao
    @SqlUpdate("INSERT INTO user_cars (user_id, car_id) VALUES (:userId, :carId)")
    void addUserToCar(@Bind("userId") int userId, @Bind("carId") int carId);

    @SqlUpdate("DELETE FROM user_cars WHERE user_id = :userId AND car_id = :carId")
    void removeCarFromUsersList(@Bind("userId") int userId, @Bind("carId") int carId);

    @SqlQuery("SELECT user_id FROM user_cars WHERE car_id = :carId")
    List<Integer> getUserIdsByCarId(@Bind("carId") int carId);

}


