package ApnaCollage_2025;

import java.util.Scanner;

public class TWODArray {
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        int rows = sc.nextInt();

        int coloums = sc.nextInt();

        int [][] numbers = new int [rows][coloums];

        for(int i = 0; i<rows; i++) {

            for(int j = 0; j<coloums; j++) {

                numbers[i][j] = sc.nextInt();
            }
        }

        int x = sc.nextInt();

        for(int i = 0; i<rows;i++) {

            for(int j = 0; j<coloums; j++) {

                if(numbers[i][j] == x) {

                    System.out.println("x found at locations ( "+ i +"," + j + ")");
                }
            }
        }

        // for(int i = 0; i<rows; i++) {

        //     for(int j = 0; j<coloums; j++) {

        //         System.out.print(numbers[i][j] + " ");
        //     }
            

        //     System.out.println();
        // }

        sc.close();
    }
}
