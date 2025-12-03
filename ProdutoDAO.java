import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {
    // ---------------------------------------------------------
    // MÉTODO 1 — Verificar se o nome do produto já existe
    // Importante para não ter dois produtos iguais
    // ---------------------------------------------------------
    public boolean produtoExiste(String nome) {
        String sql = "SELECT id FROM produtos WHERE nome = ? LIMIT 1";
        try (Connection conn = Conexao.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, nome);

            ResultSet rs = stmt.executeQuery();
            return rs.next();
        
        } catch (Exception e) {
            System.out.println("Erro ao verificar nome: " + e.getMessage());
            return false;
        }
    }
    
    // ---------------------------------------------------------
    // MÉTODO 2 —Cadastrar com verificação
    // ---------------------------------------------------------
    public boolean cadastrar(Produto produto) {
        if (produtoExiste(produto.getNome())) {
            System.out.println("Erro: Esse produto já está cadastrado!");
            return false;
        }
        return inserir(produto);
    }

    // ---------------------------------------------------------
    // MÉTODO 3 — Inserir produto (CREATE)
    // ---------------------------------------------------------
    public boolean inserir(Produto produto) {
        String sql = "INSERT INTO produtos (nome, preco) VALUES (?, ?)";

        try (Connection conn = Conexao.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, produto.getNome());
            stmt.setDouble(2, produto.getPreco());

            stmt.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Erro ao inserir produto: " + e.getMessage());
            return false;
        }
    }

    // ---------------------------------------------------------
    // MÉTODO 4 — LISTAR TODOS
    // ---------------------------------------------------------
    public List<Produto> listar () {
        List<Produto> lista = new ArrayList<>();
        String sql = "SELECT * FROM protudos";

        try (Connection conn = Conexao.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                lista.add(new Produto(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getDouble("preco")
                ));
            }

        } catch (Exception e) {
            System.out.println("Erro ao listar produtos: " + e.getMessage());
        }
        return lista;
    }

    // ---------------------------------------------------------
    // MÉTODO 5 — BUSCA POR ID
    // ---------------------------------------------------------
    public Produto buscarPorId(int id) {
        String sql = "SELECT * FROM produtos WHERE id = ?";
        try (Connection conn = Conexao.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Produto(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getDouble("preço")
                    );
                }
            }
        } catch (Exception e) {
            System.out.println("Erro ao buscar protudo: " + e.getMessage());
        }
        return null;
    }

    // ---------------------------------------------------------
    // MÉTODO 6 — ATUALIZAR PRODUTO
    // ---------------------------------------------------------
    public boolean atualizar(Produto produto) {
        String sql = "UPDATE produtos SET nome = ?, preco = ? WHERE id = ?;";
        try (Connection conn = Conexao.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, produto.getNome());
            stmt.setDouble(2, produto.getPreco());
            stmt.setInt(3, produto.getId());

            stmt.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Erro ao atualizar produto: " + e.getMessage());
            return false;
        }
    }

    // ---------------------------------------------------------
    // MÉTODO 7 — DELETAR PRODUTO
    // ---------------------------------------------------------
    public boolean deletar(int id) {
        String sql = "DELETE FROM produtos WHERE id = ?";

        try (Connection conn = Conexao.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Erro ao deletar produto: " + e.getMessage());
            return false;
        }
    }
}
