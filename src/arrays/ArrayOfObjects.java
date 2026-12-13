package arrays;
class Students{
    String name;
    int roll_no;
    int marks;
}
public class ArrayOfObjects {
    public static void main(String args[]){

        Students s1 = new Students();
        s1.name = "Anant";
        s1.roll_no = 45;
        s1.marks = 90;

        Students s2 = new Students();
        s2.name = "Rahul";
        s2.roll_no = 35;
        s2.marks = 80;

        Students s3 = new Students();
        s3.name = "Naman";
        s3.roll_no = 20;
        s3.marks = 70;

        Students stud[] = new Students[3];
        stud[0]=s1;
        stud[1]=s2;
        stud[2]=s3;

        for (int i=0; i<stud.length; i++){
            System.out.println ( " Name of Student: "+stud[i].name+" , "+ " Marks Obtained: "+stud[i].marks );
        }


    }
}
