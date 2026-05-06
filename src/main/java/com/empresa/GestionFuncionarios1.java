
package com.empresa;
import conexion.Conexion;
import java.sql.Connection;
import dao.FuncionarioDAO;
import dao.FuncionarioDAOImpl;
import model.Funcionario;

public class GestionFuncionarios1 {

    public static void main(String[] args) {
        
        Connection con = Conexion.getConexion();
        if (con != null){
            System.out.println("TODO OK");
        }else{
            System.out.println("ERROR");
        }
        
        FuncionarioDAO dao = new FuncionarioDAOImpl();

        // INSERTAR
        Funcionario f = new Funcionario();
    
        
    }
    
}
