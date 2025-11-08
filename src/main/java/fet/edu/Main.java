package fet.edu;

import fet.edu.animales.Animal;
import fet.edu.animales.Gato;
import fet.edu.animales.Perro;

public class Main {
    public static void main(String[] args) {
        Animal a1 = new Animal();
//        a1.comer();
//        a1.dormir();

        Perro p1 = new Perro();
//        p1.dormir();
//        p1.comer();
//        p1.hacerSonido();

        Animal p2 = new Perro();
        p2.dormir();

        Animal g1 = new Gato();
        g1.dormir();
    }
}