package com.example.exercise01;

import java.util.Scanner;

public class Student {
    private String studentId;
    private String studentName;
    private int age;
    private String major;

    // Default constructor
    public Student() {
    }

    // All-args constructor
    public Student(String studentId, String studentName, int age, String major) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.major = major;
    }

    // Getters & Setters
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    /**
     * Nhận Scanner từ bên ngoài truyền vào (Dependency Injection)
     * để tránh việc khởi tạo nhiều instance Scanner gây rò rỉ bộ nhớ (memory leak).
     */
    public void inputData(Scanner scanner) {
        System.out.print("Nhập mã sinh viên: ");
        this.studentId = scanner.nextLine();

        System.out.print("Nhập tên sinh viên: ");
        this.studentName = scanner.nextLine();

        System.out.print("Nhập tuổi: ");
        // Parse ngay lập tức thay vì dùng scanner.nextInt() để tránh lỗi trôi lệnh
        // (newline trap)
        this.age = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhập chuyên ngành: ");
        this.major = scanner.nextLine();
    }

    public void displayData() {
        System.out.printf("Mã SV: %-10s | Tên: %-20s | Tuổi: %-3d | Ngành: %s%n",
                studentId, studentName, age, major);
    }
}