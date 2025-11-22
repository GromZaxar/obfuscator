import java.util.Scanner;public class A{public static void main(String[]a){Scanner s1=new Scanner(System.in);
    System.out.println("Введите длину:");int p1=s1.nextInt();System.out.println("Длина: "+p1);
    System.out.println(" ");Scanner s2=new Scanner(System.in);System.out.println("Введите ширину:");
    int p2=s2.nextInt();System.out.println("Ширина: "+p2);System.out.println(" ");Scanner s3=new Scanner(System.in);
    System.out.println("Введите высоту:");int p3=s3.nextInt();System.out.println("Высота: "+p3);System.out.println(" ");
    int V=p1*p2*p3;System.out.println("Объем: "+V);int S=(p1*p1+p2*p2+p3*p3)*2;System.out.println("Площадь поверхности: "+S);}}