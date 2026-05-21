import java.util.LinkedList;
import java.util.Scanner;
class stop{
    int stopId;
    String stopName;
stop(int stopId, String stopName){
    this.stopId = stopId;
    this.stopName = stopName;

}
void display(){
    System.out.println(stopId + " " + stopName);
}
}
public class BusRouteManagement {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        LinkedList<stop> stops = new LinkedList<>();

         while (true) {

            System.out.println("\n1 Add Stop");
            System.out.println("2 Remove Stop");
            System.out.println("3 Search Stop");
            System.out.println("4 Display Route");
            System.out.println("5 Exit");
            System.out.println("Enter your choice");
            int choice = sc.nextInt();

            if(choice == 1){
                System.out.println("Enter Stop Id");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.println("Enter Stop Name");
                String name = sc.nextLine();
                stop s = new stop(id, name);
                stops.add(s);
            }
            else if(choice == 2){
                System.out.println("Enter Stop Id");
                int id = sc.nextInt();
                boolean found = false;
                for(stop s : stops){
                    if(s.stopId == id){
                        stops.remove(s);
                        found = true;
                        System.out.println("Stop has been removed");
                        break;
                    }
                }
                if(!found){
                    System.out.println("Stop not found");
                }
            }
            else if(choice == 3){
                System.out.println("Enter Stop Id");
                int id = sc.nextInt();
                boolean found = false;
                for(stop s : stops){
                    if(s.stopId == id){
                        s.display();
                        found = true;
                        break;
                    }
                }
                if(!found){
                    System.out.println("Stop not found");
                }
            }
            else if(choice == 4){
                System.out.println("Bus Route:");
                for(stop s : stops){
                    s.display();
                }
            }
            else if(choice == 5){
                System.out.println("Exiting\nThanks");
                break;
            }
    }
    sc.close();
    
}
}