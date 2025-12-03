import java.util.Scanner;

// Classe principal
// Execução do banco
public class Main {
    public static void main(String[] args) {
        // Todas as variaveis são declaradas de inicio para não ocorrer nenhum erro.
        boolean run = true;
        double preco;
        double novoPreco;
        int opcao;
        int idDelete;
        int idAtualizar;
        String nome;

        Scanner sc = new Scanner(System.in);
        // Instancia o objeto DAO para ter acesso aos métodos de persistência.
        ProdutoDAO dao = new ProdutoDAO();
        // do while usado para o loop principal.
        do {
            // while true, uma forma rapida de fazer o mesmo de do while.
            while (true) {
                try {
                    // Menu principal para navegar nas opções.
                    System.out.println("=== MENU DE ESTOQUE ===");
                    System.out.println("O que você quer fazer?");
                    System.out.println("[1]. Cadastrar produto.");
                    System.out.println("[2]. Atualizar produto.");
                    System.out.println("[3]. Deletar produto.");
                    System.out.println("[4]. Sair.");

                    opcao = sc.nextInt();
                    sc.nextLine(); // Limpa o buffer do Scanner após a leitura de um inteiro.
                    break;
                } catch (Exception e) {
                    System.out.println("Erro! Apenas digite números inteiros.");
                    sc.nextLine(); // Limpa o buffer do Scanner após a leitura de um inteiro.
                }
            }

            // Cadastro do produto.
            if (opcao ==1) {
                System.out.println("=== CADASTRO DE PRODUTO ===");

                // --- 1. Operação CREATE (Criação) ---
                System.out.print("Digite o nome do produto: ");
                nome = sc.nextLine();

                // while true usado para garantir que ´preco´ tenha valor.
                while (true) {
                    // try usado para caso ocorra um erro de valor
                    try {
                        System.out.print("Digite o preço do produto: ");
                        preco = sc.nextDouble();
                        break;
                    } catch (Exception e) {
                        System.out.println("Erro! Digite um valor double. (Ex: 5,5)");
                    }
                    sc.nextLine(); // Limpa o buffer do Scanner após a leitura de um inteiro.
                }

                // Cria o objeto POO (sem ID, que será gerado pelo BD).
                Produto novo = new Produto(nome, preco);
                // Chama o método DAO para persistir o objeto.
                dao.inserir(novo);
            }

            if (opcao == 2) {
                // --- 3. Operação UPDATE (Atualização) ---
                System.out.println("\n=== ATUALIZAR UM PRODUTO ===");
                while (true) {
                    try {
                        System.out.print("Digite o ID do produto que deseja atualizar: ");
                        idAtualizar = sc.nextInt();
                        sc.nextLine(); // Limpa o buffer do Scanner após a leitura de um inteiro.
                        break;
                    } catch (Exception e) {
                        System.out.println("Erro! Apenas digite números inteiros.");
                        sc.nextLine(); // Limpa o buffer do Scanner após a leitura de um inteiro.
                    }
                }

                System.out.print("Novo nome: ");
                String novoNome = sc.nextLine();

                while (true) {
                    try {
                        System.out.print("Novo preço: ");
                        novoPreco = sc.nextDouble();
                        sc.nextLine(); // Limpa o buffer do Scanner após a leitura de um inteiro.
                        break;
                    } catch (Exception e) {
                        System.out.println("Erro! Digite um valor double.");
                        sc.nextLine(); // Limpa o buffer do Scanner após a leitura de um inteiro.
                    }
                }

                // Cria o objeto produto completo (com ID) para enviar a atualização.
                Produto atualizado = new Produto(idAtualizar, novoNome, novoPreco);
                dao.atualizar(atualizado);
            }

            // --- 2. Operação READ (Leitura/Listagem) ---
            // Esse if impede que numeros diferentes de 1 a 3 chamem a lista de produtos.
            // isso vale para a opcão 4, que finaliza o programa
            if (opcao > 0 && opcao < 4) {
                    System.out.println("\n--- LISTA DE PRODUTOS ---");
                // Chama o método DAO que retorna a lista de objetos Aluno do BD.
                for (Produto p : dao.listar()) {
                    System.out.println(p.getId() + " - " + p.getNome() + " - " + p.getPreco());
                }
            }

            if (opcao == 3){
                // --- 4. Operação DELETE (Exclusão) ---
                System.out.println("\n=== DELETAR UM ALUNO ===");
                while (true) {
                    try {
                        System.out.print("Digite o ID do aluno que deseja deletar: ");
                        idDelete = sc.nextInt();
                        sc.nextLine(); // Limpa o buffer do Scanner após a leitura de um inteiro.
                        break;
                    } catch (Exception e) {
                        System.out.println("Erro! Apenas digite números inteiros.");
                        sc.nextLine(); // Limpa o buffer do Scanner após a leitura de um inteiro.
                    }
                }

                // Chama o método DAO para deletar o registro pelo ID.
                dao.deletar(idDelete);
            }

            if (opcao == 4) {
                System.out.println("Encerrando programa...");
                run = false;
            }
        } while (run); // run é sempre True para continuar o loop, caso o contrario,
        sc.close();    // o programa finaliza fechando o scanner.
    }
}
