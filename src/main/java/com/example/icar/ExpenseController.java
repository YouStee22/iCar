package com.example.icar;

import com.example.icar.models.expenses.Expense;
import com.example.icar.service.ExpenseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expense")     //liczba mnoga
@CrossOrigin("*")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable int id) throws Exception {
        expenseService.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping()
    public List<Expense> getAllExpenses() {
        return expenseService.getAllExpenses();
    }

    @PostMapping("/add")
    public void addExpense(@RequestBody Expense expense) {
        expenseService.addExpense(expense);
    }

    @GetMapping("/car/{carId}")
    public List<Expense> getExpensesByCarId(@PathVariable int carId, @RequestParam(required = false) String token) {
        if (token == null || token.isEmpty()) {
            System.out.println("No token provided!");
        } else {
            return expenseService.getExpensesByCarId(carId);
        }
        return null;
    }



}