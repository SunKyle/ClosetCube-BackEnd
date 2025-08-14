package com.example.closetcube;

import com.example.closetcube.entity.Categories;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ClosetCubeBackendApplicationTests {

	@Test
	void contextLoads() {
		Categories categories =  new Categories();
		categories.setName("sxk");
		System.out.println(categories.getName());

	}

}
