class Variables2{
    static int i = 7;
    public static void main(String args[]){
        int i = 10;

        System.out.println("Local Variable : "+i);
        System.out.println("Global/Static Variable : "+Variables2.i);
    }
}