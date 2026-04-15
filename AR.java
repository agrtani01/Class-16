import java.util.Scanner; 

public class AR{
    public static void main(String[] args){

        Scanner s = new Scanner(System.in);

        System.out.println("Enter the number of elements in the array"); 
        int n = s.nextInt();

        int[] arr = new int[n];

        for(int i = 0; i < n; i++){

            System.out.println("enter the element"); 
            arr[i] = s.nextInt();

            

        }


        Display(arr, 0);

    }

    public static void Display(int[] arr, int a){
        if(a == arr.length){
            return;
        }

        System.out.println(arr[a]);

        Display(arr, a+1);
    }
}