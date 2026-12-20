package com.example.project2.lookup;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Lookup;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/** PROBLEM https://www.youtube.com/watch?v=H2ggRueHj7E
 *  Prototype bean(Student) inside a singleton bean(StudentController).
 *  Prototype should get created only when requirement is there, But here it behave just like singleton, it will get created during startup only.
 */
@RestController
@Scope("singleton")
public abstract class StudentController
{
    static int counter = 0;

    // @Autowired
    // Student student;

    public StudentController()
    {
        System.out.println(">> Singleton StudentController Bean Created in constructor -> " + ++counter + " >> " + this.hashCode());
    }

    // http://localhost:8081/studentPrototype
    @GetMapping("/studentPrototype")
    public Integer getStudentAddress()
    {
        // return student.hashCode(); // Now without @Lookup if u hit api it will write the same address of Student which is created at a startup, typical singleton behavior.
        // Since with @Lookup during startup prototype student bean won't get created only if we hit the api, prototype bean will get created.

        return getStudent().hashCode();
    }

    /* SOLUTION
       Now only singleton StudentController bean will get created.
       No prototype Student bean will get created.

       During runtime spring will create a subclass of StudentController and override a @Lookup method and give an implementation.
       As I know my @Lookup won't get called at all, that's why I wrote null, otherwise I will get NullPointerException.

       Internally everytime requested it will fetch and give a new fresh prototype object. So prototype behavior is saved.
     */
    /*@Lookup
    public Student getStudent()
    {
        return null; // So instead of returning null just make the class abstract and make public abstract  Student getStudent();
    }*/

    @Lookup
    public abstract  Student getStudent();
}