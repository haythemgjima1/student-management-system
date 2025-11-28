package views;

import java.awt.Dimension;
import java.util.List;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import controllers.EtudiantControleur;
import dao.DAOEtudiant;
import models.Etudiant;

public class ListEtudiants extends JFrame {
	public JTable table;
	JScrollPane pt;
	JPanel p1, p2, p3, p;
	JButton btnAdd, btnModify, btnRemove, btnGroupe, btnFilter;
	JTextField txtMatricule, txtNom, txtPrenom, txtGroupe;
	String col[] = { "Matricule", "Nom",  "Prénom", "Groupe"};
    String cont[][] ;
    DefaultTableModel modeltable;
    Etudiant v = new Etudiant();
    List<Etudiant> originalList;
    
	public ListEtudiants(List<Etudiant> list)
	{   super ("Liste des étudiants");
        originalList = new ArrayList<>(list);
        cont = Remplir(list);
        modeltable = new DefaultTableModel(cont, col);
        table = new JTable (modeltable);
        pt= new JScrollPane(table);
        pt.setPreferredSize(new Dimension (600, 300));
        
        
        p3 = new JPanel();
        p3.setLayout(new BoxLayout(p3, BoxLayout.Y_AXIS));
        JPanel filterInputs = new JPanel();
        filterInputs.setLayout(new BoxLayout(filterInputs, BoxLayout.X_AXIS));
        
        txtMatricule = new JTextField(5);
        txtNom = new JTextField(5);
        txtPrenom = new JTextField(5);
        txtGroupe = new JTextField(5);
        
        
        Dimension smallField = new Dimension(60, 22);
        java.awt.Font smallFont = new java.awt.Font("SansSerif", java.awt.Font.PLAIN, 12);
        txtMatricule.setPreferredSize(smallField);
        txtNom.setPreferredSize(smallField);
        txtPrenom.setPreferredSize(smallField);
        txtGroupe.setPreferredSize(smallField);
        txtMatricule.setMaximumSize(smallField);
        txtNom.setMaximumSize(smallField);
        txtPrenom.setMaximumSize(smallField);
        txtGroupe.setMaximumSize(smallField);
        txtMatricule.setFont(smallFont);
        txtNom.setFont(smallFont);
        txtPrenom.setFont(smallFont);
        txtGroupe.setFont(smallFont);
        
        filterInputs.add(new JLabel("Matricule:"));
        filterInputs.add(Box.createHorizontalStrut(2));
        filterInputs.add(txtMatricule);
        filterInputs.add(Box.createHorizontalStrut(10));
        filterInputs.add(new JLabel("Nom:"));
        filterInputs.add(Box.createHorizontalStrut(2));
        filterInputs.add(txtNom);
        filterInputs.add(Box.createHorizontalStrut(10));
        filterInputs.add(new JLabel("Prénom:"));
        filterInputs.add(Box.createHorizontalStrut(2));
        filterInputs.add(txtPrenom);
        filterInputs.add(Box.createHorizontalStrut(10));
        filterInputs.add(new JLabel("Groupe:"));
        filterInputs.add(Box.createHorizontalStrut(2));
        filterInputs.add(txtGroupe);
        filterInputs.add(Box.createHorizontalStrut(10));
        
        btnFilter = new JButton("Filtrer");
        filterInputs.add(btnFilter);
        
        p3.add(filterInputs);
        
        p1= new JPanel();     
        p1.add(pt);
        p2 = new JPanel();
        btnAdd= new JButton ("Ajouter");
        btnModify= new JButton ("Modifier");
        btnRemove= new JButton ("Supprimer");
        btnGroupe = new JButton("Etudiants par groupe");
        p2.add(btnAdd); p2.add(btnModify); p2.add(btnRemove); p2.add(btnGroupe);
        p= new JPanel();      
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.add(p3);
        p.add(p1); 
        p.add(p2);
        
        this.setSize(new Dimension(800,600));
        this.setVisible(trufe);
        getContentPane().add(p);
        
        btnAdd.addActionListener(new EtudiantControleur(this));
        btnModify.addActionListener(new EtudiantControleur(this));   
        btnRemove.addActionListener(new EtudiantControleur(this));
        btnFilter.addActionListener(e -> applyFilter());
        btnGroupe.addActionListener(e -> {

            new ListEtudiantsParGroupe();
        });
	}
	
	private void applyFilter() {
        String matricule = txtMatricule.getText().trim().toLowerCase();
        String nom = txtNom.getText().trim().toLowerCase();
        String prenom = txtPrenom.getText().trim().toLowerCase();
        String groupe = txtGroupe.getText().trim().toLowerCase();
        
        List<Etudiant> filteredList = new ArrayList<>();
        
        for (Etudiant etudiant : originalList) {
            boolean matches = true;
            
            if (!matricule.isEmpty() && !etudiant.getMatricule().toLowerCase().contains(matricule)) {
                matches = false;
            }
            if (!nom.isEmpty() && !etudiant.getNom().toLowerCase().contains(nom)) {
                matches = false;
            }
            if (!prenom.isEmpty() && !etudiant.getPrenom().toLowerCase().contains(prenom)) {
                matches = false;
            }
            if (!groupe.isEmpty() && !etudiant.getIdgrp().toLowerCase().contains(groupe)) {
                matches = false;
            }
            
            if (matches) {
                filteredList.add(etudiant);
            }
        }
        

        modeltable.setRowCount(0);
        
        String[][] filteredData = Remplir(filteredList);
        for (String[] row : filteredData) {
            modeltable.addRow(row);
        }
    }
	
	public  String [][] Remplir ( List <Etudiant> c)
	{
		String [][] t = new String [c.size()][4];
		for(int i = 0; i < c.size(); i++) {
			Etudiant e = c.get(i);
			t[i][0] = e.getMatricule();
			t[i][1] = e.getNom();
			t[i][2] = e.getPrenom();
			t[i][3] = e.getIdgrp();
		}
		return t;
	}
	

	public String getMatriculeSelectionne()
	{   
        String s = (String)table.getValueAt(table.getSelectedRow(), 0);
       
		return s;
	}
	public Etudiant getEtudiantSelectionne()
	{   int indice = table.getSelectedRow();
		Etudiant e= new Etudiant();
		if (indice==-1)
			return null;
		else
		{
			e.setMatricule((String)table.getValueAt(indice, 0));
			e.setNom((String)table.getValueAt(indice, 1));
			e.setPrenom((String)table.getValueAt(indice, 2));
			e.setIdgrp((String)table.getValueAt(indice, 3));
			return e;
		}
		
	}
	
	public void update(Etudiant v, String mode) {
	    if(mode.equals("add")) {
	        String[] row = {v.getMatricule(), v.getNom(), v.getPrenom(), v.getIdgrp()};
	        modeltable.addRow(row);
	    } else if(mode.equals("update")) {
	        int row = table.getSelectedRow();
	        if(row != -1) {
	            modeltable.setValueAt(v.getMatricule(), row, 0);
	            modeltable.setValueAt(v.getNom(), row, 1);
	            modeltable.setValueAt(v.getPrenom(), row, 2);
	            modeltable.setValueAt(v.getIdgrp(), row, 3);
	        }
	    } else if(mode.equals("delete")) {
	        int row = table.getSelectedRow();
	        if(row != -1) {
	            modeltable.removeRow(row);
	        }
	    }
	}
	public static void main(String[] args) {
		DAOEtudiant l = new DAOEtudiant();
		new ListEtudiants(l.findAll());
		
	}

}
