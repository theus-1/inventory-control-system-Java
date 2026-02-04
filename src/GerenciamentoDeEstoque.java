import java.util.ArrayList;
import java.util.List;

public class GerenciamentoDeEstoque {

    private List<Produto> produtos = new ArrayList<>();

    public void addProduto(Produto produto) {
        for (Produto p : produtos) {
            if (p.getId() == produto.getId()) {
                System.out.println("❌ ID já existente.");
                return;
            }
        }
        produtos.add(produto);
        System.out.println("✅ Produto cadastrado com sucesso.");
    }

    public void listProduto() {
        if (produtos.isEmpty()) {
            System.out.println("Estoque vazio.");
            return;
        }
        produtos.forEach(System.out::println);
    }

    public void updateQuantity(int id, int newQuantity) {
        for (Produto p : produtos) {
            if (p.getId() == id) {
                p.setQuantity(newQuantity);
                System.out.println("✅ Quantidade atualizada.");
                return;
            }
        }
        System.out.println("❌ Produto não encontrado.");
    }

    public void removeProduct(int id) {
        for (Produto p : produtos) {
            if (p.getId() == id) {
                produtos.remove(p);
                System.out.println("✅ Produto removido.");
                return;
            }
        }
        System.out.println("❌ Produto não encontrado.");
    }

    public void checkLowStock() {
        boolean found = false;
        for (Produto p : produtos) {
            if (p.getQuantity() < 5) {
                System.out.println("⚠ Estoque baixo: " + p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Nenhum produto com estoque baixo.");
        }
    }
}
