
class A{
    int a =20;
}

class B extends A{
    int a =10;
    void show(){
        System.out.println("value of a is "+a);
        System.out.println("value of a is "+super.a);
    }
}


class SuperKeyword2{
    public static void main(String args[]){
        B b = new B();
        b.show();
    }
}