package oop.lsp;

public class Sparrow implements Flyable {
    @Override
    public void move() {
        System.out.println("Sparrow walks");
    }

    @Override
    public void fly() {
        System.out.println("Sparrow flies");
    }
}
