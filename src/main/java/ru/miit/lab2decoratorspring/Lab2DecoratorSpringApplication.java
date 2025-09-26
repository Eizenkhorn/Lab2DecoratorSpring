package ru.miit.lab2decoratorspring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import ru.miit.lab2decoratorspring.Component.AppStart;

@SpringBootApplication
public class Lab2DecoratorSpringApplication {
	private static ConfigurableApplicationContext context;

	public static void main(String[] args) {
		SpringApplication app = new SpringApplication(Lab2DecoratorSpringApplication.class);
		app.setBanner((environment, sourceClass, out) -> out.print("\n\n\tTITOV\n\n".toUpperCase()));
		context = app.run(args);
		AppStart appStart = context.getBean(AppStart.class);
		appStart.start();
	}
}
