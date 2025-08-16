import java.util.*;

public class StudentRegistry{
    private List<String> students = new ArrayList<>();

    private Set<String> courses = new HashSet<>();

    private Map<String , Integer> grades = new HashMap<>();
    


    //Task 1 : store the names of enrolled students
    public void enrollStudent(String studentName){
        students.add(studentName);
    }

    //return the list of all enrolled students
    public List<String>getEnrolledStudents(){
        return students;
    }

     
   //Task 2 : set to unique course
    public void registerCourse(String courseName){
        courses.add(courseName);
    }

    //return the set of all unique courses
    public Set<String> getUniqueCourses(){
        return courses;
    }

    
    //Task 3 : assign grade to student 
    public void assignGrade(String studentName , int grade){
         grades.put(studentName , grade);
    }


    //return the grade for students
    public int getStudentGrade(String studentName){
        return grades.getOrDefault(studentName , -1);
    }


    public static void main(String[] args)
{
    StudentRegistry sr = new StudentRegistry();

    //enroll student
    sr.enrollStudent("Rohit");
    sr.enrollStudent("Ravi");
    sr.enrollStudent("Rohit");


    //Register Course
    sr.registerCourse("DSA");
    sr.registerCourse("JAVA");
    sr.registerCourse("DSA");

    //assign grades
    sr.assignGrade("Rohit" , 78);
    sr.assignGrade("Ravi" , 97);


    //result
    System.out.println("Students : " + sr.getEnrolledStudents());
    System.out.println("Courses : " + sr.getUniqueCourses());
    System.out.println("Grades : " + sr.getStudentGrade("Rohit"));
}





}