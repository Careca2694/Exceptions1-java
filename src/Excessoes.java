import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Excessoes {

    public static void main(String[] args){

//        method1();
//       System.out.print("End of program");
//
        File file = new File("C:\\temp\\in.txt");
        Scanner sc = null;

        try{
            sc = new Scanner(file);
            while (sc.hasNextLine()){
                System.out.println(sc.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error opening: " + e.getMessage());
        }finally {
            if(sc != null){
                sc.close();
            }
        }

    }


//    public static void method1(){
//        System.out.println("***METHOD 1 START");
//        method2();
//        System.out.println("***METHOD 1 END");
//    }
//
//
//    public static void method2(){
//        System.out.println("***METHOD 2 START***");
//        Scanner sc = new Scanner(System.in);
//
//        try{
//            String [] vect = sc.nextLine().split(" ");
//            int position = sc.nextInt();
//            System.out.println(vect[position]);
//
//        } catch (ArrayIndexOutOfBoundsException e) {
//            System.out.println("Invalid position");
//            e.printStackTrace();
//            sc.next();
//        } catch (InputMismatchException e) {
//            System.out.println("Invalid error");
//        }
//
//        System.out.println("***METHOD 2 END***");
//
//        sc.close();
//    }

}
