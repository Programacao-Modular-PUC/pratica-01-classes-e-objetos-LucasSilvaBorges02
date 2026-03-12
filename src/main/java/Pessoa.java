import java.util.Scanner;
import java.util.Calendar;

public class Pessoa {

    private String nome;
    private String sobrenome;
    private int idade;
    private double altura;
    private double peso;
    private double IMC;
    private Data data_nascimento;

    public Pessoa(String nome, String sobrenome, double altura, double peso, Data data_nascimento) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.altura = altura;
        this.peso = peso;
        this.data_nascimento = data_nascimento;
    }

    // Métodos de Cálculo
    public double CalculaIMC() {
        this.IMC = peso / (altura * altura);
        return this.IMC;
    }

    public String InformaObesidade() {
        if (IMC < 18.5) return "Abaixo do peso";
        else if (IMC <= 24.9) return "Peso normal";
        else if (IMC <= 29.9) return "Sobrepeso";
        else if (IMC <= 34.9) return "Obesidade grau 1";
        else if (IMC <= 39.9) return "Obesidade grau 2";
        else return "Obesidade grau 3";
    }

    public int calculaIdade(Data nascimento) {
        Calendar hoje = Calendar.getInstance();
        int anoAtual = hoje.get(Calendar.YEAR);
        int mesAtual = hoje.get(Calendar.MONTH) + 1;
        int diaAtual = hoje.get(Calendar.DAY_OF_MONTH);

        int idade = anoAtual - nascimento.getAno();
        if (mesAtual < nascimento.getMes() || 
           (mesAtual == nascimento.getMes() && diaAtual < nascimento.getDia())) {
            idade--;
        }
        this.idade = idade;
        return idade;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public String getSobrenome() { return sobrenome; }
    public int getIdade() { return idade; }
    public double getAltura() { return altura; }
    public double getPeso() { return peso; }
    public double getIMC() { return IMC; }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Pessoa[] pessoas = new Pessoa[10];
        int count = 0;

        for (int i = 0; i < 10; i++) {
            System.out.println("\n--- Cadastro " + (i + 1) + " ---");
            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Sobrenome: ");
            String sobrenome = scanner.nextLine();

            // Validação de duplicidade simples (com o anterior)
            if (i > 0) {
                String nomeAtual = (sobrenome + nome).toLowerCase();
                String nomeAnterior = (pessoas[i-1].getSobrenome() + pessoas[i-1].getNome()).toLowerCase();
                if (nomeAtual.equals(nomeAnterior)) {
                    System.out.println("Nome repetido. Encerrando cadastro.");
                    break;
                }
            }

            System.out.print("Altura (ex: 1.75): ");
            double altura = scanner.nextDouble();

            System.out.print("Peso (ex: 70.5): ");
            double peso = scanner.nextDouble();
            scanner.nextLine(); // Limpa o buffer

            System.out.print("Data de nascimento (dd/mm/aaaa): ");
            String dataStr = scanner.nextLine();
            String[] partes = dataStr.split("/");
            
            Data dataNasc = new Data(
                Integer.parseInt(partes[0]),
                Integer.parseInt(partes[1]),
                Integer.parseInt(partes[2])
            );

            pessoas[i] = new Pessoa(nome, sobrenome, altura, peso, dataNasc);
            pessoas[i].calculaIdade(dataNasc);
            pessoas[i].CalculaIMC();
            count++;
        }

        // Exibição dos resultados
        System.out.println("\n======= RELATÓRIO FINAL =======");
        for (int i = 0; i < count; i++) {
            Pessoa p = pessoas[i];
            System.out.println("Pessoa: " + p.getSobrenome().toUpperCase() + ", " + p.getNome());
            System.out.println("Idade: " + p.getIdade() + " anos | IMC: " + String.format("%.2f", p.getIMC()));
            System.out.println("Status: " + p.InformaObesidade());
            System.out.println("-------------------------------");
        }
        scanner.close();
    }
}