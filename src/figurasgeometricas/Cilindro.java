package figurasgeometricas;

public class Cilindro extends Circulo {
    private double altura;

    // Constructor vacío
    public Cilindro() {
        super();
        this.altura = 0.0;
    }

    // Constructor con parámetros
    public Cilindro(int x, int y, double radio, double valorAltura) {
        super(x, y, radio);
        this.altura = valorAltura;
    }

    public void establecerAltura(double valorAltura) {
        this.altura = valorAltura;
    }

    public double obtenerAltura() {
        return this.altura;
    }

    @Override
    public double obtenerArea() {
        // Área del cilindro: 2 * área de la base + circunferencia * altura
        return (2 * super.obtenerArea()) + (obtenerCircunferencia() * altura);
    }

    @Override
    public double obtenerVolumen() {
        // Volumen: área de la base * altura
        return super.obtenerArea() * altura;
    }

    @Override
    public String obtenerNombre() {
        return "Cilindro";
    }

    @Override
    public String toString() {
        return super.toString() + "; Altura = " + this.altura;
    }
}