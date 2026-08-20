import java.util.Scanner;
public class MainPaciente {
    public static void main(String[] args) {
        Paciente paciente0=new Paciente();

        Scanner sc=new Scanner(System.in);

        String nombre0=Helper.leerCadena(sc, "ingrese nombre del paciente:");
        double peso0=Helper.leerDoublePositivo(sc, "ingrese el peso del paciente: ");
        double altura0=Helper.leerDoublePositivo(sc, "ingrese la altura del paciente: ");
        int dni0=Helper.leerEnteroPositivo(sc, "ingrese el DNI");

        paciente0.setAltura(altura0);
        paciente0.setPeso(peso0);
        
       

        System.out.println("el nombre del paciente es: "+nombre0);
        System.out.println("el dni es: "+dni0);
        System.out.println("el IMC es %.2f: "+paciente0.MasaCorporal());
        System.out.println("el estado nutricional es: "+paciente0.estadoNutricional());

        
    }
}
