package persistencia;

import java.sql.PreparedStatement;



public class ProcessoParteDAO {
	private BancoDeDados objBanco = new BancoDeDados();
	private PreparedStatement objExecucao = null;
	
	//class methods//
	
	public void persistir(int id_processo , int id_parte) throws Exception{
		objBanco.conectar();
		
		objExecucao = objBanco.getObjConexao().prepareStatement(
				"insert into tb_processo_parte "+
				"(id_processo , id_parte) " + 
				"values "+
				"(?,?)"
				);
		objExecucao.setInt(1, id_processo);
		objExecucao.setInt(2, id_parte);
		
		objExecucao.executeUpdate();
		
		objBanco.desconectar();
	}
}
