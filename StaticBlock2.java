class StaticBlock2{
    
    static int a ;
    static void sb(){
        System.out.println("------- In The Static Method -------");
        a = 40;
        System.out.println("a = "+a);
        a=50;
        System.out.println();
    }

    static{
        System.out.println("------- In the Static Block -------");
        System.out.println("a = "+a);
        a=10;
        System.out.println();
    }
    
    public static void main(String args[]){
        System.out.println("------- In Main --------");
        sb();
        System.out.println("a = "+a);
        System.out.println("------- STOP -------");

    }
    static{
        System.out.println("------- In the Static Block 2 -------");
        System.out.println("a = "+a);
        a=20;
        System.out.println();
    }
}