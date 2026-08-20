import java.util.Scanner;

public class CuentaBancaria {
    String titular;
    double saldo=0;
    String tipoCuenta;
    Scanner sc=new Scanner(System.in);

    public CuentaBancaria(){
        titular="invitado";
        saldo=0;
        tipoCuenta="Ahorro";
    }

    public CuentaBancaria (String titular,double saldoInicial,String tipoCuenta){
        this.titular=titular;
        this.saldo=saldoInicial;
        this.tipoCuenta=tipoCuenta;
    }

    public void Depositar(double monto){
        if (monto>0) {
            saldo+=monto;
        }else{
            System.out.println("error el monto debe ser mayor a 0; ");
        }
    }

    public boolean Retirar(double Monto){
        
        if (Monto>saldo) {
            System.out.println("error,el monto supera el saldo....");
            return false;
        }else if (Monto==0) {
            System.out.println("error el monto debe ser mayor a 0...");
            return false;
        }else{
            saldo=saldo-Monto;
            System.out.println("se retiro con exito...");
            return true;
        }
    }

    @Override
    public String toString(){
        return "titular: "+titular+
        "\n tipo de cuenta: "+tipoCuenta+
        "\n saldo: %.2f "+saldo;
    }



    
}
