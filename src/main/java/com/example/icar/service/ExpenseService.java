package com.example.icar.service;


import com.example.icar.dao.ExpensesDao;
import com.example.icar.models.CarDoesNotExistException;
import com.example.icar.models.expenses.Expense;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

@Service
public class ExpenseService {

    private final ExpensesDao expensesDao;

    public ExpenseService(ExpensesDao expensesDao) {
        this.expensesDao = expensesDao;
    }

    @PostMapping("/api/expense/add")
    public ResponseEntity<?> addExpense(@RequestBody Expense expense) {
        System.out.println(expense);

        if (!expensesDao.carExistsById(expense.getCarId())) {
            throw new CarDoesNotExistException(
                    "Car " + expense.getCarId() + " does not exist"
            );
        }

        expensesDao.addExpense(expense);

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
