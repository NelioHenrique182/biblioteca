import java.time.LocalDate;

public class Emprestimo {

    private Leitor leitor;
    private Item item;
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    public Leitor getLeitor() {
        return leitor;
    }

    public Item getItem() {
        return item;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public Emprestimo(Leitor leitor, Item item) {
        this.leitor = leitor;
        this.item = item;
        this.dataEmprestimo = LocalDate.now();
        this.dataDevolucao = LocalDate.now().plusDays(14);



    }
}
