import java.util.Scanner;

public class MainCuentaBancaria {
    public static void main(String[] args) {
        CuentaBancaria cuentadePablo=new CuentaBancaria("Pablo Alba", 0, "ahorro");
        Scanner sc= new Scanner(System.in);

        System.out.println("BIENVENIDO AL MENU DEL CAJERO....");
        
        while (true) {

            System.out.println("1: DEPOSITAR");
            System.out.println("2: RETIRAR");
            System.out.println("3: SALIR");
            int rta=Helper.leerEnteroEnRango(sc, "ELIJA UNA OPCION DEL 1 AL 3", 1, 4);
            
            if (rta==1) {

                double deposito=Helper.leerDouble(sc, "cuanto desea depositar?");
                cuentadePablo.Depositar(deposito);
                System.out.println(cuentadePablo);
            }else if (rta==2) {
                double retiro=Helper.leerDouble(sc, "cuanto desea retirar?..");
                cuentadePablo.Retirar(retiro);
                System.out.println(cuentadePablo);
            }else if (rta==3) {
                System.out.println("saliendo del programa....");
                break;
                
            }else if (rta==4) {
                System.out.println(cuentadePablo.toString());
            }
            
        }
        
    }
}
