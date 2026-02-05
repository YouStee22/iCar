package com.example.icar.config;

import com.example.icar.dao.CarsDao;
import com.example.icar.dao.CodesDao;
import com.example.icar.dao.ExpensesDao;
import com.example.icar.dao.UsersDao;
import com.example.icar.dao.UsersCarsDao;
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
    public CarsDao carDao(Jdbi jdbi) {
        return jdbi.onDemand(CarsDao.class);
    }

    @Bean
    public ExpensesDao expensesDao(Jdbi jdbi) {
        return jdbi.onDemand(ExpensesDao.class);
    }

    @Bean
    public UsersDao userDao(Jdbi jdbi) {
        return jdbi.onDemand(UsersDao.class);
    }

    @Bean
    public CodesDao codeDao(Jdbi jdbi) {
        return jdbi.onDemand(CodesDao.class);
    }

    @Bean
    public UsersCarsDao users_carsDao(Jdbi jdbi) {
        return jdbi.onDemand(UsersCarsDao.class);
    }
}
