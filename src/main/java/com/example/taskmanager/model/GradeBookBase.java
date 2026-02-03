package com.example.taskmanager.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JOptionPane;


public class GradeBookBase{
    private Map<String, Course> courses;

    public GradeBookBase(){
        this.courses = new HashMap();
    }

    public void addCourse(String courseName){
        courses.put(courseName, new Course(courseName));
    }
    public void addAssignment(String name, String type, String assingmentName, double grade, double weight){

        Course course = courses.get(name);

        if(course != null){
                course.addAssignment(type, assingmentName, grade, weight);
            
        }else{
            JOptionPane.showMessageDialog(null, "Course : " + name + " not found");
        }
    }
    public Map<String, Double> getFinalGrade(){

        Map<String, Double> finalGrade = new HashMap<>();

        for(Map.Entry<String, Course> entry: courses.entrySet()){
            finalGrade.put(entry.getKey(), entry.getValue().calculateFinalGrade());
        }
        
        return finalGrade;

    }

    public Map<String, Course> getCourseList() {
        return courses;
    }
}


class Assignment{
    private String assignmentName;
    private double grade;
    private double weight;
    
    public Assignment (String name, double grade, double weight){
        assignmentName = name;
        this.grade = grade;
        this.weight = weight;
    }
    
    public double weightedGrade(){
        return grade * (weight / 100);
    }
    
    public double getWeight(){
        return weight;
    }
    
    public String  getAssignementName(){
        return assignmentName;
    }
}
