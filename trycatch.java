class trycatch{
    public static void main(String args[]){
        int a = 50;
        int b = 0;

        try{
            int c = a/b;
            System.out.println("the result is "+c);
        }
        catch(Exception e){
            System.out.println("We cannot divide any number by 0");
            System.out.println(e);
        }
    }
}