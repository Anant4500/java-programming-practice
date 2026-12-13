package arrays;

public class ArraysCreation {
    public static void main(String args[]){

        int num[] = {7,8,3,9};
        System.out.println(num[0]);

        int num1[] = new int [5];
        num1[0] = 4;
        num1[1] = 8;
        num1[2] = 9;
        num1[3] = 6;
        num1[4] = 7;

        for(int i=0 ; i<5 ; i++){
            System.out.println(num1[i]);

        }
    }
}
