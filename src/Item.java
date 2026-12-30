public class Item {

    private String titulo;
    private boolean disponivel;

    public Item(String titulo) {
        this.titulo = titulo;
        this.disponivel = true; // Por padrão, o item está disponível
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public String apresentar() {
        return titulo;
    }

    public String statusDisponibilidade() {
        return disponivel ? "disponivel" : "emprestado";
    }
}
