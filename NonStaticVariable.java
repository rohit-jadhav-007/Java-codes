class NonStaticVariable{
    
    String str;

    public static void main(String args[]){
        NonStaticVariable sv1 = new NonStaticVariable();
        sv1.str = "RTJ";

        NonStaticVariable sv2 = new NonStaticVariable();
        sv2.str = "SRK";

       NonStaticVariable sv3 = new NonStaticVariable();
        sv3.str = "CR7";

        System.out.println(sv1.str);
        System.out.println(sv2.str);
        System.out.println(sv3.str);
    }
}