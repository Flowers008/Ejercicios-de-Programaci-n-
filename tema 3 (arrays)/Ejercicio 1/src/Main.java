import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        double[] numeros = new double[10];
        double mayor = numeros[0];
        double menor = numeros[0];

        for (int i = 0; i < numeros.length; i++) {
            String texto = JOptionPane.showInputDialog("Introduce el valor:");
            numeros[i] = Double.parseDouble(texto);
        }

        for (double numero : numeros) {
            if (numero > mayor) {
                mayor = numero;
            }
            if (numero < menor) {
                menor = numero;
            }
        }

        JOptionPane.showMessageDialog(null, "El valor máximo es: " + mayor);
        JOptionPane.showMessageDialog(null, "El valor mínimo es: " + menor);
    }
}