package com.example.exercise02;

public class Dog extends Pet {

    public Dog() {
        super(); // Gọi default constructor của lớp cha
    }

    public Dog(String id, String name, int age) {
        super(id, name, age); // Đẩy dữ liệu lên constructor của lớp cha xử lý
    }

    @Override
    public void speak() {
        System.out.println("🐕 " + getName() + " kêu: Gâu gâu");
    }
}