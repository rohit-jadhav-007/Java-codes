
class Animal1{
    void show(){
        System.out.println("I am in Animal");
    }
}

class dog extends Animal1{
    void show(){
        System.out.println("I am in Dog");
    }
}


class Polymorphism{
    public static void main(String args[]){
        Animal1 a = new Animal1();
        Animal1 d = new dog();
        dog d1 = new dog();
        a.show();
        d.show();
        d1.show();
    }
}