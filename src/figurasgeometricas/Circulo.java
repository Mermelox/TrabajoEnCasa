package figurasgeometricas;

public class Circulo extends Punto {
    private double radio;

    // Constructor vacío
    public Circulo() {
        super();
        this.radio = 0.0;
    }

    // Constructor con parámetros
    public Circulo(int x, int y, double valorRadio) {
        super(x, y);
        this.radio = valorRadio;
    }

    public void establecerRadio(double valorRadio) {
        this.radio = valorRadio;
    }

    public double obtenerRadio() {
        return this.radio;
    }

    public double obtenerDiametro() {
        return 2 * radio;
    }

    public double obtenerCircunferencia() {
        return Math.PI * obtenerDiametro();
    }

    @Override
    public double obtenerArea() {
        return Math.PI * (radio * radio);
    }

    @Override
    public String obtenerNombre() {
        return "Circulo";
    }

    @Override
    public String toString() {
        return "Centro = " + super.toString() + "; Radio = " + this.radio;
    }
}
