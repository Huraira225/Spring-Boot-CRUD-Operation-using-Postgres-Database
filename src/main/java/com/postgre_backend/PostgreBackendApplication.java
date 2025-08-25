package com.postgre_backend;

import com.postgre_backend.dto.EmployeeDto;
import com.postgre_backend.entity.Employee;
import com.postgre_backend.servies.EmployeeService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PostgreBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(PostgreBackendApplication.class, args);

	}
//		@Bean
//		CommandLineRunner run(EmployeeService service) {
//			return args -> {
//				EmployeeDto emp1 = new EmployeeDto();
//				emp1.setId(16);
//				emp1.setFirstName("Ali");
//				emp1.setLastName("Khan");
//				emp1.setEmail("ali.khan@example.com");
//
//				service.addEmployee(emp1);
//			};
//		}


}
