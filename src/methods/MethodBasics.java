package methods;

class Computer{

    //Method 1
    public void playMusic()
    {
        System.out.println("Playing Music...");
    }

    //Method 2
    public String getMeAPen(int cost){

        if (cost >= 10){
            return "Pen";
        }
        else{
            return "Nothing";
        }
    }

}

public class MethodBasics {
    public static void main (String args[]){

        Computer obj = new Computer();

        obj.playMusic();

        String src = obj.getMeAPen(20);
        System.out.println(src);
    }

}
