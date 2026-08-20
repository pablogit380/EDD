import java.util.Random;
import java.util.Scanner;

public class punto2 {
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
Random random=new Random();
        int tempHeladas=0;
        int tempCalidas=0;
        double promedio=0;
        int temperatura;
        int medicion;
        double temperaturasMedias;

        medicion=ValidacionHelper.leerEnteroPositivo(sc, "ingrese cuantas mediciones quiere simular: ");

        if (medicion==0) {
            System.out.println("no se permite poner un valor 0..");
            return;
        }

        for(int i = 1; i <= medicion; i++){
            temperatura = random.nextInt(51) - 10;

System.out.println("Temperatura " + i + ": " + temperatura + " °C");

            temperatura=random.nextInt(51)-10;
  
            if (temperatura<0) {
            promedio+=temperatura;
            tempHeladas++;
        }else if (temperatura>=30) {
            promedio+=temperatura;
            tempCalidas++;
        }
        else{
            promedio+=temperatura;
        }
        }
        temperaturasMedias=promedio/medicion;
        System.out.println("las temperaturas promedio eran de: "+temperaturasMedias+"C°");

        System.out.println("temperaturas Calidas: "+tempCalidas);
        System.out.println("temperaturas Heladas: "+tempHeladas);
    }
}
