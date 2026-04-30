import java.util.Scanner;

class MyBirthdayTest{
    public static void main(String[] args){
        Scanner sin = new Scanner(System.in);

        int y = sin.nextInt();
        int m = sin.nextInt();
        int d = sin.nextInt();
        
        MyBirthday B = new MyBirthday(y, m, d);

        System.out.println(B.toString());
    }
}