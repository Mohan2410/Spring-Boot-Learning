package com.nit;

public class Student {

    private String sname;
    private int rollNumber;

    private int math_marks;
    private int science_marks;
    private int english_marks;
    private int phe_marks;
    private int nativLang_marks;

    private int total_marks;
    private double average_of_marks;

    private String result;
    private String grade;

    private Address address;

    public Student(String sname, int rollNumber,
                   int math_marks, int science_marks,
                   int english_marks, int phe_marks,
                   int nativLang_marks, Address address) {

        this.sname = sname;
        this.rollNumber = rollNumber;

        this.math_marks = math_marks;
        this.science_marks = science_marks;
        this.english_marks = english_marks;
        this.phe_marks = phe_marks;
        this.nativLang_marks = nativLang_marks;

        this.address = address;

        // Calculate student result
        total_marks = findTotal();

        average_of_marks = findAverage();

        result = findResult();

        grade = findGrade();
    }

    // Calculate total marks
    public int findTotal() {

        return math_marks + science_marks
                + english_marks + phe_marks
                + nativLang_marks;
    }

    // Calculate average
    public double findAverage() {

        return total_marks / 5.0;
    }

    // Check Pass or Fail
    public String findResult() {

        if (math_marks < 35 || science_marks < 35 || english_marks < 35 || phe_marks < 35 || nativLang_marks < 35) {

            return "Fail";
        }

        return "Pass";
    }

    // Calculate Grade
    public String findGrade() {

        if (result.equals("Fail")) {

            return "No Grade";
        }

        else if (average_of_marks >= 90) {

            return "A+";
        }

        else if (average_of_marks >= 70) {

            return "A";
        }

        else if (average_of_marks >= 60) {

            return "B";
        }

        else {

            return "C";
        }
    }

    // Display student result
    @Override
    public String toString() {

        return "\n========== STUDENT RESULT ==========\n"
                + "Student Name      : " + sname + "\n"
                + "Roll Number       : " + rollNumber + "\n"
                + "------------------------------------\n"
                + "Math Marks        : " + math_marks + "\n"
                + "Science Marks     : " + science_marks + "\n"
                + "English Marks     : " + english_marks + "\n"
                + "PHE Marks         : " + phe_marks + "\n"
                + "Native Language   : " + nativLang_marks + "\n"
                + "------------------------------------\n"
                + "Total Marks       : " + total_marks + "/500\n"
                + "Average           : " + average_of_marks + "%\n"
                + "Result            : " + result + "\n"
                + "Grade             : " + grade + "\n"
                + "------------------------------------\n"
                + "Address           : " + address + "\n"
                + "====================================";
    }
}