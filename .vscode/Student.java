import java.util.*;

public class Student {
    int rollno;
    String name;
    int marks[];

    public Student(int rollno, String name, int marks[]){
        this.rollno = rollno;
        this.name = name;
        this.marks = marks;
    }

    double calculateAverage(){
        double sum = 0;
         for(int m: marks){
            sum += m;
         }
         return sum/5.0;
    }

    char calculateGrade(double avg){

        if(avg >= 90){
            return 'A';
        }
        else if(avg >= 75){
            return 'B';
        }
        else if(avg >= 60){
            return 'C';
        }
        else{
            return 'D';
        }
    }

    void displaydetails(){
        double avg = calculateAverage();
        System.out.println("Roll No: " + rollno);
        System.out.println("Name: " + name);
        System.out.println("Average: " + avg);
        System.out.println("Grade: " + calculateGrade(avg));
    }

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
     
      int rollno = sc.nextInt();
      sc.nextLine();
      String name = sc.nextLine();
      int marks[] = new int[5];
     for(int i=0;i<5;i++){
         marks[i] = sc.nextInt();
     }
     Student s = new Student(rollno, name, marks);
     s.displaydetails();

     sc.close();
    }
} 