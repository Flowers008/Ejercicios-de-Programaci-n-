import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el valor del radio: ");
        float radioUsuario = sc.nextFloat();

        Esfera figura = new Esfera(radioUsuario);

        System.out.println("Longitud de la circunferencia: "+ figura.calcularLongitud());
        System.out.println("Área del círculo: " + figura.calcularArea());
        System.out.println("Volumen de la esfera: " + figura.calcularVolumen());

        sc.close();
    }
}
