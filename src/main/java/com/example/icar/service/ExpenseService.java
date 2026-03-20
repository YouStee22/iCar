package com.example.icar.service;


import com.example.icar.dao.ExpensesDao;
import com.example.icar.models.exceptions.CarDoesNotExistException;
import com.example.icar.models.Expense;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Map;

@Service
public class ExpenseService {

    private final ExpensesDao expensesDao;

    public ExpenseService(ExpensesDao expensesDao) {
        this.expensesDao = expensesDao;
    }

    public ResponseEntity<?> addExpense(@RequestBody Expense expense) {

        if (!expensesDao.carExistsById(expense.getCarId())) {
            throw new CarDoesNotExistException(
                    "Car " + expense.getCarId() + " does not exist"
            );
        }

        expensesDao.addOrSumExpense(expense);
        System.out.println(expense);

        return ResponseEntity.ok(
                Map.of(
                        "message", "Expense added successfully",
                        "carId", expense.getCarId()
                )
        );
    }

    public List<Expense> getAllExpenses() {
        return expensesDao.getAllExpenses();
    }

    public List<Expense> getExpensesByCarId(int carId) {
        if (expensesDao.carExistsById(carId)) {
            return expensesDao.getExpensesByCarId(carId);
        } else {
            throw new CarDoesNotExistException("Car " + carId + " does not exist");
        }
    }

    public void deleteExpense(int id) throws Exception {
        System.out.println(id);
        if (!expensesDao.expenseExistsById(id)) {
            throw new Exception("Expense " + id + " not found");
        }

        expensesDao.deleteExpenseById(id);
    }
}
