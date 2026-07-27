package br.com.danilosilva.despesa;

import br.com.danilosilva.despesa.support.AbstractMongoIntegrationTest;
import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

@Log4j2
class DespesaApplicationTests extends AbstractMongoIntegrationTest {
	@Autowired
	private DespesaApplication despesaApplication;

	@Test
	void getHomeTest() {
		despesaApplication.getHomeTest();
	}
	@Test
	void main() {
		DespesaApplication.main(new String[] {});
	}
}
