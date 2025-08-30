package holamundo;

import java.util.Scanner;

public class SalarioEmpleado {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Pedir el salario base
        System.out.print("Ingrese el salario base del empleado: Q");
        double salarioBase = entrada.nextDouble();

        // Calcular descuentos
        double descuentoIGSS = salarioBase * 0.0483;  // 4.83%
        double descuentoIRTRA = salarioBase * 0.01;   // 1%

        // Salario líquido
        double salarioLiquido = salarioBase - descuentoIGSS - descuentoIRTRA;

        // Mostrar resultados
        System.out.println("--------- Detalle de Cálculo ---------");
        System.out.println("Salario Base: Q" + salarioBase);
        System.out.println("Descuento IGSS (4.83%): Q" + descuentoIGSS);
        System.out.println("Descuento IRTRA (1%): Q" + descuentoIRTRA);
        System.out.println("Salario Líquido: Q" + salarioLiquido);

        entrada.close();
    }
}

