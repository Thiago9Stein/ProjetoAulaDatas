package AulaDatas;

import java.util.Calendar;
import java.util.*;

public class Principal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o dia do nascimento:");
        int dia = scanner.nextInt();

        System.out.println("Digite o mês do nascimento:");
        int mes = scanner.nextInt();

        System.out.println("Digite o ano do nascimento:");
        int ano = scanner.nextInt();

        calcularIdade(dia, mes, ano);

        scanner.close();
    }

    public static void calcularIdade(int dia, int mes, int ano) {
        if (!dataValida(dia, mes, ano)) {
            System.out.println("Data inválida!");
            return;
        }

        Calendar nascimento = Calendar.getInstance();
        nascimento.set(ano, mes - 1, dia);

        Calendar hoje = Calendar.getInstance();

        if (nascimento.after(hoje)) {
            System.out.println("Data de nascimento no futuro! Inválida.");
            return;
        }

        int anos = hoje.get(Calendar.YEAR) - nascimento.get(Calendar.YEAR);
        int meses = hoje.get(Calendar.MONTH) - nascimento.get(Calendar.MONTH);
        int dias = hoje.get(Calendar.DAY_OF_MONTH) - nascimento.get(Calendar.DAY_OF_MONTH);

        if (dias < 0) {
            meses--;
            hoje.add(Calendar.MONTH, -1);
            dias += hoje.getActualMaximum(Calendar.DAY_OF_MONTH);
        }

        if (meses < 0) {
            anos--;
            meses += 12;
        }

        System.out.println("Você tem: " + anos + " anos, " + meses + " meses e " + dias + " dias de idade!");
    }

    public static boolean dataValida(int dia, int mes, int ano) {
        if (ano < 0 || mes < 1 || mes > 12 || dia < 1) {
            return false;
        }

        int[] diasPorMes = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        if (mes == 2 && ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0))) {
            diasPorMes[1] = 29;
        }

        if (dia > diasPorMes[mes - 1]) {
            return false;
        }

        return true;
    }
}