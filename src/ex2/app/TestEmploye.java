/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ex2.app;

import ex2.service.EmployeService;
import ex2.entities.Employe;

public class TestEmploye {

    public static void main(String[] args) {
        EmployeService svc = new EmployeService();

        try {
            Employe e = new Employe("yassin", "Technicien");
            svc.createEmploye(e);

            System.out.println("Employé créé ID = " + e.getId());

            svc.listEmployes().forEach(emp ->
                    System.out.println(emp.getId() + " - " + emp.getNom() + " (" + emp.getPoste() + ")")
            );

            e.setPoste("Superviseur");
            svc.updateEmploye(e);

            svc.deleteEmploye(e);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
