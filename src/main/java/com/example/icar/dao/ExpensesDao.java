package com.example.icar.dao;

import com.example.icar.models.Expense;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import java.util.List;

@RegisterBeanMapper(Expense.class)
public interface ExpensesDao {

    @SqlUpdate("""
        INSERT INTO expenses (car_id, text, price, payer_user_ids, split_values) VALUES (:carId, :text, :price, :payer_user_ids, :split_values) ON DUPLICATE KEY UPDATE price = price + VALUES(price)
    """)
    void addOrSumExpense(@BindBean Expense expense);

    @SqlQuery("SELECT * FROM expenses")
    List<Expense> getAllExpenses();

    @SqlQuery("SELECT * FROM expenses WHERE car_id = :carId")
    List<Expense> getExpensesByCarId(@Bind("carId") int carId);

    @SqlQuery("SELECT EXISTS(SELECT 1 FROM expenses WHERE id = :id)")
    boolean expenseExistsById(@Bind("id") int id);

    @SqlQuery("SELECT EXISTS(SELECT 1 FROM cars WHERE id = :carId)")
    boolean carExistsById(@Bind("carId") int carId);

    @SqlUpdate("DELETE FROM expenses WHERE id = :id")
    int deleteExpenseById(@Bind("id") int id);
}