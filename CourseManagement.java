import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class Course {

    int courseId;
    String courseName;
    double fees;

    ArrayList<String> students = new ArrayList<>();

    Course(int courseId, String courseName, double fees) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.fees = fees;
    }

    void display() {

        System.out.println("Course Id: " + courseId);
        System.out.println("Course Name: " + courseName);
        System.out.println("Fees: " + fees);

        System.out.println("Students:");
        for (String s : students) {
            System.out.println(s);
        }

        System.out.println();
    }
}

public class CourseManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Course> courses = new ArrayList<>();

        while (true) {

            System.out.println("\n1 Add Course");
            System.out.println("2 Enroll Student");
            System.out.println("3 Search Course");
            System.out.println("4 Sort Courses by Fees");
            System.out.println("5 Display Courses");
            System.out.println("6 Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {

                System.out.print("Enter Course Id: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Course Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Course Fees: ");
                double fees = sc.nextDouble();

                Course c = new Course(id, name, fees);
                courses.add(c);

                System.out.println("Course has been added");

            } 
            else if (choice == 2) {

                System.out.print("Enter Course Id: ");
                int id = sc.nextInt();
                sc.nextLine();

                boolean found = false;

                for (Course c : courses) {

                    if (c.courseId == id) {

                        System.out.print("Enter Student Name: ");
                        String studentName = sc.nextLine();

                        c.students.add(studentName);

                        found = true;

                        System.out.println("Student has been enrolled");

                        break;
                    }
                }

                if (!found) {
                    System.out.println("Course not found");
                }

            } 
            else if (choice == 3) {

                System.out.print("Enter Course Id to search: ");
                int id = sc.nextInt();

                boolean found = false;

                for (Course c : courses) {

                    if (c.courseId == id) {

                        c.display();

                        found = true;

                        break;
                    }
                }

                if (!found) {
                    System.out.println("Course not found");
                }

            } 
            else if (choice == 4) {

                Comparator<Course> feeComparator = new Comparator<Course>() {

                    @Override
                    public int compare(Course c1, Course c2) {

                        if (c1.fees > c2.fees) {
                            return 1;
                        } 
                        else if (c1.fees < c2.fees) {
                            return -1;
                        } 
                        else {
                            return 0;
                        }
                    }
                };

                Collections.sort(courses, feeComparator);

                System.out.println("Courses sorted by fees");

            } 
            else if (choice == 5) {

                for (Course c : courses) {
                    c.display();
                }

            } 
            else if (choice == 6) {

                System.out.println("Exiting\nThanks");

                break;
            }
        }

        sc.close();
    }
}
// import java.util.ArrayList;
// import java.util.Scanner;
// //import java.util.Collections;
// class Course {

//     int courseId;
//     String courseName;
//     double fees;

//     ArrayList<String> students = new ArrayList<>();
//     Course(int courseId, String courseName, double fees) {
//         this.courseId = courseId;
//         this.courseName = courseName;
//         this.fees = fees;
//     }
//     void display() {

//         System.out.println("Course Id: " + courseId);
//         System.out.println("Course Name: " + courseName);
//         System.out.println("Fees: " + fees);

//         System.out.println("Students:");
//         for (String s : students) {
//             System.out.println(s);
//         } 
//         System.out.println();
//     }
// }

// public class CourseManagement {

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         ArrayList<Course> courses = new ArrayList<>();

//         while (true) {
//             System.out.println("\n1 Add Course");
//             System.out.println("2 Enroll Student");
//             System.out.println("3 Search Course");
//             System.out.println("4 Sort Courses by Fees");
//             System.out.println("5 Display Courses");
//             System.out.println("6 Exit");

//             System.out.print("Enter your choice: ");
//             int choice = sc.nextInt();

//             if (choice == 1) {

//                 System.out.print("Enter Course Id: ");
//                 int id = sc.nextInt();
//                 sc.nextLine();

//                 System.out.print("Enter Course Name: ");
//                 String name = sc.nextLine();

//                 System.out.print("Enter Course Fees: ");
//                 double fees = sc.nextDouble();

//                 Course c = new Course(id, name, fees);
//                 courses.add(c);
//                 System.out.println("Course has been added");

//             } else if (choice == 2) {

//                 System.out.print("Enter Course Id: ");
//                 int id = sc.nextInt();
//                 sc.nextLine();

//                 boolean found = false;

//                 for (Course c : courses) {
//                     if (c.courseId == id) {

//                         System.out.print("Enter Student Name: ");
//                         String studentName = sc.nextLine();
//                         c.students.add(studentName);
//                         found = true;
//                         System.out.println("Student has been enrolled");
//                         break;
//                     }
//                 }

//                 if (!found) {
//                     System.out.println("Course not found");
//                 }

//             } else if (choice == 3) {

//                 System.out.print("Enter Course Id to search: ");
//                 int id = sc.nextInt();
//                 boolean found = false;
//                 for (Course c : courses) {
//                     if (c.courseId == id) {
//                         c.display();
//                         found = true;
//                         break;
//                     }
//                 }

//                 if (!found) {
//                     System.out.println("Course not found");
//                 }

//             } else if (choice == 4) {
//                for (int i = 0; i < courses.size() - 1; i++) {
//                     for (int j = i + 1; j < courses.size(); j++) {
//                         if (courses.get(i).fees > courses.get(j).fees) {
//                             Course temp = courses.get(i);
//                             courses.set(i, courses.get(j));
//                             courses.set(j, temp);
//                             for (Course c : courses) {
//                                 c.display();

//                             }
//                         }
//                     }
//                 }

//                 System.out.println("Courses sorted by fees");

//             } else if (choice == 5) {
//                 for (Course c : courses) {
//                     c.display();
//                 }
//             } else if (choice == 6) {
//                 System.out.println("Exiting\nThanks");
//                 break;
//             }
//         }
//         sc.close();
//     }
// }