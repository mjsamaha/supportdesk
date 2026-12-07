package com.mjsamaha.supportdesk;

import org.springframework.boot.SpringApplication;

public class TestSupportdeskApplication {

	public static void main(String[] args) {
		SpringApplication.from(SupportdeskApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
