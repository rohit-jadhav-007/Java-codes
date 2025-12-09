
class MainAnimal{
    public void walk(){
        System.out.println("I Am Walking");
    }
}

class bird extends MainAnimal{
    void fly(){
        System.out.println("I Am Flying");
    }

    void eat(){
        System.out.println("I Am Eating");
    }
}


class Animal{
    public static void main(String args[]){
        bird b = new bird();
        b.fly();
        b.eat();
        b.walk();
    }
}