package HerenciaPolimorfismo;

/**
 * mascota
 */
public class mascota {

    private String nombre;
    
    public mascota(String nombre){
        this.nombre=nombre;
    }
    public void Saludar(){
        System.out.println("me llamo "+this.nombre);
        
    }
}