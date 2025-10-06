import java.util.Scanner;

class Viga {
    private double base;
    private double altura;
    private double comprimento;

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getComprimento() {
        return comprimento;
    }

    public void setComprimento(double comprimento) {
        this.comprimento = comprimento;
    }

    public double calcularVolume() {
        return base * altura * comprimento;
    }
}

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Viga viga = new Viga();

        System.out.print("Informe a base da viga (em metros): ");
        viga.setBase(scanner.nextDouble());

        System.out.print("Informe a altura da viga (em metros): ");
        viga.setAltura(scanner.nextDouble());

        System.out.print("Informe o comprimento da viga (em metros): ");
        viga.setComprimento(scanner.nextDouble());

        double volume = viga.calcularVolume();

        System.out.println("O volume de concreto da viga é: " + volume + " m³");

        scanner.close();
    }
}
