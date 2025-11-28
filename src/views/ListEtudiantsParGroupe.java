package views;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import dao.DAOGroupe;
import dao.DAOEtudiant;
import models.Groupe;
import models.Etudiant;

public class ListEtudiantsParGroupe extends JFrame {
    public ListEtudiantsParGroupe() {
        super("Liste des étudiants par groupe");
        this.setSize(new Dimension(400, 500));
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        DAOGroupe daoGroupe = new DAOGroupe();
        DAOEtudiant daoEtudiant = new DAOEtudiant();
        ArrayList<Groupe> groupes = daoGroupe.findAll();

        for (Groupe groupe : groupes) {
            JLabel groupLabel = new JLabel("Groupe: " + groupe.getIdgrp());
            groupLabel.setFont(new Font("Arial", Font.BOLD, 14));
            mainPanel.add(groupLabel);

            ArrayList<Etudiant> etudiants = daoEtudiant.findByGroupe(groupe.getIdgrp());
            if (etudiants.isEmpty()) {
                JLabel noStudent = new JLabel("  (Aucun étudiant)");
                mainPanel.add(noStudent);
            } else {
                for (Etudiant etu : etudiants) {
                    JLabel etuLabel = new JLabel("    - " + etu.getMatricule());
                    mainPanel.add(etuLabel);
                }
            }
            mainPanel.add(Box.createVerticalStrut(10));
        }

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        this.add(scrollPane);
        this.setVisible(true);
    }
} 