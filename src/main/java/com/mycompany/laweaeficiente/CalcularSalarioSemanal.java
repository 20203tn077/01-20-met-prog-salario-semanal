import java.util.Scanner;
public class CalcularSalarioSemanal {
    public static void main(String args[]) {
        Scanner scan = new Scanner (System.in);
        int horasTrabajadas;
        double salarioPorHora, salarioSemanal;
        System.out.println("Ingresa el número de horas que trabajaste en la semana");
        horasTrabajadas = scan.nextInt();
        System.out.println("Ingresa la cantidad de dinero que ganas por hora");
        salarioPorHora = scan.nextDouble();
        salarioSemanal = horasTrabajadas * salarioPorHora;
        if (horasTrabajadas > 40) {
            salarioSemanal = salarioSemanal + (horasTrabajadas - 40) * salarioPorHora;
            if (horasTrabajadas > 48) {
                salarioSemanal = salarioSemanal + (horasTrabajadas - 48) * salarioPorHora;
            }
        }
        System.out.println("Tu salario de esta semana es de $"+salarioSemanal);
    }
}
