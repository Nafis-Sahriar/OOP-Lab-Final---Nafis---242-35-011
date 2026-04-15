package UtilityPackage;

import java.util.ArrayList;

public class CourseList 
{

  
    private ArrayList<String>courses;

   
    public CourseList()      
    {
        courses = new ArrayList<>();
    }

    public void addCourse(String course) 
    {
        courses.add(course);
    }

    public void updateCourse(String oldCourse, String newCourse) 
    {
        int i = courses.indexOf(oldCourse);

        if (i!= -1) 
        {
            courses.set(i, newCourse);
        }
        
    }

    public void removeCourse(String course) 
    {
        courses.remove(course);  // simple remove operation.

        
    }

  
    public String getCourse(int index) 
    {
        return courses.get(index); // getting the course that I want from main method.
    }

   
    public int findCourse(String course) 
    {
        return courses.indexOf(course); // just returning the index of the course that is coming from the main method. and I want to know the index.
    }

    
    public String[] convertToArray() 
    {

        String[] arr = new String[courses.size()]; // created the array


        arr = courses.toArray(arr); // used toarr method to convert the list into array


        return arr;
    }

    
    public ArrayList<String> getSubList(int start, int end) 
    {
        ArrayList<String> subList = new ArrayList<>();  // created a new arralist named sublist to store the sublist later. 
        

        subList.addAll(courses.subList(start, end));

        return subList;
    }

    
    public void addCoursesFromList(ArrayList<String> newCourses) 
    {
        courses.addAll(newCourses); // used addAll method to add the list that is coming from main method. 
    }

    
    public void displayCourses() 
    {
        System.out.println(courses); // this one is to display all the courses in the list. 
    }


}