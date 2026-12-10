package com.example.project2.controller;

import com.example.project2.beanscopes.CatService;
import com.example.project2.beanscopes.PrototypeScope;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/** In request scope, new Object is created for each http request. Request scopes are lazily initialized.
 *
 * ------------------- 𝐖𝐡𝐞𝐧 @𝐒𝐜𝐨𝐩𝐞("𝐫𝐞𝐪𝐮𝐞𝐬𝐭") 𝐨𝐧 𝐂𝐚𝐭𝐒𝐞𝐫𝐯𝐢𝐜𝐞 (@Scope("request") uses request scope without creating a scoped proxy by default.) -------------------
 * 1) We have 3 component CatController(request), CatService(request), PrototypeScope(prototype).
 * 2) Initially no bean will be created when we start the application as out of 3 components 2 are request scoped and 1 is prototype scoped and both request and prototype scopes are lazily initialized.
 * 3) When the api is hit using callApi() method i.e. when http request comes:
 * 4) First CatController 1 bean will be created, say object hash is 123.
 * 5) Then CatController has 2 dependency CatService and PrototypeScope.
 * 6) So first CatService 1 bean will be created, say object hash is 456.
 * 7) Then PrototypeScope 1 bean will be created, say object hash is 789.
 * 8) Now PrototypeScope has 1 dependency i.e. CatService, but spring again won't create a bean of CatService bean as CatService is request scoped, request scope means only 1 bean per http request so same CatService bean created for current http request will be returned or injected to PrototypeScope class i.e bean with hash 456.
 * 9) When we again hit api same above steps starting from new object creation of CatController.
 *
 * When @Scope("singleton") class CatController, @Scope("request") class CatService, Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)  class PrototypeScope
 * First during application starup CatController bean will get created.
 * Then CatController has 2 dependency CatService and PrototypeScope.
 * So first spring will try to create bean of CatService but it has @Scope("request"), spring checks is there any active request, no so CatService bean craetion will fail.
 * We will get error. (Caused by: org.springframework.beans.factory.support.ScopeNotActiveException: Error creating bean with name 'catService': Scope 'request' is not active for the current thread; consider defining a scoped proxy for this bean if you intend to refer to it from a singleton)
 *
 * So how to handle the above situation ?
 * USING @Scope(value = "request", proxyMode = ScopedProxyMode.TARGET_CLASS)
 * This means create a proxy/dummy object/bean during the time of eagerly initialization(by default scope is lazily initialized means on demand initialization.)
 * 1) We have 3 component CatController(singleton), CatService(@Scope(value = "request", proxyMode = ScopedProxyMode.TARGET_CLASS)), PrototypeScope(prototype).
 * 2) Initially CatController bean will be created when we start the application.
 * 3) Then CatController has 2 dependency CatService and PrototypeScope.
 * 4) So first CatService dummy/proxy bean will be created and injected to CatController.
 * 5) PrototypeScope actual/real bean will be created and injected to CatController.
 * 6) Prototype @PostConstruct will be called.
 * 7) Once both dependency injection is done, CatController @PostConstruct will be called.
 * 8) Later when u hit the api actual/real object of CatService will be created.
 *
 * ------------------- @𝐑𝐞𝐪𝐮𝐞𝐬𝐭𝐒𝐜𝐨𝐩𝐞 𝐚𝐧𝐝 @𝐒𝐜𝐨𝐩𝐞(𝐯𝐚𝐥𝐮𝐞 = "𝐫𝐞𝐪𝐮𝐞𝐬𝐭", 𝐩𝐫𝐨𝐱𝐲𝐌𝐨𝐝𝐞 = 𝐒𝐜𝐨𝐩𝐞𝐝𝐏𝐫𝐨𝐱𝐲𝐌𝐨𝐝𝐞.𝐓𝐀𝐑𝐆𝐄𝐓_𝐂𝐋𝐀𝐒𝐒) 𝐛𝐨𝐭𝐡 𝐚𝐫𝐞 𝐬𝐚𝐦𝐞 -------------------
 */
@RestController
@Scope("request")
// @Scope("singleton")
public class CatController
{
    static int counter = 0;

    @Autowired
    private CatService catService;

    @Autowired
    PrototypeScope prototypeScope;

    public CatController()
    {
        System.out.println("CatController Request Bean Created in constructor -> " + ++counter);
    }

    @PostConstruct
    public void init()
    {
        System.out.println("CatController object hashcode = " + this.hashCode() + " CatService object hashcode = " + catService.hashCode() + " Prototype object hashcode = " + prototypeScope.hashCode());
    }

    @GetMapping("/cat")
    public String test()
    {
        System.out.println("CatController test start");
        catService.makeSound(); // here actual CatService object will be created using @Requestscpe
        return "Success";
    }
}