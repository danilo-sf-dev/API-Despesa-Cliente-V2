package br.com.danilosilva.despesa.people.application.api;

import br.com.danilosilva.despesa.people.domain.Sex;
import lombok.Builder;
import lombok.Value;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@Value
@Builder
public class PeopleRequest {
    @NotBlank
    private String namePeople;
    @NotBlank
    private String cpf;
    @NotBlank
    private String age;
    private Sex sex;
    @NotBlank
    private String telephone;
    @Email
    private String email;
    @NotNull
    private BigDecimal income;
}
