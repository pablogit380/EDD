

/**
 * Cilindro
 */
public class Cilindro {
    private double radio;
    private double altura;

    public Cilindro(){
        radio=1.0;
        altura=1.0;
    }

    public Cilindro(double radio,double altura){
        this.radio=radio;
        this.altura=altura;
    }

    public void setRadio(double radio){

        if (radio<=0) {
            throw new IllegalStateException("no seas bruto");
        }
        this.radio=radio;
    }

    public void setAltura(double altura){
        this.altura=altura;
    }

    public double getAltura() {
        return altura;
    }
    public double getRadio() {
        return radio;
    }

    public double Volumen(double radio,double altura){
        return Math.PI*(radio*radio)*altura;
    }

    public double Superficie(double radio,double altura){
        return 2*Math.PI*radio*(radio+altura);
    }


}