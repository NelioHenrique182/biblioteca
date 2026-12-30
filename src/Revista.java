public class Revista extends Item {

    private int edicao;
    private String editora;

    public Revista(String titulo, int edicao, String editora) {
        super(titulo);
        this.edicao = edicao;
        this.editora = editora;
    }

    public int getEdicao() {
        return edicao;
    }

    public String getEditora() {
        return editora;
    }

    @Override
    public String apresentar() {
        return getTitulo() + "- edição " +   edicao + " (" + editora + ")" + " - " + statusDisponibilidade();
    }


}
