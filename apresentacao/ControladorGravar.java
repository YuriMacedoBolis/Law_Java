package apresentacao;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultListModel;
import javax.swing.JComboBox;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import negocio.Especie;
import negocio.Parte;
import negocio.Processo;

public class ControladorGravar implements ActionListener {

	private JTextField txtNumero = null;
	private JComboBox<String> cboEspecie = null;
	private JTextField txtVara = null;
	private JList<String> lstPartes = null;
	
	
	public ControladorGravar(JTextField txtNumero, JComboBox<String> cboEspecie, JTextField txtVara,
			JList<String> lstPartes) {
		super();
		this.txtNumero = txtNumero;
		this.cboEspecie = cboEspecie;
		this.txtVara = txtVara;
		this.lstPartes = lstPartes;
	}


	public void actionPerformed(ActionEvent e) {
		try {
			Processo objProcesso = new Processo();
			objProcesso.setNumero(txtNumero.getText());
			objProcesso.setObjEspecie(Especie.getTodos().get(cboEspecie.getSelectedIndex()-1));
			objProcesso.setVara(txtVara.getText());
			
			for(int i=0;i<lstPartes.getModel().getSize(); i++) {
				String parte = ((DefaultListModel<String>) lstPartes.getModel()).get(i);
				
				objProcesso.getColecao().add(new Parte(0,parte.split(",")[0],
														parte.split(",")[1],
														parte.split(",")[2].equals("1")));
			}
			
			objProcesso.persistir();
			JOptionPane.showMessageDialog(null, "Gravação com sucesso");
			
			
		}
		catch(Exception erro) {
			JOptionPane.showMessageDialog(null, erro);
			
		}
	}

}
