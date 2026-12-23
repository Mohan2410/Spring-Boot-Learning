
package com.mohan.spring_boot_learning.day18;


public class Student {

    private Course course;

    public void setCourse(Course course) {
        this.course = course;
    }

    public void show() {
        System.out.println(course.getName());
    }

    @Override
    public String toString() {
        return "Student [course=" + course + "]";
    }
}
