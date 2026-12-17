public class Main {
    public static void main(String[] args) {

        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis", "Romance");
        Livro livro2 = new Livro ("Java Efetivo", "Joshua Bloch", "Tecnologia");

        System.out.println( livro1.getTitulo());
        System.out.println(livro2.getTitulo());
        System.out.println(livro1.isDisponivel());

    }
}
