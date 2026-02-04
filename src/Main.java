import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GerenciamentoDeEstoque manager = new GerenciamentoDeEstoque();

        while (true) {
            System.out.println("\n📦 CONTROLE DE ESTOQUE");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Atualizar quantidade");
            System.out.println("4 - Remover produto");
            System.out.println("5 - Ver estoque baixo");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1 -> {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome: ");
                    String name = sc.nextLine();

                    System.out.print("Preço: ");
                    double price = sc.nextDouble();

                    System.out.print("Quantidade: ");
                    int quantity = sc.nextInt();

                    try {
                        manager.addProduto(new Produto(id, name, price, quantity));
                    } catch (IllegalArgumentException e) {
                        System.out.println("❌ " + e.getMessage());
                    }
                }

                case 2 -> manager.listProduto();

                case 3 -> {
                    System.out.print("ID do produto: ");
                    int id = sc.nextInt();
                    System.out.print("Nova quantidade: ");
                    int quantity = sc.nextInt();
                    manager.updateQuantity(id, quantity);
                }

                case 4 -> {
                    System.out.print("ID do produto: ");
                    int id = sc.nextInt();
                    manager.removeProduct(id);
                }

                case 5 -> manager.checkLowStock();

                case 0 -> {
                    System.out.println("👋 Saindo do sistema...");
                    return;
                }

                default -> System.out.println("❌ Opção inválida.");
            }
        }
    }
}
