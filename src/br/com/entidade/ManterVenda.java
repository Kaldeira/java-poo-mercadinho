/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.entidade;


import br.com.controle.Vendas;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.SQLException;
/**
 *
 * @author Italooooooo
 */
public class ManterVenda extends DAO {

    public ArrayList<Vendas> obterDados() throws Exception {
        ArrayList<Vendas> produto = new ArrayList<Vendas>();

        try {
            abrirBanco();

             String query = "SELECT p.nomeProduto, v.precoVenda, v.quantidadeVenda, c.nomeCliente, v.idVenda " +
                       "FROM tb_vendas v " +
                       "INNER JOIN tb_clientes c ON v.idCliente = c.idCliente " +
                       "INNER JOIN tb_produtos p ON v.idProduto = p.idProduto";
             
            pst = (PreparedStatement) con.prepareStatement(query);
            ResultSet tr = pst.executeQuery();
            Vendas p;
            while (tr.next()) {
                p = new Vendas();
                p.setIdVenda(tr.getInt("idVenda"));
                p.setNomeCliente(tr.getString("nomeCliente"));
                p.setNomeProduto(tr.getString("nomeProduto"));
                p.setPrecoProduto(tr.getDouble("precoVenda"));
                p.setQuantidadeVenda(tr.getInt("quantidadeVenda"));
                produto.add(p);
            }
            fecharBanco();
        } catch (Exception e) {
            System.out.println("Erro " + e.getMessage());
        }

        return produto;
    }
}
