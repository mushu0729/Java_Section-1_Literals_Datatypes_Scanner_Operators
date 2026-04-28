import java.util.Scanner;
public class ScanStatemet {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("ENTER THE INTEGER DATA");
        int a = s.nextInt();
        System.out.println("ENTER THE DOUBLE DATA");
        double d = s.nextDouble();
        System.out.println("ENTER THE BYTE DATA");
        byte b = s.nextByte();
        System.out.println("ENTER THE SHORT DATA");
        short c = s.nextShort();
        System.out.println("ENTER THE FLOAT DATA");
        float f = s.nextFloat();
        System.out.println("ENTER THE LONG DATA");
        long l = s.nextLong();
        System.out.println("ENTER THE STRING DATA");
        String str = s.next();
        s.nextLine();
        System.out.println("ENTER AN CHARACTER DATA");
        char ch = s.nextLine().charAt(3);
        System.out.println("a = " + a);
        System.out.println("d = " + d);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
        System.out.println("f = " + f);
        System.out.println("l = " + l);
        System.out.println("Str = " +str);
        System.out.println("ch = " +ch);
    }
}
