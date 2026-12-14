//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Scanner sc = new Scanner(System.in);
    String mes;
    String[] meses={"enero", "febrero", "marzo", "abril", "mayo", "junio", "julio", "agosto", "septiembre", "octubre", "noviembre", "diciembre"};

    System.out.println("Introduce un mes: ");
    mes = sc.next();
    mes = mes.toLowerCase();

    String resultado = "El mes no existe";

    for (String mess : meses) {
        if (mes.equals(mess)) {
            resultado = "El mes existe";
        }
    }

    System.out.println(resultado);
}

