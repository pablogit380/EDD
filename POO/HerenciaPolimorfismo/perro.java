package HerenciaPolimorfismo;

/**
 * perro
 */
public class perro extends mascota {

    public perro(String nombre){
        super(nombre);
    }
    public void Saludar(){
        System.out.println("hola soy un perro");
        super.Saludar();
        System.out.println("guau guau");
    }

    
}