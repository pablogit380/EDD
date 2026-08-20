import java.util.Scanner;

/**
 * punto1
 */
public class punto1 {

    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
    
        double horaExtra;
        double horasTrabajadas;
        double valorHora;
        String nombre;
        double descuento;
        double salarioNeto;
        double pagoNormal;
        double pagoExtra;
        double salarioBruto;

        System.out.println("Bienvenido a la computadora de la empresa: ");
        nombre=ValidacionHelper.leerCadena(sc, "ingrese nombre del empleado:  ");
        horasTrabajadas=ValidacionHelper.leerDouble(sc, "ingrese horas trabajadas:  ");

        valorHora=ValidacionHelper.leerDouble(sc, "ingrese valor de hora:  ");

        if (horasTrabajadas<=40) {
            salarioBruto=horasTrabajadas*valorHora;   
        }else {
            horaExtra=horasTrabajadas-40;
            pagoExtra=horaExtra*(valorHora*1.5);
            pagoNormal=valorHora*40;
            salarioBruto=pagoNormal+pagoExtra;
        }

        if (salarioBruto<=1000000) {
            descuento=salarioBruto*0.09;
            salarioNeto=salarioBruto-descuento;
        }else if (salarioBruto>1000000&&salarioBruto<=3000000) {
            descuento=salarioBruto*0.12;
            salarioNeto=salarioBruto-descuento;
            
        }else{
            descuento=salarioBruto*0.15;
            salarioNeto=salarioBruto-descuento;
        }

        System.out.println("el salario bruto es: "+salarioBruto);
        System.out.println("el descuento es de :"+descuento);
        System.out.println("el salario neto es: "+salarioNeto);
    }
}