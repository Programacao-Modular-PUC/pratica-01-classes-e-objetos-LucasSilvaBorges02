public class questao1 {

    // Atributos solicitados
    double h;
    double c1;
    double c2;

    // Construtor para inicializar os catetos
    public questao1(double cateto1, double cateto2) {
        this.c1 = cateto1;
        this.c2 = cateto2;
    }

    // Método para calcular a área: (base * altura) / 2
    public double calculaArea() {
        return (c1 * c2) / 2;
    }

    // Método para calcular a hipotenusa: sqrt(c1^2 + c2^2)
    public double calculaHipotenusa() {
        return Math.sqrt(Math.pow(c1, 2) + Math.pow(c2, 2));
    }

    // Método main para testar o programa
    public static void main(String[] args) {
        // Exemplo: criando um triângulo com catetos 3 e 4
        questao1 triangulo = new questao1(3, 4);

        System.out.println("Área do triângulo: " + triangulo.calculaArea());
        System.out.println("Medida da hipotenusa: " + triangulo.calculaHipotenusa());
    }
}