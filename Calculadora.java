/**
 * Calculadora — as quatro operações, potência e raiz quadrada em Java.
 *
 * Cada operação é um método próprio. A divisão valida o divisor zero
 * e a raiz valida número negativo. Roda em modo demonstração.
 */
public class Calculadora {

    static double somar(double a, double b) {
        return a + b;
    }

    static double subtrair(double a, double b) {
        return a - b;
    }

    static double multiplicar(double a, double b) {
        return a * b;
    }

    static double dividir(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("não é possível dividir por zero");
        }
        return a / b;
    }

    static double potencia(double base, double expoente) {
        return Math.pow(base, expoente);
    }

    static double raizQuadrada(double numero) {
        if (numero < 0) {
            throw new IllegalArgumentException("raiz de número negativo não existe nos reais");
        }
        return Math.sqrt(numero);
    }

    public static void main(String[] args) {
        System.out.println("=== Calculadora em Java ===");
        double a = 20;
        double b = 4;
        System.out.printf("%.0f + %.0f = %.1f%n", a, b, somar(a, b));
        System.out.printf("%.0f - %.0f = %.1f%n", a, b, subtrair(a, b));
        System.out.printf("%.0f x %.0f = %.1f%n", a, b, multiplicar(a, b));
        System.out.printf("%.0f / %.0f = %.1f%n", a, b, dividir(a, b));
        System.out.printf("2 elevado a 10 = %.0f%n", potencia(2, 10));
        System.out.printf("Raiz quadrada de 144 = %.0f%n", raizQuadrada(144));

        // Verificações
        boolean ok = somar(2, 3) == 5
                && subtrair(10, 4) == 6
                && multiplicar(3, 7) == 21
                && dividir(20, 4) == 5
                && potencia(2, 10) == 1024
                && raizQuadrada(144) == 12;
        try {
            dividir(1, 0);
            ok = false; // deveria ter lançado exceção
        } catch (ArithmeticException esperado) {
            System.out.println("Divisão por zero barrada corretamente ✅");
        }
        System.out.println(ok ? "Teste: OK ✅" : "Teste: FALHOU ❌");
        if (!ok) {
            System.exit(1);
        }
    }
}
