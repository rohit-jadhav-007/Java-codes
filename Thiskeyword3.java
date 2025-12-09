class Thiskeyword3{
    
    int a; // Instance Variable
    Thiskeyword3(int a){ //Local Variable
        this.a=a;
    }
    void show(){
        System.out.println(a);
    }

    public static void main(String args[]){
        Thiskeyword3 tk = new Thiskeyword3(100);
        tk.show();
    }
}