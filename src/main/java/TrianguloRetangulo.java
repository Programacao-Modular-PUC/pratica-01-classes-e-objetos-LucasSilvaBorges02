public class TrianguloRetangulo {

    // Atributos solicitados
    double h;
    double c1;
    double c2;

    // Construtor para inicializar os catetos
    public TrianguloRetangulo(double cateto1, double cateto2) {
        this.c1 = cateto1;
        this.c2 = cateto2;
    }

    // Método para calcular a área: (base * altura) / 2
    public double CalculaArea() {
        return (c1 * c2) / 2;
    }

    // Método para calcular a hipotenusa: sqrt(c1^2 + c2^2)
    public double CalculaHipotenusa() {
        this.h = Math.sqrt(Math.pow(c1, 2) + Math.pow(c2, 2));
        return this.h;
    }

    // Método main para testar o programa
    public static void main(String[] args) {
        TrianguloRetangulo triangulo = new TrianguloRetangulo(3, 4);

        System.out.println("Área do triângulo: " + triangulo.CalculaArea());
        System.out.println("Medida da hipotenusa: " + triangulo.CalculaHipotenusa());
    }
}