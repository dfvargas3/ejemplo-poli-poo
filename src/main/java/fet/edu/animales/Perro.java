package fet.edu.animales;

public class Perro extends Animal {

    public void hacerSonido(){
        System.out.println("El perro ladra");
    }

    @Override
    public void dormir(){
        System.out.println("El perro duerme 8 horas");
    }



}
