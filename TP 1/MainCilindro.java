import java.util.Scanner;

public class MainCilindro {

    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);

        Cilindro cilindro1=new Cilindro();

        double radio=Helper.leerDoublePositivo(sc, "ingrese radio del cilindro:  ");
        double altura=Helper.leerDoublePositivo(sc, "ingrese altura del cilindro:  ");

        cilindro1.setAltura(altura);
        cilindro1.setRadio(radio);

        double superficie1=cilindro1.Superficie(radio, altura);
        double volumen1=cilindro1.Volumen(radio, altura);
        System.out.printf("la superficie es : %.2f ",superficie1);
        System.out.printf("el volumen es : %.2f ",volumen1);
    }
    
}
