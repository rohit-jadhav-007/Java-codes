import java.util.ArrayList;
import java.util.Collections;

class ArrayLists{
    public static void main(String args[]){

        ArrayList<Integer> list = new ArrayList<Integer>();
        //ArrayList<String> list2 = new ArrayList<>();
        //ArrayList<Boolean> list3 = new ArrayList<>();

        // Adding Element in Array
        list.add(0);
        list.add(2);
        list.add(3);
        System.out.println(list);

        System.out.println(list.get(1));
        // Add element in between
        list.add(1,1);
        System.out.println(list);

        //Set element
        list.set(0,5);
        System.out.println(list);

        //Deleting an elemeny
        list.remove(3);
        System.out.println(list);

        //Size
        int Size = list.size();
        System.out.println(Size);

        //Loops
        for(int i= 0; i<Size; i++){
            System.out.print(list.get(i) + " ");
        }

        Collections.sort(list);
        System.out.println();
        for(int i= 0; i<list.size(); i++){
            System.out.print(list.get(i) + " ");
        }
    }
}