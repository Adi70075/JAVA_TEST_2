package com.lpu.Test;
class Student {


    String name;
    int marksObtained;
    static String collegeName = "LPU";
    static final int MAX_MARKS = 100;


    Student(String name, int marksObtained) {
        this.name = name;
        this.marksObtained = marksObtained;
    }

    public void printPercentage() {
        double percentage = ((double) marksObtained / MAX_MARKS) * 100;
        System.out.printf("Percentage: %.2f%%\n", percentage);
    }


    public void printDetails() {
        System.out.println("Name: " + name);
        System.out.println("College: " + collegeName);
        System.out.println("Marks Obtained: " + marksObtained);
        printPercentage();
        System.out.println();
    }

    public static void main(String[] args) {
        Student s1 = new Student("Rahul", 87);
        Student s2 = new Student("Ananya", 92);
        s1.printDetails();
        s2.printDetails();
    }
}
