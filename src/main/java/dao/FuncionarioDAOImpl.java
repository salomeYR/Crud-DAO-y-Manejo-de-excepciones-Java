package dao;

import conexion.Conexion;
import model.Funcionario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAOImpl extends FuncionarioDAO {

    private List<Funcionario> lista;
   
    @Override
    public List<Funcionario>listar(){
        List<Funcionario>listar = new ArrayList<>();
        
        String sql="SELECT * FROM funcionarios";
        
        try (Connection con = Conexion.getConexion();
                PreparedStatement ps=con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                Funcionario f=new Funcionario();
                
                f.setIdFuncionario(rs.getInt("idFuncionario"));
                f.setNombre(rs.getString("nombres"));
                f.setDocumento(rs.getString("documento"));
                
                lista.add(f);
            }
        }catch (SQLException e){
            System.out.println("ERROR al listar: "+ e.getMessage());
        }
        return lista;
    }
    @Override
    public void insertar(Funcionario f){
        String sql="INSERT INTO funcionarios (nombres, docuemnto, id_cargo) VALUES (?,?,?,?)";
        try (Connection con=Conexion.getConexion();
                PreparedStatement ps=con.prepareStatement(sql)){
            
            ps.setString(1, f.getNombre());
            ps.setString(2, f.getDocumento());
            ps.setInt(3, f.getIdCargo());
            
            ps.executeUpdate();
        }catch (SQLException e){
            System.out.println("ERROR al insertar" + e.getMessage());
        }
    }
    @Override
    public void actualizar(Funcionario f){
        String sql="UPDATE funcionarios SET nombres=?, docuemnto=?, id_cargo=? WHERE id_funcionario=?";
        try (Connection con=Conexion.getConexion();
                PreparedStatement ps=con.prepareStatement(sql)){
            
            ps.setString(1, f.getNombre());
            ps.setString(2, f.getDocumento());
            ps.setInt(3, f.getIdCargo());
            ps.setInt(5, f.getIdFuncionario());
            
            ps.executeUpdate();
        }catch (SQLException e){
            System.out.println("ERROR al actualizar" + e.getMessage());
        }
    }
    @Override
    public void eliminar(int id){
        String sql="DELETE FROM funcionario WHERE id_funcionario=?";
        try (Connection con=Conexion.getConexion();
                PreparedStatement ps=con.prepareStatement(sql)){
            
            ps.setInt(1,id );

            ps.executeUpdate();
            
        }catch (SQLException e){
            System.out.println("ERROR al eliminar" + e.getMessage());
        }
    }


}

