package com.example.project2;

import com.example.project2.beanscopes.DonkeyPrototype;
import com.example.project2.beanscopes.MonkeySingleton;
import com.example.project2.beanscopes.MonkeySingletonNew;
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

		// Same object will be returned everytime u request from IOC container as it is singleton scope.
		System.out.println("MonkeySingleton " + context.getBean(MonkeySingleton.class).hashCode());
		System.out.println("MonkeySingleton " + context.getBean(MonkeySingleton.class).hashCode());
		System.out.println("MonkeySingleton " + context.getBean(MonkeySingleton.class).hashCode());

		// Different object will be returned everytime u request from IOC container as it is prototype scope.
		System.out.println("DonkeyPrototype" + context.getBean(DonkeyPrototype.class).hashCode());
		System.out.println("DonkeyPrototype" + context.getBean(DonkeyPrototype.class).hashCode());
		System.out.println("DonkeyPrototype" + context.getBean(DonkeyPrototype.class).hashCode());

		/* prototype is working correctly in your case. The definition is not broken. What matters is who asks the container.
		   Two different situations
		   1) You ask the container directly : context.getBean(DonkeyPrototype.class)
		      Here you make the request, three times, and you get three new beans. Prototype works exactly as defined.
		   2) A singleton holds the prototype in a field : @Autowired DonkeyPrototype donkeyPrototype;
			  Here the container is asked only once, while MonkeySingleton is being created. After that, the singleton just reads its own field, and nobody asks the container again. So Spring has no chance to give a new bean.

		   The definition is not violated
		   "A new bean is returned each time it is requested from the container." In case 2 there is no second request, so there is nothing to violate. The container behaved correctly: one request, one bean.

		   Then why is it called an "issue"?
		   It's not a Spring bug. It is a developer expectation problem. A developer writes @Scope("prototype") and thinks, "I will get a fresh object every time I use it inside my singleton." That does not happen, because using a field is not requesting from the container.
		 */
		// "If you inject a prototype bean into a singleton bean, what happens?"
		// The prototype behaves like a singleton. The singleton is created only once, so its dependencies are injected only once. The prototype is created one time at that moment and the same object is reused forever.
		// Why
		// A singleton bean is created once, and Spring injects its dependencies at that time.
		// A prototype bean is created every time it is requested from the container.
		// Injection into the singleton counts as only one request. After that, the singleton just holds the same object.
		System.out.println("DonkeyPrototype Autowired " + context.getBean(MonkeySingleton.class).show());
		System.out.println("DonkeyPrototype Autowired " + context.getBean(MonkeySingleton.class).show());
		System.out.println("DonkeyPrototype Autowired " + context.getBean(MonkeySingleton.class).show());

		// If we want new object eveytime when prototype scope class is autowired then
		// way1 @Autowired private ApplicationContext context; public int show() { return context.getBean(DonkeyPrototype.class).hashCode(); }
		// way2 @Autowired private ObjectProvider<DonkeyPrototype> donkeyPrototype; public int show() { return provider.getObject().hashCode() }
		System.out.println("DonkeyPrototype ObjectProvider " + context.getBean(MonkeySingletonNew.class).show());
		System.out.println("DonkeyPrototype ObjectProvider " + context.getBean(MonkeySingletonNew.class).show());
		System.out.println("DonkeyPrototype ObjectProvider " + context.getBean(MonkeySingletonNew.class).show());


		// requestscope
		AppClient appClient = context.getBean(AppClient.class);

		System.out.println("-----------------------------------------------");
		for (int i = 1; i <= 3; i++)
		{
			appClient.callApi(i);
			System.out.println("-----------------------------------------------");
		}

		for (int i = 1; i <= 3; i++)
		{
			appClient.callSessionApiFetchUser(i);
			System.out.println("-----------------------------------------------");
		}
		appClient.callSessionApiLogout(0);
	}
}