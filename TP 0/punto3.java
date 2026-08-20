import java.util.Scanner;
public class punto3 {
    static Scanner sc=new Scanner(System.in);

    public static void main(String[] args) {
        double preguntas;
        double respuestaCorrectas=0;
        String estudiante;
        double porcentaje;

        estudiante=ValidacionHelper.leerCadena(sc, "ingrese el nombre del estudiante:" );

        preguntas=ValidacionHelper.leerEnteroPositivo(sc, "ingrese cantidad de preguntas: ");

        respuestaCorrectas=ValidacionHelper.leerEnteroPositivo(sc, "ingrese respuestas correctas: ");

        porcentaje=(respuestaCorrectas/preguntas)*100;

        if (porcentaje>=90) {
            System.out.println("excelente: ");
        }else if (porcentaje>=70&&porcentaje<=89.99) {
            System.out.println("muy bueno: ");
        }else if (porcentaje>=50 && porcentaje<=69.99) {
            System.out.println("aprobado");
        }else if (porcentaje<50) {
         System.out.println("desaprobado");   
        }


        System.out.println("porcentaje: "+porcentaje);
    }
}
