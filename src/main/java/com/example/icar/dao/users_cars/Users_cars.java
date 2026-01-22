package com.example.icar.dao.users_cars;

import com.example.icar.models.car.Car;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import java.util.List;

@RegisterBeanMapper(Car.class)
public interface Users_cars {

    @SqlQuery("""
        SELECT car_id FROM user_cars WHERE user_id = :userId
    """)
    List<Integer> getCarIdsByUserId(@Bind("userId") int userId);

    @SqlUpdate("""
        INSERT INTO user_cars (user_id, car_id)
        VALUES (:userId, :carId)
    """)
    void addUserToCar(
            @Bind("userId") int userId,
            @Bind("carId") int carId
    );

    @SqlUpdate("""
        DELETE FROM user_cars WHERE user_id = :userId AND car_id = :carId
    """)
    void removeCarFromUsersList(@Bind("userId") int userId, @Bind("carId") int carId);}
