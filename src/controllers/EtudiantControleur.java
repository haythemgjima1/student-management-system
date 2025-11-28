package controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import dao.DAOEtudiant;
import models.Etudiant;
import views.AjoutEtudiant;
import views.ListEtudiants;
import views.ModifEtudiant;

public class EtudiantControleur implements ActionListener{
	static AjoutEtudiant fr1;
	static ModifEtudiant fr2;
	static ListEtudiants fr3;
	Etudiant vm;
	DAOEtudiant ed = new DAOEtudiant();
	public EtudiantControleur(JFrame  f)
	{
		if (f instanceof AjoutEtudiant)
			fr1 = (AjoutEtudiant)f;
		if (f instanceof ModifEtudiant)
			fr2 = (ModifEtudiant)f;
		if (f instanceof ListEtudiants)
			fr3 = (ListEtudiants)f;
	}
	
	
	@Override
	public void actionPerformed(ActionEvent arg0) {
		JButton b = (JButton)arg0.getSource();
		if (b.getText()=="Ajouter")
		{
			fr3.dispose();
			new AjoutEtudiant();
		}
		if (b.getText()=="Modifier")
		{  
			int row = fr3.table.getSelectedRow();
			if(row != -1) {
				String matricule = fr3.table.getValueAt(row, 0).toString();
				vm = ed.findByID(matricule);
				fr3.dispose();
				new ModifEtudiant(vm);
			} else {
				JOptionPane.showMessageDialog(null, "Veuillez sélectionner un étudiant à modifier");
			}
		}	
		if (b.getText()=="Enregistrer")
		{
			vm = fr1.getInfoEtudiant();
			if(ed.insert(vm)) {
				JOptionPane.showMessageDialog(null, "Étudiant ajouté avec succès");
				fr1.dispose();
				new ListEtudiants(ed.findAll());
			} else {
				JOptionPane.showMessageDialog(null, "Erreur lors de l'ajout de l'étudiant");
			}
		}
		if (b.getText()=="Valider")
		{
			if(ed.update(vm)) {
				JOptionPane.showMessageDialog(null, "Étudiant modifié avec succès");
				fr2.dispose();
				new ListEtudiants(ed.findAll());
			} else {
				JOptionPane.showMessageDialog(null, "Erreur lors de la modification de l'étudiant");
			}
		}
		if (b.getText()=="Supprimer")
		{
			int row = fr3.table.getSelectedRow();
			if(row != -1) {
				String matricule = fr3.table.getValueAt(row, 0).toString();
				vm = ed.findByID(matricule);
				if(ed.delete(vm)) {
					JOptionPane.showMessageDialog(null, "Étudiant supprimé avec succès");
					new ListEtudiants(ed.findAll());
				} else {
					JOptionPane.showMessageDialog(null, "Erreur lors de la suppression de l'étudiant");
				}
			} else {
				JOptionPane.showMessageDialog(null, "Veuillez sélectionner un étudiant à supprimer");
			}
		}
		
		
		}
	
		
}


