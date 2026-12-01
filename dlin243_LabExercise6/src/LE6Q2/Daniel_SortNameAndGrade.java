package LE6Q2;
import java.util.Collections;
import java.util.Vector;

/*
Daniel Lin, Nov. 20/26
dlin243@uwo.ca
Program that makes use of a studentgrade class, (which stores a student name and grades). Assigns random grades and then
sorts the names with a modified insertion sort algorithm from the first question
 */
public class Daniel_SortNameAndGrade {
    public static void main(String[] args){
        //call header
        myHeader(6,2);

        //below code copied from the lab
        String[] fnArray = {"Hermione", "Ron", "Harry", "Luna", "Ginny", "Draco", "Dean", "Fred"};
        String[] lnArray = {"Granger", "Weasley", "Potter", "Lovegood", "Weasley", "Malfoy", "Thomas", "Weasley"};
        Integer[] grd = {(int)(60 + Math.random()*26), (int)(60 + Math.random()*26),
                (int)(60 + Math.random()*26), (int)(60 + Math.random()*26),
                (int)(60 + Math.random()*26), (int)(60 + Math.random()*26),
                (int)(60 + Math.random()*26), (int)(60 + Math.random()*26)}; //this is kinda diabolical lol

        //create vector named sg as in lab
        Vector<StudentGrade> sg = new Vector<>();
        for(int i = 0; i < fnArray.length; i++){
            sg.add(new StudentGrade(fnArray[i], lnArray[i], grd[i]));
        }

        //print unsorted Vector using toString()
        System.out.println("The Unsorted Array .............\n" + sg + "\n");

        //sort Vector by grade using Collections.sort() and print
        Collections.sort(sg);
        System.out.println("Sorted by Grades..........\n" + sg + "\n");

        //create StudentGrade array and copy Vector contents into it
        StudentGrade[] sgArray = new StudentGrade[fnArray.length];
        sg.copyInto(sgArray);

        //sort by first names (key = 1) using stable insertion sort and print
        sort(sgArray, 1);
        System.out.println("Sorted by First Names...............");
        printArray(sgArray);
        System.out.println();

        //sort by last names (key = 2) using stable insertion sort and print
        sort(sgArray, 2);
        System.out.println("Sorted by Last Names...............");
        printArray(sgArray);
        System.out.println();

        //call footer
        myFooter(6,2);
    }

    //tweaked stable insertion sort from Q1 (since there is first AND last name)
    //key = 1 sorts by first name, key = 2 sorts by last name. Keys as 1, and 2 specified by lap
    public static void sort(StudentGrade[] arr, int key){
        for(int i = 1; i < arr.length; i++){
            StudentGrade temp = arr[i];
            int j = 0; //declare outside so can be used after nested for-loop

            if(key == 1){
                //compare first names and shift elements right
                for(j = i-1; j >= 0 && arr[j].getFirstName().compareTo(temp.getFirstName()) > 0; j--){
                    arr[j+1] = arr[j];
                }
            } else if(key == 2){
                //compare last names and shift elements right
                for(j = i-1; j >= 0 && arr[j].getLastName().compareTo(temp.getLastName()) > 0; j--){
                    arr[j+1] = arr[j];
                }
            }

            //place temporary variable in correct spot
            arr[j+1] = temp;
        }
    }

    //helper method to print out the StudentGrade array cleanly
    public static void printArray(StudentGrade[] arr){
        for(int i = 0; i < arr.length; i++){
            System.out.printf("%17s : %d\n", arr[i].getFirstName() + " " + arr[i].getLastName(), arr[i].getGrade());
        }
    }

    //method that prints out the header information for the lab exercise
    public static void myHeader(int n, int q){
        System.out.printf("Lab Exercise %d question %d", n, q);
        System.out.println("\nPrepared by: Daniel Lin");
        System.out.println("Student Number: 251482984");
        System.out.println("Goal of this Exercise: Sorting StudentGrade objects by grade, first name, and last name" +
                "\n makes use of insertion sort method from q1, but tweaked a bit to accomodate last and first name"+
                "\n assigns random grades to students"+
                "\n---------------------------\n");
    }

    //method that displays the footer information for lab exercise
    public static void myFooter(int n, int q){
        System.out.printf("-----------\n" +
                "Completion of lab exercise %d question %d was successful!", n, q);
        System.out.println("\nSigning off - Daniel");
    }
}