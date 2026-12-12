// Method Overloading - A method with same name but different Parameters

class Computer {
    public int add (int n1, int n2, int n3){
        return  n1 + n2 + n3;
    }
    public int add (int n1, int n2){
        return n1 + n2;
    }
    public double add(double n1, int n2){
        return n1 + n2;
    }

}


public class MethodOverloading {
    public static void main (String args[]){

        Computer obj = new Computer();

        int result = obj.add(5, 7, 8);
        System.out.println(result);

        int result1 = obj.add(5,10);
        System.out.println(result1);


    }
}
