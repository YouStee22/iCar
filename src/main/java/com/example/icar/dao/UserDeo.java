package com.example.icar.dao;

import com.example.icar.models.user.User;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

@RegisterBeanMapper(User.class)
public interface UserDeo {

    @SqlUpdate("""
        INSERT INTO users (name, email, password)
        VALUES (:name, :email, :password)
    """)
    @GetGeneratedKeys("id")
    int addUser(@BindBean User user);
    //jeszcze sprawdzic czy uzytkownik o takim amailu nie istanije

    @SqlQuery("""
        SELECT COUNT(*) > 0
        FROM users
        WHERE email = :email
    """)
    boolean existsByEmail(@Bind("email") String email);

    @SqlQuery("SELECT * FROM users WHERE id = :id")
    Optional<User> getUser(@Bind("id") int id);

    @SqlQuery("SELECT * FROM users")
    List<User> getUsers();

    @SqlQuery("SELECT id, name, email, active FROM users WHERE email = :user.email AND password = :user.password")
    Optional<User> getUserByEmail(@BindBean("user") User user);

    @SqlUpdate("""
        UPDATE users
        SET active = 1
        WHERE id = :userId
    """)
    void activateUser(@Bind("userId") int userId);
}

