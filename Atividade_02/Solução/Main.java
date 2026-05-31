package Atividade_02.Solução;

public class Main {

    public static void main(String[] args) {

        Forma retangulo = new Retangulo(5, 10);
        Forma quadrado = new Quadrado(10);

        System.out.println(retangulo.getArea()); // 50
        System.out.println(quadrado.getArea());  // 100
    }
}