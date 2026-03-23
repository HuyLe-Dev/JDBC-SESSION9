package com.example.exercise02;

public class Cat extends Pet {

    public Cat() {
        super();
    }

    public Cat(String id, String name, int age) {
        super(id, name, age);
    }

    @Override
    public void speak() {
        System.out.println("🐈 " + getName() + " kêu: Meo meo");
    }
}