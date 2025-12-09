
final class finalclass{
    void test(int a){
        System.out.println("I am in finalclass with value of a = "+a);
    }
}

class finalClasss{
    public static void main(String args[]){
        finalclass fc = new finalclass();
        fc.test(7);
    }
}