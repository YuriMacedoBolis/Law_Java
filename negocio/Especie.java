package negocio;

import java.util.ArrayList;

import persistencia.EspecieDAO;

public class Especie {
	public int id_especie = 0;
	private String descricao = "";
	
	
	public Especie() {
		super();
	}
	
	public Especie(int id_especie, String descricao) {
		super();
		this.id_especie = id_especie;
		this.descricao = descricao;
	}
	public int getId_especie() {
		return id_especie;
	}
	public void setId_especie(int id_especie) {
		this.id_especie = id_especie;
	}
	public String getDescricao() {
		return descricao;
	}
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	
	//class methods//
	
	public static ArrayList<Especie> getTodos()throws Exception{
		return new EspecieDAO().getTodos();
	}
	
}
