//Lucas Vilarinho
public class A02t02 {
    public static void main(String[] args) {
        
        String nome = args[0];
        double nota1 = Double.parseDouble(args[1]);
        double nota2 = Double.parseDouble(args[2]);
        double media = (nota1 + nota2) / 2;
        System.out.println("Nome do Aluno: " + nome);
        System.out.println("Média calculada: " + media);
    }
}