import java.util.Scanner; 

public class ReverseAR{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in); 

        System.out.println("Enter the number of elements in the array");
        int n = s.nextInt(); 

        int[] arr = new int[n]; 

        for(int i = 0; i < n; i++){

            System.out.println("Enter the element"); 
            arr[i] = s.nextInt();

        }

        Display(arr, arr.length - 1);

    }

    public static void Display(int[] arr, int a){
        if(a == 0){
            return;
        }

        System.out.println(arr[a]); 

        Display(arr, a - 1);

    }
}