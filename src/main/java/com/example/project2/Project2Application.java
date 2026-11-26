package com.example.project2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Project2Application
{
	public static void main(String[] args)
	{
		SpringApplication app = new SpringApplication(Project2Application.class);
		ConfigurableApplicationContext context = app.run(args);

		// requestscope
		AppClient appClient = context.getBean(AppClient.class);
		for (int i = 1; i <= 3; i++)
		{
			appClient.callApi(i);
		}
	}
}