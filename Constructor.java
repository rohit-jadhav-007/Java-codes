
class base{
    base(){
        System.out.println("I am contstuctor from base class");
    }
    base(int num){
        System.out.println("I am Constructore of Base class with value - "+num);
    }
}

class derived extends base{

    derived(){
        super(7);
        System.out.println("I am connstructor from derived class");
    }

}

class Constructor{
    public static void main(String args[]){
        base b = new base();
        derived d = new derived();

    }
}