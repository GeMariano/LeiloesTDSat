/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */

import java.sql.PreparedStatement;
import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;


public class ProdutosDAO {
    
    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();
    
    public void cadastrarProduto (ProdutosDTO produto){
        
        
        conn = new conectaDAO().connectDB();
        
     String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";
     
     try {
         
     
     prep = conn.prepareStatement(sql);
     prep.setString(1, produto.getNome());
     prep.setInt(2, produto.getValor());
     prep.setString(3, produto.getStatus());
     prep.executeUpdate();
     prep.close();
     conn.close();
     
     JOptionPane.showMessageDialog(null, "Produto cadastrado com sucesso!");
     
     } catch (java.sql.SQLException erro) {
    JOptionPane.showMessageDialog(null, "Erro ao cadastrar produto: " + erro.getMessage());
}
     
}    
    
    public ArrayList<ProdutosDTO> listarProdutos(){
    
        conn = new conectaDAO().connectDB();
        listagem.clear();
        
        String sql = "SELECT * FROM produtos";
        
        try {

           prep = conn.prepareStatement(sql);
           resultset = prep.executeQuery();
           
           while (resultset.next()) {

               ProdutosDTO objProdutosDTO = new ProdutosDTO();
               objProdutosDTO.setId(resultset.getInt("id"));
               objProdutosDTO.setNome(resultset.getString("nome"));
               objProdutosDTO.setValor(resultset.getInt("valor"));
               objProdutosDTO.setStatus(resultset.getString("status"));
               listagem.add(objProdutosDTO);
               
 }              
               resultset.close();
               prep.close();
               conn.close();

        } catch (java.sql.SQLException erro) {
        JOptionPane.showMessageDialog(null, "Erro ao listar produtos: " + erro.getMessage());
}
        
        return listagem;
    }
    
    public void venderProduto(int id) {

      conn = new conectaDAO().connectDB();  
      String sql = "UPDATE produtos SET status = 'Vendido' WHERE id = ? AND status <> 'Vendido'";
      
      try {
          
      
      prep = conn.prepareStatement(sql);
      prep.setInt(1, id);
      int linhasAfetadas = prep.executeUpdate();
      
      if (linhasAfetadas > 0) {
    JOptionPane.showMessageDialog(null, "Produto vendido com sucesso!");
} else {
    JOptionPane.showMessageDialog(null, "Produto ja vendido ou nao encontrado!");
}
      
      prep.close();     
      conn.close();
      
  }
      catch (java.sql.SQLException erro) {
    JOptionPane.showMessageDialog(null, "Erro ao vender produto: " + erro.getMessage());
}
}
    
 public ArrayList<ProdutosDTO> listarProdutosVendidos() {

     ArrayList<ProdutosDTO> listaVendas = new ArrayList<>();
     conn = new conectaDAO().connectDB();
     String sql = "SELECT * FROM produtos WHERE status = 'Vendido'";
     
     try {

         prep = conn.prepareStatement(sql);
         resultset = prep.executeQuery();
         while (resultset.next()) {

             ProdutosDTO produto = new ProdutosDTO();
             produto.setId(resultset.getInt("id"));
             produto.setNome(resultset.getString("nome"));
             produto.setValor(resultset.getInt("valor"));
             produto.setStatus(resultset.getString("status"));
             listaVendas.add(produto);
           
}
         resultset.close();
         prep.close();
         conn.close();
       
}
     catch (java.sql.SQLException erro) {
     JOptionPane.showMessageDialog(null, "Erro ao listar vendas: " + erro.getMessage());
       
} 
     return listaVendas;
        
}
 }

