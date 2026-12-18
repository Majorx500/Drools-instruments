package com.sample.instruments;

import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JToggleButton;

/**
 * Warstwa GUI: okna dialogowe Swinga wywoływane z akcji reguł (Instruments.drl).
 *
 * Nie ma tu żadnej wiedzy o instrumentach. Tytuł okna, treść pytania i opisy opcji przychodzą z reguł
 * jako parametry, a wybrane opcje wracają do reguł jako te same obiekty, które reguły przekazały.
 */
public class Gui {

    /** Pytanie jednokrotnego wyboru: radio buttony, domyślnie zaznaczona pierwsza opcja. */
    public static List<Object> askOne(String title, String question, List<String> labels, List<?> options) {
        List<JToggleButton> buttons = new ArrayList<>();
        ButtonGroup group = new ButtonGroup();
        for (String label : labels) {
            JRadioButton button = new JRadioButton(label);
            group.add(button);
            buttons.add(button);
        }
        buttons.get(0).setSelected(true);
        return ask(title, question, buttons, options);
    }

    /** Pytanie wielokrotnego wyboru: check boxy, można zaznaczyć dowolnie wiele opcji albo żadnej. */
    public static List<Object> askMany(String title, String question, List<String> labels, List<?> options) {
        List<JToggleButton> buttons = new ArrayList<>();
        for (String label : labels) {
            buttons.add(new JCheckBox(label));
        }
        return ask(title, question, buttons, options);
    }

    /** Okno z wnioskiem końcowym: podpis i pod nim wynik większą czcionką. */
    public static void showResult(String title, String caption, String result) {
        JLabel resultLabel = new JLabel(result);
        Font font = resultLabel.getFont();
        resultLabel.setFont(font.deriveFont(Font.BOLD, font.getSize2D() * 2));

        JPanel panel = new JPanel(new GridLayout(0, 1));
        panel.add(new JLabel(caption));
        panel.add(resultLabel);
        show(title, panel, JOptionPane.INFORMATION_MESSAGE);
    }

    /** Pokazuje pytanie z przyciskami wyboru i zwraca opcje odpowiadające zaznaczonym przyciskom. */
    private static List<Object> ask(String title, String question, List<JToggleButton> buttons, List<?> options) {
        JLabel questionLabel = new JLabel(question);
        questionLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));

        JPanel panel = new JPanel(new GridLayout(0, 1));
        panel.add(questionLabel);
        for (JToggleButton button : buttons) {
            panel.add(button);
        }
        show(title, panel, JOptionPane.QUESTION_MESSAGE);

        List<Object> chosen = new ArrayList<>();
        for (int i = 0; i < buttons.size(); i++) {
            if (buttons.get(i).isSelected()) {
                chosen.add(options.get(i));
            }
        }
        return chosen;
    }

    /** Okno modalne z jednym przyciskiem OK. Zamknięcie okna krzyżykiem kończy program. */
    private static void show(String title, JPanel content, int messageType) {
        JOptionPane pane = new JOptionPane(content, messageType);
        JDialog dialog = pane.createDialog(title);
        dialog.setAlwaysOnTop(true);
        dialog.setVisible(true);
        dialog.dispose();
        if (!Integer.valueOf(JOptionPane.OK_OPTION).equals(pane.getValue())) {
            System.exit(0);
        }
    }

}
