package negocio;

import persistencia.ParteDAO;

public class Parte {
	private int id_parte = 0;
	private String cpf_parte = "";
	private String nome = "";
	private boolean tipo = false;
	
	
	public Parte() {
		super();
	}
	
	public Parte(int id_parte, String cpf_parte, String nome, boolean tipo) {
		super();
		this.id_parte = id_parte;
		this.cpf_parte = cpf_parte;
		this.nome = nome;
		this.tipo = tipo;
	}
	
	public int getId_parte() {
		return id_parte;
	}
	public void setId_parte(int id_parte) {
		this.id_parte = id_parte;
	}
	public String getCpf_parte() {
		return cpf_parte;
	}
	public void setCpf_parte(String cpf_parte) {
		this.cpf_parte = cpf_parte;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public boolean isTipo() {
		return tipo;
	}
	public void setTipo(boolean tipo) {
		this.tipo = tipo;
	}
	
	//class methods
	
	public void persistir()throws Exception{
		new ParteDAO().persistir(this);
	}
	
	public int getUltimoId()throws Exception{
		return new ParteDAO().getUltimoId();
	}
}	
