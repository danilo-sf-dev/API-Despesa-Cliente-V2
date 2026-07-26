package br.com.danilosilva.despesa.people.application.api;

import br.com.danilosilva.despesa.people.domain.Sex;
import lombok.Builder;
import lombok.Value;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

@Value
@Builder
public class ChangePeopleRequest {
        @NotBlank
        private String namePeople;
        @NotBlank
        private String age;
        private Sex sex;
        @NotBlank
        private String telephone;
        @NotNull
        private BigDecimal income;
}

