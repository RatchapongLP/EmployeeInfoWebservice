package com.satsumaimo.entity;

public class Employee {
    private int id;

    private String firstName;

    private String lastName;

    private String email;

    // This is required, or else the jaxb cannot unmarshal the soap request body
    // o.glassfish.jaxb.core.v2.ClassFactory    : No default constructor found on class com.satsumaimo.entity.Employee
    // java.lang.NoSuchMethodError: com.satsumaimo.entity.Employee.<init>()
    //        at org.glassfish.jaxb.core.v2.ClassFactory.tryGetDeclaredConstructor(ClassFactory.java:117) ~[jaxb-core-4.0.5.jar:4.0.5 - cb19596]
    //        at org.glassfish.jaxb.core.v2.ClassFactory.create0(ClassFactory.java:78) ~[jaxb-core-4.0.5.jar:4.0.5 - cb19596]
    //        at org.glassfish.jaxb.runtime.v2.runtime.ClassBeanInfoImpl.createInstance(ClassBeanInfoImpl.java:255) ~[jaxb-runtime-4.0.5.jar:4.0.5 - cb19596]
    public Employee() {}

    public Employee(int id, String firstName, String lastName, String email) {
        if (id < 1 ||
                firstName == null || firstName.isBlank() ||
                lastName == null || lastName.isBlank() ||
                email == null || email.isBlank())
        {
            throw new IllegalArgumentException("Invalid argument for Employee constructor.");
        }

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
