class ThisKeyword5{

    ThisKeyword5(){
        this(100);
    }
    ThisKeyword5(int a){
        System.out.println("The value of a is " +a);
    }

    public static void main(String args[]){
        ThisKeyword5 tk = new ThisKeyword5();
    }
}

// this keyword can also called parameterized constructor  of its own class