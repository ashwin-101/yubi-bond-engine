.PHONY: run test package
run:
	./mvnw spring-boot:run
test:
	./mvnw test
package:
	./mvnw clean package
