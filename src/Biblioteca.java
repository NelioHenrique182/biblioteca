import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Item> itens = new ArrayList<>();
    private ArrayList<Leitor> leitores = new ArrayList<>();
    private ArrayList<Emprestimo> emprestimos = new ArrayList<>();

    public void cadastrarItem(Item item) {
        itens.add(item);
    }

    public void cadastrarLeitor(Leitor leitor) {
        leitores.add(leitor);
    }

    public void cadastrarEmprestimo(Emprestimo emprestimo) {
        emprestimos.add(emprestimo);
    }

    public void listarItens() {
        for (Item item : itens) {
            System.out.println(item.apresentar());
        }


    }


}
