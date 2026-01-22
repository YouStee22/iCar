package com.example.icar.service;

import com.example.icar.dao.ExpensesDao;
import com.example.icar.models.CarDoesNotExistException;
import com.example.icar.models.expenses.Expense;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ExpensesServiceTest {

    @Mock
    private ExpensesDao expensesDao;

    @InjectMocks
    private ExpenseService expenseService;

    @Test
    public void addExpenseTest() {
        //given
        Expense expense = new Expense(1, "Toyota", 149.99);

        //when
        expenseService.addExpense(expense);

        //then
        verify(expensesDao).addExpense(expense);
    }

    @Test
    public void addExpenseToCarThatDoesNotExistTest() {
        //given
        Expense expense = new Expense(999, "Test expense", 123.45); // carId = 999
        when(expensesDao.carExistsById(999)).thenReturn(false);

        //when
        assertThrows(CarDoesNotExistException.class, () -> expenseService.addExpense(expense));

        //then
        verify(expensesDao, never()).addExpense(any());
    }

    @Test
    public void getExpensesByCarIdTest() {
        //given
        int carId = 1;
        Expense e1 = new Expense(carId, "Fuel", 100.0);
        Expense e2 = new Expense(carId, "Oil change", 250.0);

        when(expensesDao.getExpensesByCarId(carId)).thenReturn(Arrays.asList(e1, e2));

        //when
        List<Expense> result = expenseService.getExpensesByCarId(carId);

        //then
        assertEquals(2, result.size());
        assertEquals("Fuel", result.get(0).getText());
        assertEquals("Oil change", result.get(1).getText());

        verify(expensesDao, times(1)).getExpensesByCarId(carId);
    }

    @Test
    public void getExpensesForCarIdThatDoesNotExistTest() {
        //given
        int nonExistentCarId = 999;
        when(expensesDao.carExistsById(nonExistentCarId)).thenReturn(false);

        //when
        assertThrows(CarDoesNotExistException.class,
                () -> expenseService.getExpensesByCarId(nonExistentCarId));

        //then
        verify(expensesDao, never()).getExpensesByCarId(anyInt());
    }
}
