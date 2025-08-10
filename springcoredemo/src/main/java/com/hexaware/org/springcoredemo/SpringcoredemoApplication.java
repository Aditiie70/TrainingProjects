package com.hexaware.org.springcoredemo;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.hexaware.org.springcoredemo.entity.Emp;



@SpringBootApplication
public class SpringcoredemoApplication {

	public static void main(String[] args) {
		//SpringApplication.run(SpringcoredemoApplication.class, args);
		ApplicationContext context =new ClassPathXmlApplicationContext("beans.xml");
		Emp e1=(Emp)context.getBean("e1");
		System.out.println(e1);
	}

}
