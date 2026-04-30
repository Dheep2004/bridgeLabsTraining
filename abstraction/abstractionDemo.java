package abstraction;

abstract class Animal{
    abstract void sound();
    void eat(){
        System.out.println("it's eating");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dog barks");
    }
}

public class abstractionDemo {
    public static void main(String[] args){
        Dog d = new Dog();
        d.sound();
        d.eat();
    }
}
