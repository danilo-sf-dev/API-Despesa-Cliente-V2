package br.com.danilosilva.despesa.support;

import org.springframework.boot.test.context.SpringBootTest;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@Testcontainers
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public abstract class AbstractMongoIntegrationTest {

	@Container
	@org.springframework.boot.testcontainers.service.connection.ServiceConnection
	static MongoDBContainer mongoContainer = new MongoDBContainer("mongo:7.0");
}
