package com.example;

import com.example.controller.DemoController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class SpringBootBasicsApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootBasicsApplication.class, args);
        IO.println("Running"+Thread.currentThread().getName());
//        DemoController demoController = new DemoController();
//        IO.println("The Message is"+demoController.hello("Ankan"));
//        List<String>l=List.of("Hello","World");
//        l.forEach(IO::println);
	}
}
