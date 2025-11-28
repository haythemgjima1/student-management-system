package dao;
import java.sql.*;
import java.util.ArrayList;

import models.Groupe;
import utilitaires.Utilitaire;

public class DAOGroupe implements IDAO <Groupe>{
	public DAOGroupe() {
		Utilitaire.seConnecter("connectionPar.properties");
	}

	@Override
	public Groupe findByID(Object id) {
		Groupe g = null;
		try {
			String req = "SELECT * FROM groupe WHERE idgrp = ?";
			PreparedStatement ps = Utilitaire.getConnection().prepareStatement(req);
			ps.setString(1, (String)id);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				g = new Groupe(
					rs.getString("idgrp"),
					rs.getString("libgrp"),
					rs.getInt("niveau"),
					rs.getString("specialite")
				);
			}
		} catch (SQLException ex) {
			System.out.println("Error in findByID: " + ex.getMessage());
		}
		return g;
	}

	@Override
	public ArrayList<Groupe> findAll() {
		ArrayList<Groupe> list = new ArrayList<Groupe>();
		try {
			String req = "SELECT * FROM groupe";
			ResultSet rs = Utilitaire.OuvrirReq(req);
			while(rs.next()) {
				Groupe g = new Groupe(
					rs.getString("idgrp"),
					rs.getString("libgrp"),
					rs.getInt("niveau"),
					rs.getString("specialite")
				);
				list.add(g);
			}
		} catch (SQLException ex) {
			System.out.println("Error in findAll: " + ex.getMessage());
		}
		return list;
	}

	@Override
	public boolean update(Groupe o) {
		try {
			String req = "UPDATE groupe SET libgrp=?, niveau=?, specialite=? WHERE idgrp=?";
			PreparedStatement ps = Utilitaire.getConnection().prepareStatement(req);
			ps.setString(1, o.getLibGroupe());
			ps.setInt(2, o.getNiveau());
			ps.setString(3, o.getSpecialite());
			ps.setString(4, o.getIdgrp());
			return ps.executeUpdate() > 0;
		} catch (SQLException ex) {
			System.out.println("Error in update: " + ex.getMessage());
			return false;
		}
	}

	@Override
	public boolean delete(Groupe o) {
		try {
			String req = "DELETE FROM groupe WHERE idgrp=?";
			PreparedStatement ps = Utilitaire.getConnection().prepareStatement(req);
			ps.setString(1, o.getIdgrp());
			return ps.executeUpdate() > 0;
		} catch (SQLException ex) {
			System.out.println("Error in delete: " + ex.getMessage());
			return false;
		}
	}

	@Override
	public boolean insert(Groupe o) {
		try {
			String req = "INSERT INTO groupe (idgrp, libgrp, niveau, specialite) VALUES (?,?,?,?)";
			PreparedStatement ps = Utilitaire.getConnection().prepareStatement(req);
			ps.setString(1, o.getIdgrp());
			ps.setString(2, o.getLibGroupe());
			ps.setInt(3, o.getNiveau());
			ps.setString(4, o.getSpecialite());
			return ps.executeUpdate() > 0;
		} catch (SQLException ex) {
			System.out.println("Error in insert: " + ex.getMessage());
			return false;
		}
	}
}
