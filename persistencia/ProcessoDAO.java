package persistencia;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import negocio.Processo;

public class ProcessoDAO {
	private BancoDeDados objBanco = new BancoDeDados();
	private PreparedStatement objExecucao = null;
	private ResultSet objCursor = null;
	
	//class methods//
	
	public void persistir(Processo objProcesso) throws Exception{
		objBanco.conectar();
		
		objExecucao = objBanco.getObjConexao().prepareStatement(
				"insert into tb_processo "+
				"(numero_processo , id_especie , vara_processo) " + 
				"values "+
				"(? , ? , ?)"
				);
		objExecucao.setString(1, objProcesso.getNumero());
		objExecucao.setInt(2, objProcesso.getObjEspecie().getId_especie());
		objExecucao.setString(3, objProcesso.getVara());
		
		objExecucao.executeUpdate();
		
		objBanco.desconectar();
	}
	
	public int getUltimoId()throws Exception{
		int ultimoId = 0;
		
		objBanco.conectar();
		
		objExecucao = objBanco.getObjConexao().prepareStatement(
				"select max(id_processo) from tb_processo"
				);
		objCursor = objExecucao.executeQuery();
		while(objCursor.next()) {
			ultimoId = objCursor.getInt(1);
		}
		
		objBanco.desconectar();
		return ultimoId;
	}
}
