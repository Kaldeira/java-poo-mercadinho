/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.entidade;

import br.com.controle.Cliente;
import java.sql.PreparedStatement;
import java.sql.CallableStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.ResultSet;

/**
 *
 * @author Italo Caldeira
 */
public class ManterCliente extends DAO {

    public void inserir(Cliente c) throws Exception {
        try {
            abrirBanco();
            String query = "INSERT INTO tb_clientes(idCliente, nomeCliente, sexoCliente, cpfCliente)" + "values(null, ?, ?, ?)";
            pst = (PreparedStatement) con.prepareStatement(query);
            pst.setString(1, c.getNome());
            pst.setString(2, c.getSexo());
            pst.setString(3, c.getCpf());
            pst.execute();
            fecharBanco();
        } catch (Exception e) {
            System.out.println("Erro " + e.getMessage());
        }
    }

    public void alterar(Cliente c) throws Exception {
        try {
            abrirBanco();
            String query = "UPDATE tb_clientes SET nomeCliente = ?, sexoCliente = ?, cpfCliente = ? WHERE idCliente = ?";
            pst = (PreparedStatement) con.prepareStatement(query);
            pst.setString(1, c.getNome());
            pst.setString(2, c.getSexo());
            pst.setString(3, c.getCpf());
            pst.setInt(4, c.getClienteID());
            pst.executeUpdate();
            fecharBanco();
        } catch (Exception e) {
            System.out.println("Erro " + e.getMessage());
        }
    }
    

    public ArrayList<Cliente> obterDados() throws Exception {
        ArrayList<Cliente> clientes = new ArrayList<Cliente>();

        try {
            abrirBanco();

            String query = "SELECT idCliente, nomeCliente, sexoCliente, cpfCliente FROM tb_clientes";
            pst = (PreparedStatement) con.prepareStatement(query);
            ResultSet tr = pst.executeQuery();
            Cliente c;
            while (tr.next()) {
                c = new Cliente();
                c.setClienteID(tr.getInt("idCliente"));
                c.setNome(tr.getString("nomeCliente"));
                c.setSexo(tr.getString("sexoCliente"));
                c.setCpf(tr.getString("cpfCliente"));
                clientes.add(c);
            }
            fecharBanco();
        } catch (Exception e) {
            System.out.println("Erro " + e.getMessage());
        }

        return clientes;
    }

    public ArrayList<Cliente> selecionarSexo(String variavel) throws Exception {
        ArrayList<Cliente> clientes = new ArrayList<Cliente>();

        try {
            abrirBanco();

            String query = "{call selecionar_sexo(?)}";

            cst = (CallableStatement) con.prepareCall(query);

            if (variavel.isEmpty()) {
                cst.setNull(1, 0);
            } else {
                cst.setString(1, variavel);
            }

            ResultSet tr = cst.executeQuery();
            Cliente c;
            while (tr.next()) {
                c = new Cliente();
                c.setClienteID(tr.getInt("idCliente"));
                c.setNome(tr.getString("nomeCliente"));
                c.setSexo(tr.getString("sexoCliente"));
                c.setCpf(tr.getString("cpfCliente"));
                clientes.add(c);
            }
            fecharBanco();
        } catch (Exception e) {
            System.out.println("Erro " + e.getMessage());
        }

        return clientes;
    }
    
    public boolean deletar(Cliente c) throws Exception {
         try {
            abrirBanco();
            String query = "DELETE FROM tb_clientes WHERE idCliente=?";
            pst = (PreparedStatement) con.prepareStatement(query);
            pst.setInt(1, c.getClienteID());
            pst.execute();
            fecharBanco();
            
            return true;
        } catch (Exception e) {
            System.out.println("Erro " + e.getMessage());
            
            return false;
        }
    }
}
