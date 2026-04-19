package Vue;

import Modele.ModeleTemps;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.util.StringConverter;

/**
 * Classe VueGlobale : barre superieure avec boutons play/pause/reset
 * et slider de navigation sur une journee de 24h.
 *
 * ECHELLE DU SLIDER :
 *   - Min : 0 secondes  = 00:00:00
 *   - Max : 86400 secondes = 24:00:00 (fin de journee)
 *   - MajorTickUnit : 3600 -> une graduation toutes les heures
 *   - MinorTickCount : 3  -> sous-graduations toutes les 15 minutes
 *   - LabelFormatter : affiche "HH:00" sur chaque graduation horaire
 *
 * POURQUOI CES VALEURS :
 *   Un aeroport fonctionne sur une journee complete.
 *   Les tempsDepart dans le fichier aeronefs.txt sont en secondes
 *   depuis minuit (ex: 3600 = 01:00, 36000 = 10:00).
 *   Le slider permet de naviguer librement dans cette journee.
 *
 * @author BE15
 */
public class VueGlobale extends VBox {

    private Button btnReset;
    private Button btnPlayPause;
    private Button btnParametres;
    private Label  labelTemps;
    private Slider sliderVitesse;

    public VueGlobale() {
        this.setSpacing(5);
        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(5, 10, 5, 10));

        // ===== Boutons =====
        btnReset      = new Button("[R]");
        btnPlayPause  = new Button("[>]");
        btnParametres = new Button("[P]");

        btnReset.setTooltip(new javafx.scene.control.Tooltip("Remettre la simulation a zero (00:00:00)"));
        btnPlayPause.setTooltip(new javafx.scene.control.Tooltip("Lancer / Mettre en pause"));
        btnParametres.setTooltip(new javafx.scene.control.Tooltip("Regler la vitesse de simulation"));

        String styleBtn = "-fx-font-size: 14px; -fx-font-weight: bold; " +
                          "-fx-min-width: 50; -fx-min-height: 35;";
        btnReset.setStyle(styleBtn);
        btnPlayPause.setStyle(styleBtn);
        btnParametres.setStyle(styleBtn);

        HBox ligneBoutons = new HBox(8);
        ligneBoutons.setAlignment(Pos.CENTER);
        ligneBoutons.getChildren().addAll(btnReset, btnPlayPause, btnParametres);

        // ===== Label temps HH:MM:SS =====
        // COMMENT : Format 24h pour une journee d'aeroport.
        // Exemple : "08:30:00" = 8h30 du matin.
        labelTemps = new Label("00:00:00");
        labelTemps.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        // ===== Slider 24h = 86400 secondes =====
        //
        // MajorTickUnit = 3600 -> une graduation par heure (24 graduations)
        // MinorTickCount = 3   -> 3 sous-graduations entre chaque heure
        //                      -> sous-graduation toutes les 15 minutes
        // BlockIncrement = 900 -> avance de 15 min par clic sur la piste
        //
        // POURQUOI ces graduations :
        //   Un utilisateur veut naviguer par heure (depart 08:00, 14:00...).
        //   Les sous-graduations a 15 min permettent une precision raisonnable.
        sliderVitesse = new Slider(0, ModeleTemps.MAX_SECONDES, 0);
        sliderVitesse.setShowTickLabels(true);
        sliderVitesse.setShowTickMarks(true);
        sliderVitesse.setMajorTickUnit(3600);    // 1 graduation par heure       // 1 graduation par heure
        sliderVitesse.setMinorTickCount(3);      // sous-grad. toutes les 15 min          // sous-grad. toutes les 15 min
        sliderVitesse.setBlockIncrement(900);    // clic = 15 minutes        // clic = 15 minutes
        sliderVitesse.setSnapToTicks(false);         // pas de snap -> deplacment fluide
        HBox.setHgrow(sliderVitesse, Priority.ALWAYS);
        sliderVitesse.setPrefWidth(700);

        // LabelFormatter : affiche "HH:00" sur les graduations horaires.
        // COMMENT : le slider stocke des secondes (0 a 86400).
        // On convertit en "HH:00" pour afficher l'heure.
        // Exemple : 28800 secondes -> "08:00" (8h du matin).
        // On n'affiche pas les minutes car les ticks sont exactement sur les heures.
        sliderVitesse.setLabelFormatter(new StringConverter<Double>() {
            @Override
            public String toString(Double valeurEnSecondes) {
                // COMMENT : affiche l'heure de la journee sur les graduations.
                // Ex : 28800s -> "08h" (8h du matin).
                // On n'affiche que les heures paires pour eviter la surcharge
                // visuelle (24 labels c'est trop sur un slider).
                int totalSec = valeurEnSecondes.intValue();
                int heures   = totalSec / 3600;
                if (heures % 2 == 0) {
                    return String.format("%02dh", heures);
                } else {
                    return "";
                }
            }
            @Override
            public Double fromString(String s) { return 0.0; }
        });

        Label lblInfo = new Label("Heure de la journee (0h -> 24h) :");
        lblInfo.setStyle("-fx-font-size: 11px; -fx-text-fill: grey;");

        HBox ligneSlider = new HBox(8);
        ligneSlider.setAlignment(Pos.CENTER_LEFT);
        ligneSlider.getChildren().addAll(lblInfo, sliderVitesse);

        this.getChildren().addAll(ligneBoutons, labelTemps, ligneSlider);
    }

    // --- Getters ---
    public Button getBtnReset()      { return btnReset; }
    public Button getBtnPlayPause()  { return btnPlayPause; }
    public Button getBtnParametres() { return btnParametres; }
    public Label  getLabelTemps()    { return labelTemps; }
    public Slider getSliderVitesse() { return sliderVitesse; }
}
