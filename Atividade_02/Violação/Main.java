package Atividade_02.Violação;

// Main.java
public class Main {

    public static void main(String[] args) {

        Retangulo r = new Quadrado();

        r.setLargura(5);
        r.setAltura(10);

        System.out.println(r.getArea());
        // Esperado: 50
        // Obtido:   100  ← Quadrado sobrescreveu largura ao setar altura
    }
}