class employeeManagement{
    static String companyName = "Bro company";
    static int totalEmployees=1;
    final int id ;
    String name;
    String designation;
    
    employeeManagement(int id, String name,String designation){
       this.id =id;
       this.name = name;
       this.designation = designation;

    }
    void display(){
        System.out.println(id + " " + name + " " + designation + " ");

    }
    
    static void displayTotalEmployees(){
        System.out.println("Total Employees : " + totalEmployees);
    }
    

public static void main(String[] args){
    employeeManagement e1 = new employeeManagement(1,"Dheeptha","SDE");
     if(e1 instanceof employeeManagement){
        e1.display();
     }
     displayTotalEmployees();
}
}