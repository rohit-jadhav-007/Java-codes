import java.util.*;

class MyException extends Exception{
    public String str(){
        return "I Am str()";
    }

    public String msg(){
        return "I Am msg";
    }
}

class ExceptionClass{
    public static void main(String args[]){
        
        MyException me = new MyException();
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a<9){
            try{
                throw new MyException();
            }
            catch(Exception e){
                System.out.println(me.str());
                System.out.println(me.msg());
                e.printStackTrace();
            }
        }
    }
}