package OneDAaray;

import java.util.Scanner;

public class Uniquee {
    public static void main(String[] args) 
    
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];
        boolean unique = true;

        for (int i = 0; i < n; i++) 
        {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) 
        {
            for (int j = i + 1; j < n; j++) 
            {
                if (arr[i] == arr[j])
                {
                    unique = false;
                    break;
                }
            }
        }

        if (unique)
        	
            System.out.println("YES");
        
        else
            System.out.println("NO");

        sc.close();
    }
}
