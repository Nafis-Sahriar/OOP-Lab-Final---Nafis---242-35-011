import UtilityPackage.CourseList;
import UtilityPackage.FileHandler;

// Here i have imported the Classes that are inside Utility Package.
import java.util.ArrayList;

public class main 
{

    public static void main(String[] args) 
    {

        

        CourseList cl = new CourseList();

        ArrayList<String> newCourses = new ArrayList<>();  // I will need this later. 
        newCourses.add("Algorithms");
        newCourses.add("Operating Systems");


        // adding courses to the main list. 
        cl.addCourse("Mathematics");
        cl.addCourse("Computer Science");
        cl.addCourse("Introduction to Programming Language");
        cl.addCourse("English");
        cl.addCourse("Database Systems");

        System.out.println("After Adding:");
        cl.displayCourses();

        System.out.println("\n\n");

       
        cl.updateCourse("Database Systems", "Data Structure");
        System.out.println("After Update:");
        cl.displayCourses();

        System.out.println("\n\n");

       
        cl.removeCourse("English");
        System.out.println("After Removing English:");


        cl.displayCourses();
        System.out.println("\n\n");

       
        System.out.println("Course at index 1: " + cl.getCourse(1));
        System.out.println("\n\n");

        System.out.println("Index of Computer Science:" + cl.findCourse("Computer Science"));
        System.out.println("\n\n");

       
        String[] arr = cl.convertToArray();
        System.out.println("Array:");
      
       
        for(String course : arr) 
        {
            System.out.println(course);
        }

      
        System.out.println("Sublist: " +cl.getSubList(0, 2));

        System.out.println("\n\n");

      
       

        cl.addCoursesFromList(newCourses);

        System.out.println("After Adding New Courses:");
        cl.displayCourses();
          System.out.println("\n\n");


               
        FileHandler fh = new FileHandler();

    
        String fileName = "sample.txt";

       
        System.out.println("Reading File:");
        fh.readFile(fileName);

       
        System.out.println("\nSearching for 'Java':");
        fh.searchInFile(fileName, "Java");



    }
}