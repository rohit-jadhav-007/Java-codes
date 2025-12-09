class Variables{
    
    static int a = 7;     // Global Variable
    int b ;               // Instance Variable
    
    public static void main(String args[]){
        Variables v = new Variables();
        v.b = 10;
        System.out.println("Java");
        System.out.println(v.b);
        System.out.println(a);
    }
}