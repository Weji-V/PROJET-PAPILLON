package fr.iutfbleau.papillon;

/**
 * La classe <code>Start</code> constitue le point d’entrée principal
 * de l’application <b>Papillon</b>.
 * <p>
 * Elle initialise la fenêtre principale et lance l’interface graphique
 * de l’application.
 * </p>
 *
 * @version 1.0
 * @author Seri-khane YOLOU, Aylane SEHL, Jenson VAL
 */
public class Start{
    
    /**
     * Méthode principale exécutée au démarrage du programme.
     * <p>
     * Crée une instance de la fenêtre principale (<code>Main</code>)
     * et l’affiche à l’écran.
     * </p>
     *
     * @param args les arguments passés en ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        Main f = new Main();
        f.setVisible(true);
    }
}