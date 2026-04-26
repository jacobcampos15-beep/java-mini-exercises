import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<String> arr = new ArrayList<String>();
        arr.add("chicken");
        arr.add("onion");
        arr.add("pasta");

        printArrList(arr);

//how to make every print on a new line?

        arr.remove(0);

        printArrList(arr);

        arr.add(0,"cheese");

        printArrList(arr);

        System.out.println(arr);
    }
    public static void printArrList(ArrayList<String> a) {
        for ( int i = 0; i < a.size(); i++) {
            System.out.print(a.get(i) + ", ");
        }
        System.out.println();
    }
}