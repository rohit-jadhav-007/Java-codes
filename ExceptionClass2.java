import java.util.*;
class MyException extends Exception{
    public String str(){
        return "Cannot Divide, Number must be Greater then 7";
    }

    public String msg(){
        return "Cannot Divide, Number must be Greater then 7";
    }
}

class ExceptionClass2{
    public static void main(String args[]){
        MyException me = new MyException();
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(num<7){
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