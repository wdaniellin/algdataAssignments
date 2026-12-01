package LE6Q2;

//studentgrade class that contains student information (first/last name) and includes their grade as well
public class StudentGrade implements Comparable<StudentGrade> {
    private String firstName;
    private String lastName;
    private int grade;

    //empty constructor
    public StudentGrade(){}

    //constructor with all three parameters, firstname lastname and grade
    public StudentGrade(String firstName, String lastName, int grade){
        this.firstName = firstName;
        this.lastName = lastName;
        this.grade = grade;
    }

    //getters and setters (self explanatory)
    public String getFirstName(){
        return firstName;
    }
    public void setFirstName(String firstName){
        this.firstName = firstName;
    }
    public String getLastName(){
        return lastName;
    }
    public void setLastName(String lastName){
        this.lastName = lastName;
    }
    public int getGrade(){
        return grade;
    }
    public void setGrade(int grade){
        this.grade = grade;
    }

    //compareTo method comparing student grades (natural order)
    @Override
    public int compareTo(StudentGrade o){
        if(this.grade > o.grade){
            return 1;
        }
        else if(this.grade < o.grade){
            return -1;
        }
        else {
            return 0;
        }
    }

    //tostring method
    @Override
    public String toString(){
        return String.format(firstName + " " + lastName + ":" + grade);
    }
}