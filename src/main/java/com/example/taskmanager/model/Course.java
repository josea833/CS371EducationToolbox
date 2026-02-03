package com.example.taskmanager.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Course {
   private String courseName;
    private Map<String, List<Assignment>> assignmentTypes;
    private double totalWeight;

    public Course(String name){
        courseName = name;
        this.assignmentTypes = new HashMap<>();
        this.totalWeight = 0;
    }

    public String getName(){
        return courseName;
    }

    public double getTotalWeight(){
        return totalWeight;
    }

    public void addAssignment(String type, String name, double grade, double weight){
       if(totalWeight + weight > 100){
            throw new IllegalArgumentException("total weight cannot be over 100");
       }
       
       
        assignmentTypes.putIfAbsent(type, new ArrayList<>());
        assignmentTypes.get(type).add(new Assignment(name, grade, weight));
        totalWeight += weight;
    }

    public double calculateFinalGrade(){
        double totalWeightedGrade = 0;
        

        for(List<Assignment> assignemnts : assignmentTypes.values()){
            for(Assignment assignment : assignemnts){
                totalWeightedGrade += assignment.weightedGrade();
            }
        }

        return totalWeight > 0 ? totalWeightedGrade / totalWeight : 0;
    } 
}
