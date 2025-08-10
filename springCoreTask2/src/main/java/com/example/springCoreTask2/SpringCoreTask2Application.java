package com.example.springCoreTask2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.example.springCoreTask2.entity.Rectangle;
import com.example.springCoreTask2.entity.Shape;
import com.example.springCoreTask2.entity.Square;


@SpringBootApplication
public class SpringCoreTask2Application {
	
//	@Bean
//	public Rectangle rectangle() {
//		return new Rectangle(4,5);
//	}
//	
//	@Bean
//	public Square square() {
//		return new Square(10);
//	}

	public static void main(String[] args) {
		
		ApplicationContext container =new ClassPathXmlApplicationContext("beans.xml");	
		Shape rectangle = (Shape)container.getBean("rectangle");
		Shape square = (Shape)container.getBean("square");
		System.out.println(rectangle);
		System.out.println(square);
		
//		ApplicationContext container2 =SpringApplication.run(SpringCoreTask2Application.class, args);
//		System.out.println(container2.getBean("rectangle"));
//		System.out.println(container2.getBean("square"));

		

	}
	
	

}
