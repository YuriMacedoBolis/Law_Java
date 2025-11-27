package negocio;

import java.util.ArrayList;

import persistencia.ProcessoDAO;
import persistencia.ProcessoParteDAO;

public class Processo {
	private int id_processo = 0;
	private String numero = "";
	private Especie objEspecie = null;
	private String vara = "";
	private ArrayList<Parte> colecao = new ArrayList<Parte>();
	
	public Processo() {
		super();
	}
	
	public Processo(int id_processo, String numero, Especie objEspecie, String vara, ArrayList<Parte> colecao) {
		super();
		this.id_processo = id_processo;
		this.numero = numero;
		this.objEspecie = objEspecie;
		this.vara = vara;
		this.colecao = colecao;
	}
	
	public int getId_processo() {
		return id_processo;
	}
	public void setId_processo(int id_processo) {
		this.id_processo = id_processo;
	}
	public String getNumero() {
		return numero;
	}
	public void setNumero(String numero) {
		this.numero = numero;
	}
	public Especie getObjEspecie() {
		return objEspecie;
	}
	public void setObjEspecie(Especie objEspecie) {
		this.objEspecie = objEspecie;
	}
	public String getVara() {
		return vara;
	}
	public void setVara(String vara) {
		this.vara = vara;
	}
	public ArrayList<Parte> getColecao() {
		return colecao;
	}
	public void setColecao(ArrayList<Parte> colecao) {
		this.colecao = colecao;
	}
	
	//class methods //
	public void persistir()throws Exception{
		new ProcessoDAO().persistir(this);
		this.setId_processo(this.getUltimoId());
		
		for(Parte objParte: colecao) {
			objParte.persistir();
			objParte.setId_parte(objParte.getUltimoId());
			
			new ProcessoParteDAO().persistir(this.getId_processo(), objParte.getId_parte());
		}
	}
	
	public int getUltimoId()throws Exception{
		return new ProcessoDAO().getUltimoId();
	}
	
}
