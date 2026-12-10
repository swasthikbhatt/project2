package com.example.project2.beanscopes;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")
public class MonkeySingletonNew
{
    static int counter = 0;

    /* the injection does happen, it just injects something different.
       What gets injected at startup
       Spring injects the ObjectProvider<PrototypeBean> itself, not a PrototypeBean. The provider is a small helper object (a factory or "ticket window") that knows how to fetch a PrototypeBean from the container.
       So at startup:
       The provider field is filled once (like any normal injection).
       No PrototypeBean is created. You will not see the PrototypeBean Created in constructor line at startup.
     */
    @Autowired
    ObjectProvider<DonkeyPrototype> donkeyPrototype;

    public MonkeySingletonNew()
    {
        System.out.println("MonkeySingletonNew Bean Created in constructor -> " + ++counter + " : " + this.hashCode());
    }

    public int show()
    {
        return donkeyPrototype.getObject().hashCode();
    }
}