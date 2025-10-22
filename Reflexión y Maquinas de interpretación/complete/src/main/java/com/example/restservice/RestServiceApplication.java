package com.example.restservice;

import com.example.restservice.domain.Circle;
import com.example.restservice.domain.Rectangle;
import com.example.restservice.domain.Triangle;
import com.example.restservice.runtime.ShapeFactory;
import com.example.restservice.runtime.ShapeRegistry;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class RestServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(RestServiceApplication.class, args);
	}

	@Bean
	public ShapeRegistry shapeRegistry() {
		ShapeRegistry r = new ShapeRegistry();
		r.register("Circle", Circle.class);
		r.register("Rectangle", Rectangle.class);
		r.register("Triangle", Triangle.class);
		return r;
	}

	@Bean
	public ShapeFactory shapeFactory(ShapeRegistry reg, ObjectMapper mapper) {
		return new ShapeFactory(reg, mapper);
	}


}
