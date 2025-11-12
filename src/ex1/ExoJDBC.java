/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ex1;

/**
 *
 * @author Destockafric
 */


import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ExoJDBC {
    public static void main(String[] args) throws SQLException {
        Connection cn = Connexion.getConnection();

        if (cn != null) {
            System.out.println("Connexion réussie !");
            try {
                Statement st = cn.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM produit");

                while (rs.next()) {
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Nom: " + rs.getString("nom"));
                    System.out.println("Prix: " + rs.getDouble("prix"));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Erreur de connexion !");
        }
    }
}
