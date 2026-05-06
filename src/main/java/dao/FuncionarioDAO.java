
package dao;
import java.util.List;
import model.Funcionario;
import com.empresa;

public class FuncionarioDAO {
    List<Funcionario> listar();
    
    Funcionario buscarPorId(int id);
    
    void insertar(Funcionario f);
    void actualizar(Funcionario f);
    void eliminar(int id);
    
}
