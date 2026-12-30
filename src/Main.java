import java.util.ArrayList;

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

        Revista revista1 = new Revista("Revista Exemplo", 5, "Editora ABC");
        System.out.println(revista1.getTitulo());
        System.out.println("Edição : " + revista1.getEdicao());
        System.out.println(revista1.isDisponivel());

        ArrayList<Item> itens = new ArrayList<>();
        itens.add(livro1);
        itens.add(revista1);

        for (Item item : itens) {
            System.out.println(item.apresentar());
        }

        Emprestimo emprestimo1 = new Emprestimo(leitor1, livro1);
        livro1.setDisponivel(false);
        System.out.println(emprestimo1.getLeitor().getNome() + " pegou " + emprestimo1.getItem().getTitulo());
        System.out.println("Devolver até: " + emprestimo1.getDataDevolucao());
        System.out.println(livro1.apresentar());

        Biblioteca biblioteca = new Biblioteca();
        biblioteca.cadastrarItem(livro1);
        biblioteca.cadastrarItem(revista1);
        biblioteca.cadastrarLeitor(leitor1);
        biblioteca.cadastrarEmprestimo(emprestimo1);
        biblioteca.listarItens();


    }
}
