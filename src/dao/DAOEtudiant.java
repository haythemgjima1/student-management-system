package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import models.Etudiant;
import utilitaires.Utilitaire;

public class DAOEtudiant implements IDAO <Etudiant>{
	public DAOEtudiant() {
		Utilitaire.seConnecter("connectionPar.properties");
	}

	@Override
	public Etudiant findByID(Object id) {
		Etudiant e = null;
		try {
			String req = "SELECT * FROM etudiant WHERE matricule = ?";
			PreparedStatement ps = Utilitaire.getConnection().prepareStatement(req);
			ps.setString(1, (String)id);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				e = new Etudiant(
					rs.getString("matricule"),
					rs.getString("nom"),
					rs.getString("prenom"),
					rs.getString("idgrp")
				);
			}
		} catch (SQLException ex) {
			System.out.println("Error in findByID: " + ex.getMessage());
		}
		return e;
	}

	@Override
	public ArrayList<Etudiant> findAll() {
		ArrayList<Etudiant> list = new ArrayList<Etudiant>();
		try {
			String req = "SELECT * FROM etudiant";
			ResultSet rs = Utilitaire.OuvrirReq(req);
			while(rs.next()) {
				Etudiant e = new Etudiant(
					rs.getString("matricule"),
					rs.getString("nom"),
					rs.getString("prenom"),
					rs.getString("idgrp")
				);
				list.add(e);
			}
		} catch (SQLException ex) {
			System.out.println("Error in findAll: " + ex.getMessage());
		}
		return list;
	}

	public ArrayList<Etudiant> findByGroupe(String g) {
		ArrayList<Etudiant> list = new ArrayList<Etudiant>();
		try {
			String req = "SELECT * FROM etudiant WHERE idgrp = ?";
			PreparedStatement ps = Utilitaire.getConnection().prepareStatement(req);
			ps.setString(1, g);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				Etudiant e = new Etudiant(
					rs.getString("matricule"),
					rs.getString("nom"),
					rs.getString("prenom"),
					rs.getString("idgrp")
				);
				list.add(e);
			}
		} catch (SQLException ex) {
			System.out.println("Error in findByGroupe: " + ex.getMessage());
		}
		return list;
	}

	@Override
	public boolean update(Etudiant o) {
		try {
			String req = "UPDATE etudiant SET nom=?, prenom=?, idgrp=? WHERE matricule=?";
			PreparedStatement ps = Utilitaire.getConnection().prepareStatement(req);
			ps.setString(1, o.getNom());
			ps.setString(2, o.getPrenom());
			ps.setString(3, o.getIdgrp());
			ps.setString(4, o.getMatricule());
			return ps.executeUpdate() > 0;
		} catch (SQLException ex) {
			System.out.println("Error in update: " + ex.getMessage());
			return false;
		}
	}

	@Override
	public boolean delete(Etudiant o) {
		try {
			String req = "DELETE FROM etudiant WHERE matricule=?";
			PreparedStatement ps = Utilitaire.getConnection().prepareStatement(req);
			ps.setString(1, o.getMatricule());
			return ps.executeUpdate() > 0;
		} catch (SQLException ex) {
			System.out.println("Error in delete: " + ex.getMessage());
			return false;
		}
	}

	@Override
	public boolean insert(Etudiant o) {
		try {
			String req = "INSERT INTO etudiant (matricule, nom, prenom, idgrp) VALUES (?,?,?,?)";
			PreparedStatement ps = Utilitaire.getConnection().prepareStatement(req);
			ps.setString(1, o.getMatricule());
			ps.setString(2, o.getNom());
			ps.setString(3, o.getPrenom());
			ps.setString(4, o.getIdgrp());
			return ps.executeUpdate() > 0;
		} catch (SQLException ex) {
			System.out.println("Error in insert: " + ex.getMessage());
			return false;
		}
	}
}
