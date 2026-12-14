public class Esfera {

    private float radio;

    public Esfera(float radio) {
        this.radio = radio;
    }

    public double calcularLongitud() {
        return 2 * Math.PI * radio;
    }

    public double calcularArea() {
        return Math.PI * Math.pow(radio, 2); // Equivale a PI * radio * radio
    }

    public double calcularVolumen() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radio, 3); // 4.0/3.0 evita división entera
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(float radio) {
        this.radio = radio;
    }
}
