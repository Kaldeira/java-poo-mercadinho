/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.entidade;

import br.com.controle.Produtos;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.SQLException;

/**
 *
 * @author Italooooooo
 */
public class ManterProdutos extends DAO {

    public void inserir(Produtos p) throws Exception {
        try {
            abrirBanco();
            String query = "INSERT INTO tb_produtos(idProduto, nomeProduto, precoProduto, quantidadeProduto)" + "values(null, ?, ?, ?)";
            pst = (PreparedStatement) con.prepareStatement(query);
            pst.setString(1, p.getNome());
            pst.setDouble(2, p.getPreco());
            pst.setInt(3, p.getQuantidade());
            pst.execute();
            fecharBanco();
        } catch (Exception e) {
            System.out.println("Erro " + e.getMessage());
        }
    }

    public void alterar(Produtos p) throws Exception {
        try {
            abrirBanco();
            String query = "UPDATE tb_produtos SET nomeProduto = ?, precoProduto = ?, quantidadeProduto = ? WHERE idProduto = ?";
            pst = (PreparedStatement) con.prepareStatement(query);
            pst.setString(1, p.getNome());
            pst.setDouble(2, p.getPreco());
            pst.setInt(3, p.getQuantidade());
            pst.setInt(4, p.getIdProduto());
            pst.executeUpdate();
            fecharBanco();
        } catch (Exception e) {
            System.out.println("Erro " + e.getMessage());
        }
    }

    public ArrayList<Produtos> obterDados() throws Exception {
        ArrayList<Produtos> produto = new ArrayList<Produtos>();

        try {
            abrirBanco();

            String query = "SELECT idProduto, nomeProduto, precoProduto, quantidadeProduto FROM tb_produtos";
            pst = (PreparedStatement) con.prepareStatement(query);
            ResultSet tr = pst.executeQuery();
            Produtos p;
            while (tr.next()) {
                p = new Produtos();
                p.setIdProduto(tr.getInt("idProduto"));
                p.setNome(tr.getString("nomeProduto"));
                p.setPreco(tr.getDouble("precoProduto"));
                p.setQuantidade(tr.getInt("quantidadeProduto"));
                produto.add(p);
            }
            fecharBanco();
        } catch (Exception e) {
            System.out.println("Erro " + e.getMessage());
        }

        return produto;
    }

    public boolean deletar(Produtos c) throws Exception {
        try {
            abrirBanco();
            String query = "DELETE FROM tb_produtos WHERE idProduto=?";
            pst = (PreparedStatement) con.prepareStatement(query);
            pst.setInt(1, c.getIdProduto());
            pst.execute();
            fecharBanco();
            
            return true;
        } catch (Exception e) {
            System.out.println("Erro " + e.getMessage());
            
            return false;
        }
    }
}
