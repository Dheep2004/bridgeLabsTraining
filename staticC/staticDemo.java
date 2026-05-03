package staticC;
class Student{
    String name;
    static String college = "LPU"; // all objects use lpu as college

    Student(String name){
        this.name = name;
    }
    void display(){
        System.out.println(name + " from " + college);
    }
}

public class staticDemo {
    public static void main(String[] args){
        Student s1 = new Student("Alice");
        Student s2 = new Student("bro");
        s1.display();
        s2.display();
        
    }
}
