package persistencia;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import negocio.Parte;

public class ParteDAO {
	private BancoDeDados objBanco = new BancoDeDados();
	private PreparedStatement objExecucao = null;
	private ResultSet objCursor = null;
	
	//class methods//
	
	public void persistir(Parte objParte) throws Exception{
		objBanco.conectar();
		
		objExecucao = objBanco.getObjConexao().prepareStatement(
				"insert into tb_parte "+
				"(cpf_parte , nome_parte , tipo_parte) " + 
				"values "+
				"(? , ? , ?)"
				);
		objExecucao.setString(1, objParte.getCpf_parte());
		objExecucao.setString(2, objParte.getNome());
		objExecucao.setInt(3, (objParte.isTipo()?1:0));
		
		objExecucao.executeUpdate();
		
		objBanco.desconectar();
	}
	
	public int getUltimoId()throws Exception{
		int ultimoId = 0;
		
		objBanco.conectar();
		
		objExecucao = objBanco.getObjConexao().prepareStatement(
				"select max(id_parte) from tb_parte"
				);
		objCursor = objExecucao.executeQuery();
		while(objCursor.next()) {
			ultimoId = objCursor.getInt(1);
		}
		
		objBanco.desconectar();
		return ultimoId;
	}
}
