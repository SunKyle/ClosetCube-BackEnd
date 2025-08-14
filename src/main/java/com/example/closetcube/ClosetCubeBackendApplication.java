package com.example.closetcube;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.closetcube.mapper")

public class ClosetCubeBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClosetCubeBackendApplication.class, args);
	}

}
