package com.example.grade;

import java.util.Scanner;
public class StudentGradeCalculator{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of subjects");
        int subjects = 5;
        int[] marks = new int[subjects];

        int total = 0;
        for(int i=0; i<subjects; i++){
            System.out.println("Enter marks for subjects "+(i+1)+":");
            marks[i] = sc.nextInt();
            total += marks[i];
        }

        double average = (double) total/subjects;
        char grade;

        if(average >= 90){
            grade = 'A';
        } else if(average >= 75){
            grade = 'B';
        } else if(average >= 60){
            grade = 'C';
        } else if(average >= 40){
            grade = 'D';
        } else {
            grade = 'F';
        }

        System.out.println("\nTotal Marks ="+ total);
        System.out.println("Average Percentage ="+ average + "%");
        System.out.println("Grade = "+ grade);

        sc.close();

    }
}
