abstract class Animal{
    public abstract void sound();
    Animal(){
        System.out.println("Hi Animals");
    }
}

class dog extends Animal{
    public void sound(){
        System.out.println("I am Barking");
    }
}
class tiger extends Animal{
    public void sound(){
        System.out.println("I am Roaring");
    }
}

class Abstractions{
    public static void main(String args[]){
        dog d = new dog();
        tiger t = new tiger();
        d.sound();
        t.sound();
    }
}