/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ex2.app;

import ex2.service.MachineService;
import ex2.service.EmployeService;
import ex2.entities.Machine;
import ex2.entities.Employe;
import java.util.List;

public class TestMachine {

    public static void main(String[] args) {
        MachineService mSvc = new MachineService();
        EmployeService eSvc = new EmployeService();

        try {
            Employe e = new Employe("abdel", "ceo");
            eSvc.createEmploye(e);

            Machine m = new Machine("meniy", "Usinage", e);
            mSvc.createMachine(m);

            System.out.println("Machine ID = " + m.getId());

            List<Machine> machines = mSvc.listMachines();

            machines.forEach(machine ->
                    System.out.println(machine.getId() + " - " +
                            machine.getNom() + " (" + machine.getType() + ") → Employé : " +
                            machine.getEmploye().getNom())
            );

            m.setNom("TourneuseX Pro");
            m.setType("Usinage avancé");
            mSvc.updateMachine(m);

            mSvc.deleteMachine(m);
            eSvc.deleteEmploye(e);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}

