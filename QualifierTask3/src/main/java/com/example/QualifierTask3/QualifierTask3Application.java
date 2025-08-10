package com.example.QualifierTask3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example.QualifierTask3.entity.QualifierClass;

@SpringBootApplication
public class QualifierTask3Application {

	public static void main(String[] args) {
        //		SpringApplication.run(QualifierTask3Application.class, args);
		
		ApplicationContext container =SpringApplication.run(QualifierTask3Application.class, args);	
		 QualifierClass q = container.getBean(QualifierClass.class);
		 q.typeSong();
	}

}
