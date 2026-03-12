import java.util.Scanner;

public class Pessoa {

    // Atributos
    private String nome;
    private String sobrenome;
    private int idade;
    private double altura;
    private double peso;
    private double IMC;

    // Construtor
    public Pessoa(String nome, String sobrenome, int idade, double altura, double peso) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.idade = idade;
        this.altura = altura;
        this.peso = peso;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getSobrenome() { return sobrenome; }
    public void setSobrenome(String sobrenome) { this.sobrenome = sobrenome; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public double getIMC() { return IMC; }

    // Método para calcular IMC
    public double CalculaIMC() {
        this.IMC = peso / (altura * altura);
        return this.IMC;
    }

    // Método para informar faixa de obesidade
    public String InformaObesidade() {
        if (IMC < 18.5) return "Abaixo do peso";
        else if (IMC <= 24.9) return "Peso normal";
        else if (IMC <= 29.9) return "Sobrepeso";
        else if (IMC <= 34.9) return "Obesidade grau 1";
        else if (IMC <= 39.9) return "Obesidade grau 2";
        else return "Obesidade grau 3";
    }

    // Método main
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Sobrenome: ");
        String sobrenome = scanner.nextLine();

        System.out.print("Idade: ");
        int idade = scanner.nextInt();

        System.out.print("Altura (ex: 1.75): ");
        double altura = scanner.nextDouble();

        System.out.print("Peso (ex: 70.5): ");
        double peso = scanner.nextDouble();

        Pessoa pessoa = new Pessoa(nome, sobrenome, idade, altura, peso);
        pessoa.CalculaIMC();

        System.out.println("IMC: " + pessoa.getIMC());
        System.out.println("Classificação: " + pessoa.InformaObesidade());

        scanner.close();
    }
}