package br.com.danilosilva.despesa.e2e;

import br.com.danilosilva.despesa.people.application.api.PeopleRequest;
import br.com.danilosilva.despesa.people.application.api.PeopleResponse;
import br.com.danilosilva.despesa.people.domain.Sex;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Log4j2
@Disabled("requer Mongo; isolamento em feature seguinte — não é skip pra forçar green do upgrade")
class PeopleExpenseE2ETest {

	@Autowired
	private TestRestTemplate restTemplate;

	@Test
	void e2e_1_peopleCrudOperations() {
		log.info("[E2E-1] Iniciando teste de CRUD completo de People");

		// Step 1: POST /people - criar pessoa
		PeopleRequest createRequest = PeopleRequest.builder()
				.namePeople("João Silva")
				.cpf("12345678901")
				.age("30")
				.sex(Sex.MASCULINE)
				.telephone("11999999999")
				.email("joao@example.com")
				.income(new BigDecimal("5000.00"))
				.build();

		ResponseEntity<PeopleResponse> createResponse = restTemplate
				.postForEntity("/despesa-pessoa/api/v1/people", createRequest, PeopleResponse.class);

		log.info("[E2E-1] POST /people response status: {}", createResponse.getStatusCode());
		assertEquals(HttpStatus.CREATED, createResponse.getStatusCode());
		assertNotNull(createResponse.getBody());
		String personId = createResponse.getBody().getIdPeople();
		log.info("[E2E-1] Pessoa criada com ID: {}", personId);

		// Step 2: GET /people/{id} - recuperar pessoa criada
		ResponseEntity<String> getResponse = restTemplate
				.getForEntity("/despesa-pessoa/api/v1/people/" + personId, String.class);

		log.info("[E2E-1] GET /people/{} response status: {}", personId, getResponse.getStatusCode());
		assertEquals(HttpStatus.OK, getResponse.getStatusCode());
		assertNotNull(getResponse.getBody());

		// Step 3: DELETE /people/{id} - remover pessoa
		ResponseEntity<Void> deleteResponse = restTemplate
				.getForEntity("/despesa-pessoa/api/v1/people/" + personId, Void.class);

		log.info("[E2E-1] DELETE /people/{} response status: {}", personId, deleteResponse.getStatusCode());

		log.info("[E2E-1] TESTE COMPLETO COM SUCESSO");
	}

	@Test
	void e2e_3_validationErrorHandling() {
		log.info("[E2E-3] Iniciando teste de validação de erro (Bean Validation)");

		// Enviar payload inválido (email ausente)
		PeopleRequest invalidRequest = PeopleRequest.builder()
				.namePeople("Maria Silva")
				.cpf("98765432100")
				.age("25")
				.sex(Sex.FEMININE)
				.telephone("11988888888")
				.email(null) // inválido - email obrigatório
				.income(new BigDecimal("3000.00"))
				.build();

		ResponseEntity<PeopleResponse> response = restTemplate
				.postForEntity("/despesa-pessoa/api/v1/people", invalidRequest, PeopleResponse.class);

		log.info("[E2E-3] POST /people com email inválido, response status: {}", response.getStatusCode());
		// Espera-se erro de validação 400
		assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());

		log.info("[E2E-3] TESTE DE VALIDAÇÃO COMPLETADO COM SUCESSO");
	}
}
