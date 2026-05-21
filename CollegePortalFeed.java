//was not able to use comparator in this code. will try to implement it in next code review myself
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;
class Student {
    int studentId;
    String studentName;

    LinkedList<String> notifications = new LinkedList<>();

    Student(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
    }
    void display(){
        System.out.println("Notifications for " + studentName);
        for(String s : notifications){
            System.out.print(s);
        }
    }
}
public class CollegePortalFeed {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while(true){
            System.out.println("\n1 Add Student");
            System.out.println("2 Add Notification");
            System.out.println("3 Display Notifications");
            System.out.println("4 Sesrch Student notifications");
            System.out.println("5 Exit");
            System.out.println("Enter your choice");
            int choice = sc.nextInt();
            
            if(choice ==1){
                System.out.println("Enter Student Id");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.println("Enter Student Name");
                String name = sc.nextLine();
                Student s = new Student(id, name);
                students.add(s);
                System.out.println("Student has been added");
            }
            if(choice == 2){
                System.out.println("Enter Student Id");
                int id = sc.nextInt();
                sc.nextLine();
                boolean found = false;
                for(Student s : students){
                    if(s.studentId == id){
                        System.out.println("Enter Notification");
                        String notification = sc.nextLine();
                        s.notifications.add(notification);
                        System.out.println("Notification has been added");
                        found = true;
                        break;
                    }
                }
                if(!found){
                    System.out.println("Student not found");
                }
            }
            else if(choice == 3){
                System.out.println("Notifications :");
                for(Student s : students){
                    s.display();
                }
            }
            else if(choice == 4){
                System.out.println("Enter Student id");
                int id = sc.nextInt();
                boolean found = false;
                for(Student s : students){
                    if(s.studentId == id){
                        s.display();
                        found = true;
                        break;
                    }
                }
                if(!found){
                    System.out.println("Student not found");
                }
            }
            else{
                System.out.println("Exiting\nThanks");
                break;
            }
        }
        sc.close();
    }
}


