package com.example.icar.service;

import com.example.icar.dao.ExpensesDao;
import com.example.icar.models.exceptions.CarDoesNotExistException;
import com.example.icar.models.Expense;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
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
        when(expensesDao.carExistsById(1)).thenReturn(Boolean.TRUE);

        //when
        expenseService.addExpense(expense);

        //then
        verify(expensesDao).addOrSumExpense(expense);
    }

    @Test
    public void addExpenseToCarThatDoesNotExistTest() {
        //given
        Expense expense = new Expense(999, "Test expense", 123.45); // carId = 999
        when(expensesDao.carExistsById(999)).thenReturn(false);

        //when
        assertThrows(CarDoesNotExistException.class, () -> expenseService.addExpense(expense));

        //then
        verify(expensesDao, never()).addOrSumExpense(any());
    }

    @Test
    public void getExpensesByCarIdTest() {
        //given
        int carId = 1;
        Expense e1 = new Expense(carId, "Fuel", 100.0);
        Expense e2 = new Expense(carId, "Oil change", 250.0);

        when(expensesDao.getExpensesByCarId(carId)).thenReturn(Arrays.asList(e1, e2));
        when(expensesDao.carExistsById(1)).thenReturn(Boolean.TRUE);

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

    @Test
    public void deleteExpenseTest() throws Exception {
        //given
        int expenseId = 1;
        when(expensesDao.expenseExistsById(expenseId)).thenReturn(Boolean.TRUE);
        //when
        expenseService.deleteExpense(expenseId);
        //then
        verify(expensesDao).expenseExistsById(expenseId);
        verify(expensesDao).deleteExpenseById(expenseId);
    }

    @Test
    public void deleteExpenseToCarThatDoesNotExistTest() throws Exception {
        //given
        int expenseId = 0;
        when(expensesDao.expenseExistsById(expenseId)).thenReturn(Boolean.FALSE);
        //when + then
        Exception exception = assertThrows(Exception.class, () -> expenseService.deleteExpense(expenseId));

        assertEquals("Expense 0 not found", exception.getMessage());

        verify(expensesDao).expenseExistsById(expenseId);
    }
}
