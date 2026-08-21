import java.util.Scanner;

public class Calculadora {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("=== CALCULADORA ===");
        System.out.println("Digite 'sair' para encerrar o programa.");

        while (true) {
            System.out.println("\nOperacoes: +  -  *  /  %");
            System.out.print("Escolha uma operacao: ");

            String operacao = teclado.nextLine().trim().toLowerCase();

            switch (operacao) {
                case "sair" -> {
                    System.out.println("Calculadora encerrada.");
                    teclado.close();
                    return;
                }

                case "+", "-", "*", "/", "%" -> {
                    Double numero1 = lerNumero(teclado, "Digite o primeiro numero: ");

                    if (numero1 == null) {
                        System.out.println("Calculadora encerrada.");
                        teclado.close();
                        return;
                    }

                    Double numero2 = lerNumero(teclado, "Digite o segundo numero: ");

                    if (numero2 == null) {
                        System.out.println("Calculadora encerrada.");
                        teclado.close();
                        return;
                    }

                    switch (operacao) {
                        case "+" -> System.out.println("Resultado: " + (numero1 + numero2));
                        case "-" -> System.out.println("Resultado: " + (numero1 - numero2));
                        case "*" -> System.out.println("Resultado: " + (numero1 * numero2));
                        case "/" -> {
                            if (numero2 == 0) {
                                System.out.println("Erro: nao e possivel dividir por zero.");
                            } else {
                                System.out.println("Resultado: " + (numero1 / numero2));
                            }
                        }
                        case "%" -> {
                            if (numero2 == 0) {
                                System.out.println("Erro: nao e possivel calcular resto por zero.");
                            } else {
                                System.out.println("Resultado: " + (numero1 % numero2));
                            }
                        }
                    }
                }

                default -> System.out.println("Operacao invalida. Tente novamente.");
            }
        }
    }

    public static Double lerNumero(Scanner teclado, String mensagem) {
        while (true) {
            System.out.print(mensagem);

            String entrada = teclado.nextLine().trim();

            if (entrada.equalsIgnoreCase("sair")) {
                return null;
            }

            try {
                return Double.valueOf(entrada.replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido ou 'sair'.");
            }
        }
    }
}

