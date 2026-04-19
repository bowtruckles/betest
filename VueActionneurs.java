package Vue;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

/**
 * Classe VueActionneurs : affiche l'etat des LEDs, boutons poussoirs et buzzer.
 *
 * POURQUOI : Cette vue reflete l'etat du materiel Pi4J dans l'IHM.
 * Composee de 3 sous-panneaux encadres :
 *   - "Etat des LEDs" : 3 cercles (rouge, jaune, vert)
 *   - "Etat des boutons poussoirs" : 4 cercles (N, S, O, E)
 *   - "Gestion du buzzer" : label texte [OFF]/[ON] selon l'etat
 *
 * CORRECTION BUG 5 : suppression du chargement d'image buzzer.
 * On utilisait une ImageView qui cherchait buzzer_off.png et buzzer_on.png
 * -> fichiers inexistants -> erreur dans la console Eclipse a chaque tick.
 * On remplace par un simple Label texte : plus d'erreur, plus de fichier externe.
 *
 * NOTE ENCODAGE : pas d'emojis ni de caracteres speciaux dans ce fichier
 * pour eviter les problemes d'encodage UTF-8 avec Eclipse.
 *
 * @author BE15 (corrige)
 */
public class VueActionneurs extends VBox {

    // --- LEDs ---
    private Circle ledRouge;
    private Circle ledJaune;
    private Circle ledVerte;

    // --- Boutons poussoirs ---
    private Circle btnNord;
    private Circle btnSud;
    private Circle btnOuest;
    private Circle btnEst;

    // CORRECTION BUG 5 : Label simple au lieu d'une ImageView
    // "[X] BUZZER OFF" = silence,  "[ON] BUZZER ON" = conflit detecte
    private Label labelBuzzer;

    private VBox panneauLeds;
    private VBox panneauBoutons;
    private VBox panneauBuzzer;

    public VueActionneurs() {
        this.setSpacing(8);

        // ========== PANNEAU LEDS (encadre cyan) ==========
        panneauLeds = new VBox(5);
        panneauLeds.setStyle(
            "-fx-border-color: cyan; " +
            "-fx-border-style: dashed; " +
            "-fx-border-width: 2; " +
            "-fx-padding: 8;"
        );
        panneauLeds.setAlignment(Pos.CENTER);

        Label titreLeds = new Label("Etat des LEDs :");
        titreLeds.setStyle("-fx-font-weight: bold; -fx-font-size: 11px; -fx-text-fill: cyan;");

        // Les 3 cercles : gris par defaut = LED eteinte
        ledRouge = creerCercleLed();
        ledJaune = creerCercleLed();
        ledVerte = creerCercleLed();

        HBox ligneLedsCircles = new HBox(15);
        ligneLedsCircles.setAlignment(Pos.CENTER);
        ligneLedsCircles.getChildren().addAll(ledRouge, ledJaune, ledVerte);

        Label lblRouge = new Label("ROUGE");
        lblRouge.setStyle("-fx-text-fill: red; -fx-font-size: 10px; -fx-font-weight: bold;");
        Label lblJaune = new Label("JAUNE");
        lblJaune.setStyle("-fx-text-fill: #DAA520; -fx-font-size: 10px; -fx-font-weight: bold;");
        Label lblVert = new Label("VERT");
        lblVert.setStyle("-fx-text-fill: green; -fx-font-size: 10px; -fx-font-weight: bold;");

        HBox ligneLedsLabels = new HBox(10);
        ligneLedsLabels.setAlignment(Pos.CENTER);
        ligneLedsLabels.getChildren().addAll(lblRouge, lblJaune, lblVert);

        panneauLeds.getChildren().addAll(titreLeds, ligneLedsCircles, ligneLedsLabels);

        // ========== PANNEAU BOUTONS POUSSOIRS (encadre cyan) ==========
        panneauBoutons = new VBox(5);
        panneauBoutons.setStyle(
            "-fx-border-color: cyan; " +
            "-fx-border-style: dashed; " +
            "-fx-border-width: 2; " +
            "-fx-padding: 8;"
        );
        panneauBoutons.setAlignment(Pos.CENTER);

        Label titreBoutons = new Label("Etat des boutons poussoirs :");
        titreBoutons.setStyle("-fx-font-weight: bold; -fx-font-size: 11px; -fx-text-fill: cyan;");

        btnNord  = creerCercleLed();
        btnSud   = creerCercleLed();
        btnOuest = creerCercleLed();
        btnEst   = creerCercleLed();

        HBox ligneBoutonsCircles = new HBox(12);
        ligneBoutonsCircles.setAlignment(Pos.CENTER);
        ligneBoutonsCircles.getChildren().addAll(btnNord, btnSud, btnOuest, btnEst);

        Label lblNord  = new Label("NORD");
        lblNord.setStyle("-fx-text-fill: red; -fx-font-size: 10px; -fx-font-weight: bold;");
        Label lblSud   = new Label("SUD");
        lblSud.setStyle("-fx-text-fill: cyan; -fx-font-size: 10px; -fx-font-weight: bold;");
        Label lblOuest = new Label("OUEST");
        lblOuest.setStyle("-fx-text-fill: cyan; -fx-font-size: 10px; -fx-font-weight: bold;");
        Label lblEst   = new Label("EST");
        lblEst.setStyle("-fx-text-fill: cyan; -fx-font-size: 10px; -fx-font-weight: bold;");

        HBox ligneBoutonsLabels = new HBox(8);
        ligneBoutonsLabels.setAlignment(Pos.CENTER);
        ligneBoutonsLabels.getChildren().addAll(lblNord, lblSud, lblOuest, lblEst);

        panneauBoutons.getChildren().addAll(titreBoutons, ligneBoutonsCircles, ligneBoutonsLabels);

        // ========== PANNEAU BUZZER (encadre rouge fonce) ==========
        panneauBuzzer = new VBox(5);
        panneauBuzzer.setStyle(
            "-fx-border-color: darkred; " +
            "-fx-border-style: dashed; " +
            "-fx-border-width: 2; " +
            "-fx-padding: 8;"
        );
        panneauBuzzer.setAlignment(Pos.CENTER_LEFT);

        Label titreBuzzer = new Label("Gestion du buzzer :");
        titreBuzzer.setStyle("-fx-font-weight: bold; -fx-font-size: 11px; -fx-text-fill: darkred;");

        // CORRECTION BUG 5 :
        // AVANT : ImageView + chargement image -> erreur "fichier introuvable"
        // APRES : Label texte simple, zero fichier externe, zero erreur
        //
        // "[X] BUZZER OFF" = pas de conflit (silence)
        // "[ON] BUZZER ON" = conflit detecte (alarme active)
        // La couleur change aussi : gris = silence, rouge = alarme
        labelBuzzer = new Label("[X] BUZZER OFF");
        labelBuzzer.setStyle(
            "-fx-font-size: 14px; " +
            "-fx-font-weight: bold; " +
            "-fx-text-fill: grey;"
        );

        panneauBuzzer.getChildren().addAll(titreBuzzer, labelBuzzer);

        // ========== ASSEMBLAGE : LEDs et Boutons cote a cote ==========
        HBox ligneLedsEtBoutons = new HBox(8);
        ligneLedsEtBoutons.getChildren().addAll(panneauLeds, panneauBoutons);

        this.getChildren().add(ligneLedsEtBoutons);
    }

    /**
     * Cree un cercle gris (LED ou bouton eteint) de rayon 15.
     * @return le cercle cree
     */
    private Circle creerCercleLed() {
        Circle c = new Circle(15, Color.GREY);
        c.setStroke(Color.DARKGREY);
        c.setStrokeWidth(1);
        return c;
    }

    // ========== METHODES DE MISE A JOUR (appelees par le controleur) ==========

    public void setLedRouge(boolean allumee) {
        ledRouge.setFill(allumee ? Color.RED : Color.GREY);
    }

    public void setLedJaune(boolean allumee) {
        ledJaune.setFill(allumee ? Color.GOLD : Color.GREY);
    }

    public void setLedVerte(boolean allumee) {
        ledVerte.setFill(allumee ? Color.LIMEGREEN : Color.GREY);
    }

    public void setBtnNord(boolean appuye) {
        btnNord.setFill(appuye ? Color.RED : Color.GREY);
    }

    public void setBtnSud(boolean appuye) {
        btnSud.setFill(appuye ? Color.CYAN : Color.GREY);
    }

    public void setBtnOuest(boolean appuye) {
        btnOuest.setFill(appuye ? Color.CYAN : Color.GREY);
    }

    public void setBtnEst(boolean appuye) {
        btnEst.setFill(appuye ? Color.CYAN : Color.GREY);
    }

    /**
     * Change le texte du buzzer selon l'etat.
     *
     * CORRECTION BUG 5 : label texte au lieu d'une image.
     * COMMENT :
     *   actif=true  -> "[ON] BUZZER ON"  en rouge  = conflit detecte
     *   actif=false -> "[X] BUZZER OFF"  en gris   = silence
     *
     * @param actif true = buzzer sonne (conflit), false = silence
     */
    public void setBuzzerActif(boolean actif) {
        if (actif) {
            // Conflit detecte : texte rouge pour alerter
            labelBuzzer.setText("[ON] BUZZER ON");
            labelBuzzer.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: red;");
        } else {
            // Pas de conflit : texte gris = etat normal
            labelBuzzer.setText("[X] BUZZER OFF");
            labelBuzzer.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: grey;");
        }
    }

    // --- Getters ---
    public VBox getPanneauBuzzer() { return panneauBuzzer; }
}
