package Static;

public class demo {
    public static int dato=7;
    private int num1;

    public demo(){

    }
    public demo(int num1){
        this.num1 =num1;
    }
    public void mostrar(){
        System.out.println(this.num1);
        System.out.println(demo.dato);
    }
}
