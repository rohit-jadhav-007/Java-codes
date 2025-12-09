class ThisKeyword4{
    
    ThisKeyword4(){
        System.out.println("I am a Constructor");
    }

    ThisKeyword4(int a ){
        this();
        System.out.println("The value of a is " +a);
    }
    
    public static void main(String args[]){
        ThisKeyword4 th = new ThisKeyword4(7);
    }
}