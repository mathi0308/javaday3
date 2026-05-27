import java.util.Scanner;
public class array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        //print
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        //int[]arr={1,2,3,4,5};
        //System.out.println(arr[0]);

       /*   for(int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }*/
           sc.close();
    }
}
