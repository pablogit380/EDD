import java.util.Scanner;
import java.math.*;

public class punto4 {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        int opcion;
        System.out.println("-----BIENVENIDO AL MENU GEOMETRICO-----");

        System.out.println("elija un numero del 1 al 4");
        opcion=ValidacionHelper.leerEnteroEnRango(sc, "opcion", 1, 4);

        if (opcion==1) {
            double lado=ValidacionHelper.leerDouble(sc, "ingrese lado del cuadrado: ");
            double areaCuadrado=lado*lado;
            System.out.println("area del cuadrado: "+areaCuadrado);
            
        }else if (opcion==2) {
            double base=ValidacionHelper.leerDouble(sc, "ingrese base: ");
            double altura=ValidacionHelper.leerDouble(sc, "ingrese altura");
            double areaTriangulo=(base*altura)/2;
            System.out.println("area del triangulo:  "+areaTriangulo);

            
        }else if (opcion==3) {
            double radio=ValidacionHelper.leerDouble(sc, "ingrese radio :");
            double areaCirculo=Math.PI*(radio*radio);
            
        }else {
            System.out.println("a elegido salir,fin del programa....");
        }
    }
}
