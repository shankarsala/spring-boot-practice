package com.shankar;

import java.beans.ConstructorProperties;

public class Shop {
    private int age;
    private Computer comp;


    public Shop(){
//        System.out.println("Object Created");
    }

    @ConstructorProperties({"age", "lap"})
    public Shop(Computer comp, int age) {
        this.comp = comp;
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
//        System.out.println("setter called");
        this.age = age;
    }

    public Computer getComp() {
        return comp;
    }

    public void setComp(Computer comp) {
        this.comp = comp;
    }

    public void code(){
        System.out.println("Coding");
        comp.compile();
    }
}
