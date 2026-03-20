package com.example.icar.dao;

import com.example.icar.models.User;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.customizer.BindList;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import java.util.List;
import java.util.Optional;

@RegisterBeanMapper(User.class)
public interface UsersDao {

    @SqlQuery("SELECT id FROM users WHERE id = :id FOR UPDATE")
    Integer lockUserRow(@Bind("id") int id);

    @SqlUpdate("INSERT INTO users (name, email, password) VALUES (:name, :email, :password)")
    @GetGeneratedKeys("id")
    int addUser(@BindBean User user);

    @SqlQuery("SELECT COUNT(*) > 0 FROM users WHERE id = :id")
    boolean existsUserById(@Bind("id") int id);

    @SqlQuery("SELECT COUNT(*) > 0 FROM users WHERE email = :email")
    boolean existsByEmail(@Bind("email") String email);

    @SqlQuery("SELECT * FROM users WHERE id = :id")
    Optional<User> getUser(@Bind("id") int id);

    @SqlQuery("SELECT * FROM users")
    List<User> getUsers();

    @SqlQuery("SELECT id, name, email, password, active, insurance_alert, inspection_alert FROM users WHERE email = :user.email")
    Optional<User> getUserByEmail(@BindBean("user") User user);

    @SqlUpdate("UPDATE users SET active = 1 WHERE id = :userId")
    void activateUser(@Bind("userId") int userId);

    @SqlQuery("SELECT id, name, email FROM users WHERE id IN (<ids>)")
    List<User> getUsersBasicByIds(@BindList("ids") List<Integer> ids);

    @SqlUpdate("UPDATE users SET insurance_alert = :insurance_alert, inspection_alert = :inspection_alert WHERE id = :id")
    void updateUserSettings(@BindBean User user);
}

