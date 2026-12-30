public class Livro extends Item {

    private String autor;
    private String categoria;

    public Livro(String titulo, String autor, String categoria) {
        super(titulo);
        this.autor = autor;
        this.categoria = categoria;
    }

    public String getAutor() {
        return autor;
    }

    public String getCategoria() {
        return categoria;
    }

    @Override
    public String apresentar() {
        return getTitulo() + "-" + autor + " (" + categoria + ")" + " - " + statusDisponibilidade();   }


    }

