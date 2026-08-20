public class Paciente {
    private String nombre;
    private int DNI;
    private double Peso;
    private double Altura;

    public Paciente(){
        nombre="vacio";
        DNI=0;
        Peso=0;
        Altura=0;
        
    }

    public Paciente(String nombre,int dni,double peso,double altura){
        this.nombre=nombre;
        this.DNI=dni;
        this.Peso=peso;
        this.Altura=altura;
    }

    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public void setDNI(int dni){
        this.DNI=dni;
    }
    public void setPeso(double peso){
        this.Peso=peso;
    }
    public void setAltura(double altura){
        this.Altura=altura;
    }

    public double getAltura() {
        return Altura;
    }
    public String getNombre() {
        return nombre;
    }
    public int getDNI() {
        return DNI;
    }
    public double getPeso() {
        return Peso;
    }
    
    public double MasaCorporal(){
        getAltura();
        getPeso();

        if (Altura<=0||Peso<=0) {
            System.out.println("ingrese una altura y peso validas..");
            return 0;
        }
        return Peso/(Altura*Altura);
        
    }

    public String estadoNutricional(){
        double IMC=MasaCorporal();
        if (IMC==0) {
            return "valor invalido...";
            
        }
        if (IMC<18.5) {
           return "usted se esta muriendo..";
        }else if (IMC>=18.5&&IMC<=24.9) {
            return "usted esta bien...";
        }else if (IMC>=25&&IMC<=29.9) {
           return "usted esta muy gordo...";
        }else{
            return "usted se va a morir pronto...";
        }

    }



}
