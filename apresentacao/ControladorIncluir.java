package apresentacao;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultListModel;
import javax.swing.JList;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

public class ControladorIncluir implements ActionListener {

	private JTextField txtCpf = null;
	private JTextField txtNome = null;
	private JRadioButton optAutor = null;
	private JList<String> lstPartes = null;
	
	public ControladorIncluir(JTextField txtCpf, JTextField txtNome, JRadioButton optAutor, JList<String> lstPartes) {
		super();
		this.txtCpf = txtCpf;
		this.txtNome = txtNome;
		this.optAutor = optAutor;
		this.lstPartes = lstPartes;
	}

	public void actionPerformed(ActionEvent e) {
		((DefaultListModel<String>) lstPartes.getModel()).addElement
		(txtCpf.getText() + ","+
		txtNome.getText() + ","+
		(optAutor.isSelected()?1:0));

	}

}
