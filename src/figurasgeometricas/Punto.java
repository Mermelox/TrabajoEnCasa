package figurasgeometricas;

public class Punto implements IFigura {
    private int x;
    private int y;

    // Constructor vacío UML
    public Punto() {
        this.x = 0;
        this.y = 0;
    }

    // Constructor con parámetros
    public Punto(int valorX, int valorY) {
        this.x = valorX;
        this.y = valorY;
    }

    // Métodos UML
    public void establecerX(int valorX) {
        this.x = valorX;
    }

    public int obtenerX() {
        return this.x;
    }

    public void establecerY(int valorY) {
        this.y = valorY;
    }

    public int obtenerY() {
        return this.y;
    }

    @Override
    public double obtenerArea() {
        return 0.0;
    }

    @Override
    public double obtenerVolumen() {
        return 0.0;
    }

    @Override
    public String obtenerNombre() {
        return "Punto";
    }

    @Override
    public String toString() {
        return "[" + x + ", " + y + "]";
    }
}