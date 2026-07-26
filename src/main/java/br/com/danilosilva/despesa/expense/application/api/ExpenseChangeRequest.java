package br.com.danilosilva.despesa.expense.application.api;

import br.com.danilosilva.despesa.expense.domain.ExpenseType;
import lombok.Value;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

@Value
public class ExpenseChangeRequest {
    @NotNull
    private String nameExpense;
    @NotNull
    @NotBlank(message = "Enter a Description")
    @Size(max = 100)
    private String description;
    @NotNull
    private BigDecimal price;
    private ExpenseType expenseType;
    private LocalDate expenseDate;
}
