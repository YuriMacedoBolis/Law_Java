package apresentacao;

import javax.swing.ButtonGroup;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

import negocio.Especie;

public class VisaoProcesso extends JFrame{
	private static final long serialVersionUID = 1L;
	
	private JLabel lblNumero = new JLabel("Numero do Processo:");
	private JTextField txtNumero = new JTextField();
	
	private JLabel lblEspecie = new JLabel("Espécie do Processo");
	private JComboBox<String> cboEspecie = new JComboBox<String>();
	
	private JLabel lblVara = new JLabel("Vara Processo:");
	private JTextField txtVara = new JTextField();
	
	private JLabel lblCpf = new JLabel("CPF da Parte:");
	private JTextField txtCpf = new JTextField();
	
	private JLabel lblNome = new JLabel("Nome da Parte:");
	private JTextField txtNome = new JTextField();
	
	private JLabel lblTipo = new JLabel("Tipo Da Parte:");
	private JRadioButton optAutor= new JRadioButton("Autor");
	private JRadioButton optReu= new JRadioButton("Réu");
	private ButtonGroup btgTipo = new ButtonGroup();
	
	private JList<String> lstPartes = new JList<String>();
	private DefaultListModel<String> dlmPartes = new DefaultListModel<String>();
	private JScrollPane jspPartes  = new JScrollPane(lstPartes);
	
	private JButton btnIncluir = new JButton("=>");
	private JButton btnExcluir = new JButton("<=");
	private JButton btnGravar = new JButton("Gravar");
	
	public static void main(String[] args) {
		new VisaoProcesso().setVisible(true);
	}
	
	public VisaoProcesso() {
		setTitle("Cadastro de Processos Judiciais");
		setSize(800,600);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(null);
		
		//buttons on screen//
		
		//number of process
		lblNumero.setBounds(10,10,200,20);
		add(lblNumero);
		txtNumero.setBounds(10,30,200,20);
		add(txtNumero);
		
		//config specie//
		lblEspecie.setBounds(10,60,200,20);
		add(lblEspecie);
		
		cboEspecie.setBounds(10,80,300,20);
		add(cboEspecie);
		cboEspecie.addItem("---SELECIONE A ESPÉCIE---");
		try {
			for(Especie objEspecie : Especie.getTodos()) {
				cboEspecie.addItem(objEspecie.getDescricao());
			}
			
			
		}catch(Exception erro) {
			JOptionPane.showMessageDialog(null, erro);
		}
		
		//config da vara//
		lblVara.setBounds(10,110,200,20);
		add(lblVara);
		txtVara.setBounds(10,130,500,20);
		add(txtVara);
		
		//config do cpf//
		lblCpf.setBounds(10,250,200,20);
		add(lblCpf);
		txtCpf.setBounds(10,270,100,20);
		add(txtCpf);
		
		//config do Nome//
		lblNome.setBounds(10,300,200,20);
		add(lblNome);
		txtNome.setBounds(10,320,300,20);
		add(txtNome);
		
		//condig autor-reu//
		lblTipo.setBounds(10,350,200,20);
		add(lblTipo);
		optAutor.setBounds(10,370,80,20);
		add(optAutor);
		optReu.setBounds(100,370,80,20);
		add(optReu);
		btgTipo.add(optAutor);
		btgTipo.add(optReu);
		optAutor.setSelected(true);
		
		
		//cofiguração da lista//
		jspPartes.setBounds(400,200,300,300);
		add(jspPartes);
		lstPartes.setModel(dlmPartes);
		
		//botoes//
		btnIncluir.setBounds(330,300,50,20);
		add(btnIncluir);
		btnIncluir.addActionListener(new ControladorIncluir(txtCpf , txtNome,optAutor,lstPartes));
		btnExcluir.setBounds(330,370,50,20);
		add(btnExcluir);
		btnExcluir.addActionListener(new ControladorExcluir(lstPartes));
		btnGravar.setBounds(330,510,100,30);
		add(btnGravar);
		btnGravar.addActionListener(new ControladorGravar(txtNumero,cboEspecie,txtVara,lstPartes));
		
		
	}
	
}
