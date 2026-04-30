package inheritance;

class Animal{
    String name;
    Animal(){
        System.out.println("Animal Constructor");
    }
    void eat(){
        System.out.println(name +"is eating");
    }
}

class Dog extends Animal{ //single inheritance
    Dog(){
        System.out.println("Dog Constructor");
    }
    void bark(){
        System.out.println(name +"is barking");
    }
}
class puppy extends Dog{ //multi level inheritance
    puppy(){
        System.out.println("Puppy Constructor");

    }
    void weep(){
        System.out.println(name +"is weeping");
    }
}
class cat extends Animal{ //hierarchical inheritance
    cat(){
        System.out.println("Cat Constructor");
    }
    void meow(){
        System.out.println(name + "is meowing");
    }
}
public class InheritanceDemo {
public static void main(String[] args){
    System.out.println("single");
    Dog d = new Dog();
    d.name = "Tommy";
    d.eat();
    d.bark();

    System.out.println("multi level");
    puppy p = new puppy();
    p.name = "Bubbles";
    p.eat();
    p.bark();
    p.weep();

    System.out.println("hierarchical");
    cat c = new cat();
    c.name = "rosy";
    c.eat();
    c.meow();


}
}