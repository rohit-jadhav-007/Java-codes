
class SuperKeyword{   
    public static void main(String args[]){
        derived d = new derived();
        d.show();
    }
}

class base{
    void show(){
        System.out.println("I am in Base");
    }
}

class derived extends base{
    void show(){
        super.show();
        System.out.println("I am in Derived");
    }    
}
