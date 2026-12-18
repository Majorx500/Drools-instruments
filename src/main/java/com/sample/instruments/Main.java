package com.sample.instruments;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

/**
 * Uruchamia system: tworzy sesję z bazy wiedzy (Instruments.drl) i odpala reguły.
 * Dalej wszystko dzieje się w regułach - to one zadają pytania i pokazują wynik przez klasę Gui.
 */
public class Main {

    public static void main(String[] args) {
        // Reguły otwierają okna dialogowe, więc wnioskowanie działa w wątku Swinga.
        SwingUtilities.invokeLater(Main::run);
    }

    private static void run() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // zostaje domyślny wygląd Swinga
        }

        // Domyślna sesja z META-INF/kmodule.xml.
        KieContainer kContainer = KieServices.Factory.get().getKieClasspathContainer();
        KieSession kSession = kContainer.newKieSession();
        try {
            kSession.fireAllRules();
        } finally {
            kSession.dispose();
        }
    }

}
