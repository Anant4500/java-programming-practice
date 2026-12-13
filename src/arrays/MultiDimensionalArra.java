package arrays;

public class MultiDimensionalArra {
    public static void main(String args[]){

        int num[][] = {
                {10, 20, 30},
                {40, 50, 60},
                {70, 80, 90},
        };

        //accessing indivisual elements from the array

        System.out.println ("Element at row 1 and column 2: " + num[0][1]);

        // to print full array

        for(int i=0; i<num.length ; i++){
            for(int j=0; j<num[i].length ; j++) {
                System.out.print(num[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();


        int num1[][] = new int[3][3];
        num1[0][0] = 1;
        num1[0][1] = 2;
        num1[0][2] = 3;
        num1[1][0] = 4;
        num1[1][1] = 5;
        num1[1][2] = 6;
        num1[2][0] = 7;
        num1[2][1] = 8;
        num1[2][2] = 9;

        // to print full array

        for(int i=0; i<num1.length ; i++){
            for(int j=0; j<num1[i].length ; j++) {
                System.out.print(num1[i][j] + " ");
            }
            System.out.println();
        }

        int num2[][][] = new int[3][3][3];

        for (int i=0; i<num2.length; i++){
            for (int j=0; j<num2.length; j++){
                for (int q=0; q<num2.length; q++){

                    num2[i][j][q] = (int)(Math.random() * 10);

                }
            }
        }
        // Printing the 3D array
        for (int i = 0; i < num2.length; i++) {

            System.out.println("Block " + (i + 1));

            for (int j = 0; j < num2[i].length; j++) {

                for (int q = 0; q < num2[i][j].length; q++) {

                    System.out.print(num2[i][j][q] + " ");

                }

                System.out.println();
            }

            System.out.println();
        }


    }
}
