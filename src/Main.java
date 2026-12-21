public class Main {
    public static void main(String[] args) {

        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis", "Romance");
        Livro livro2 = new Livro ("Java Efetivo", "Joshua Bloch", "Tecnologia");

        System.out.println( livro1.getTitulo());
        System.out.println(livro2.getTitulo());
        System.out.println(livro1.isDisponivel());

        Leitor leitor1 = new Leitor("João Silva", "123456789", "joao.2@gmail.com", "Rua A, 123", "123.456.789-00");
        System.out.println(leitor1.getNome());
        System.out.println(leitor1.getTelefone());

    }
}
