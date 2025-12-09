class NonStaticVariable2{
    int a = 7;
    public static void main(String args[]){
        NonStaticVariable2 ref = new NonStaticVariable2();
        System.out.println(ref.a);
    }
}