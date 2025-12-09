import java.util.Scanner;
class trycatch1{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String str = "Ronaldo";
        try{
            int a = sc.nextInt();
            System.out.println(10/a);

            int arr[] = {10,20};
            int b = sc.nextInt();

            System.out.println(arr[b]);
        }
        catch(ArithmeticException e){
            System.out.println("Arithmetic Exeption Handled");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("ArrayIndexOutOfBoundException Handled");
        }
        catch(Exception e){
            System.out.println(" Exeption Handled");
        }
        
        try{
            int x = sc.nextInt();
            System.out.println(str.charAt(x));
        }
        catch(StringIndexOutOfBoundsException e){
            System.out.println("StringIndexOutOfBoundException Handled");
        }
    }
}