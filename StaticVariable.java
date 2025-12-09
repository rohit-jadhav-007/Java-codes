class StaticVariable{
    
    static String str;

    public static void main(String args[]){
        StaticVariable sv1 = new StaticVariable();
        sv1.str = "RTJ";

        StaticVariable sv2 = new StaticVariable();
        sv2.str = "SRK";

        StaticVariable sv3 = new StaticVariable();
        sv3.str = "CR7";        // It Will Print CR7 , Since it is the Latest Updated Value

        System.out.println(sv1.str);
        System.out.println(sv2.str);
        System.out.println(sv3.str);
    }
}