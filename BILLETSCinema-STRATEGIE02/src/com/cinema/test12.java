package com.cinema;
import com.cinema.ControleurPrincipal;
import com.cinema.ControleurUtilisateur;
// -----------------------------------
// =========classe de test (temporaire)============
//------------------------------------
public class test12 {
    public static void main(String[] args) {
        System.out.println("🧪 TEST DES MEMBRES 1 & 2 🧪");
        System.out.println("============================\n");

        // Test Membre 1
        System.out.println("🎬 TEST MEMBRE 1 (CINÉMA)");
        ControleurPrincipal cineCtrl = new ControleurPrincipal();
        cineCtrl.tester();

        System.out.println("\n\n👤 TEST MEMBRE 2 (UTILISATEURS)");
        ControleurUtilisateur userCtrl = new ControleurUtilisateur();
        userCtrl.tester();

        System.out.println("\n✅ TESTS COMPLÉTÉS AVEC SUCCÈS !");
    }
}
