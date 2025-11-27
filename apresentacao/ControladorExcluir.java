package apresentacao;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultListModel;
import javax.swing.JList;

public class ControladorExcluir implements ActionListener {
	
	private JList<String> lstPartes = null;
	
	
	public ControladorExcluir(JList<String> lstPartes) {
		super();
		this.lstPartes = lstPartes;
	}


	public void actionPerformed(ActionEvent e) {
		if(lstPartes.getSelectedIndex() == -1) return;
			
		((DefaultListModel<String>)lstPartes.getModel()).remove(lstPartes.getSelectedIndex());
	}
}
