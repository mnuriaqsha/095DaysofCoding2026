import java.util.Scanner;
public class Day95 {
static double hasil(double a, double b, char pilihan){

if (pilihan == '+') {  
        return a + b;  
    } else if (pilihan == '-') {  
        return a - b;  
    } else if (pilihan == '*') {  
        return a * b;  
    } else if (pilihan == '/') {  
        return a / b;  
    } else {  
        return 0;   
    }  
      
}  
  
public static void main (String []args){  
    Scanner hi = new Scanner (System.in);  
      
    System.out.print("Masukkan angka a: ");  
    double a = hi.nextDouble();  
      
    System.out.print("\n  +\n  -\n  *\n  /\n");  
      
    System.out.print("\nPilih operasi: ");  
    char pilihan = hi.next().charAt(0);  
      
    System.out.print("\nMasukkan angka b: ");  
    double b = hi.nextDouble();  
      
    if (pilihan == 4 && b == 0){  
        System.out.println("EROR");  
    } else {  
          
    }  
      
    System.out.println("\nHasil perhitungan: "+ hasil(a,b,pilihan));  
}

}
