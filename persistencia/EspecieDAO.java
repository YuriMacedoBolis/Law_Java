package persistencia;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import negocio.Especie;

public class EspecieDAO {
	private BancoDeDados objBanco = new BancoDeDados();
	private PreparedStatement objExecucao = null;
	private ResultSet objCursor = null;
	
	
	public ArrayList<Especie> getTodos() throws Exception{
		ArrayList<Especie> colecao = new ArrayList<Especie>();
		
		objBanco.conectar();
		
		objExecucao = objBanco.getObjConexao().prepareStatement("select * from tb_especie");
		objCursor = objExecucao.executeQuery();
		while (objCursor.next()) {
			colecao.add(new Especie(objCursor.getInt("id_especie"), objCursor.getString("descricao_especie")));
		}
		
		
		objBanco.desconectar();
		
		return colecao;
	}
}
