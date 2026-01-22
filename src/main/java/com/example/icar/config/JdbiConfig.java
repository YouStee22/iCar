package com.example.icar.config;

import com.example.icar.dao.CarDao;
import com.example.icar.dao.CodeDao;
import com.example.icar.dao.ExpensesDao;
import com.example.icar.dao.UserDeo;
import com.example.icar.dao.users_cars.Users_cars;
import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.sqlobject.SqlObjectPlugin;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;


//autoryzacja i autentykacja

//Dwie role admin i user
@Configuration
public class JdbiConfig {

    @Bean
    public Jdbi jdbi(DataSource dataSource) {
        Jdbi jdbi = Jdbi.create(dataSource);
        jdbi.installPlugin(new SqlObjectPlugin());
        return jdbi;
    }

    @Bean
    public CarDao carDao(Jdbi jdbi) {
        return jdbi.onDemand(CarDao.class);
    }

    @Bean
    public ExpensesDao expensesDao(Jdbi jdbi) {
        return jdbi.onDemand(ExpensesDao.class);
    }

    @Bean
    public UserDeo userDao(Jdbi jdbi) {
        return jdbi.onDemand(UserDeo.class);
    }

    @Bean
    public CodeDao codeDao(Jdbi jdbi) {
        return jdbi.onDemand(CodeDao.class);
    }

    @Bean
    public Users_cars users_carsDao(Jdbi jdbi) {
        return jdbi.onDemand(Users_cars.class);
    }
}
