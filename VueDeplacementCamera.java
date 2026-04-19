package Vue;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * Classe VueDeplacementCamera : panneau de controle de la camera 3D.
 *
 * BONUS : Affiche les coordonnees X/Y/Z de la camera en temps reel.
 *
 * POURQUOI afficher X/Y/Z :
 *   Permet de savoir exactement ou est la camera et de la repositionner
 *   facilement si elle est perdue. Utile en demo/soutenance.
 *
 * COMMENT :
 *   Un Label lblCoordonnees est mis a jour par ControleCamera
 *   apres chaque deplacement, via la methode setCoordonnees(x, y, z).
 *
 * @author BE15
 */
public class VueDeplacementCamera extends HBox {

    private Button btnHaut, btnBas, btnGauche, btnDroite;
    private Button btnZoomIn, btnZoomOut;
    private CheckBox checkVueHaute, checkVueBasse;

    // BONUS : label affichant les coordonnees X/Y/Z de la camera
    private Label lblCoordonnees;

    public VueDeplacementCamera() {
        this.setStyle(
            "-fx-border-color: black; " +
            "-fx-border-style: dashed; " +
            "-fx-border-width: 2; " +
            "-fx-padding: 10;"
        );
        this.setSpacing(15);
        this.setAlignment(Pos.CENTER_LEFT);

        // --- Croix directionnelle ---
        GridPane grille = new GridPane();
        grille.setHgap(3);
        grille.setVgap(3);
        grille.setAlignment(Pos.CENTER);

        btnZoomIn  = new Button("↗");
        btnHaut    = new Button("↑");
        btnGauche  = new Button("←");
        btnDroite  = new Button("→");
        btnBas     = new Button("↓");
        btnZoomOut = new Button("↙");

        String sb = "-fx-min-width: 30; -fx-min-height: 30; -fx-font-size: 14px;";
        btnZoomIn.setStyle(sb);  btnHaut.setStyle(sb);
        btnGauche.setStyle(sb);  btnDroite.setStyle(sb);
        btnBas.setStyle(sb);     btnZoomOut.setStyle(sb);

        grille.add(btnZoomIn, 0, 0);
        grille.add(btnHaut,   1, 0);
        grille.add(btnGauche, 0, 1);
        grille.add(btnDroite, 2, 1);
        grille.add(btnZoomOut,0, 2);
        grille.add(btnBas,    1, 2);

        // --- Checkboxes vue haute / vue basse ---
        checkVueHaute = new CheckBox("vue haute");
        checkVueBasse = new CheckBox("vue basse");
        checkVueHaute.setSelected(true);

        // --- BONUS : Label coordonnees X/Y/Z ---
        // COMMENT : mis a jour a chaque deplacement camera via setCoordonnees().
        // Valeurs initiales = position de depart de la camera dans Vue3D.
        lblCoordonnees = new Label("X:100  Y:-2500  Z:2500");
        lblCoordonnees.setStyle(
            "-fx-font-size: 10px; " +
            "-fx-font-family: monospace; " +
            "-fx-text-fill: #333333;"
        );

        Label titreCoord = new Label("Position caméra :");
        titreCoord.setStyle("-fx-font-size: 10px; -fx-text-fill: grey;");

        VBox boiteCoord = new VBox(2, titreCoord, lblCoordonnees);

        // --- Assemblage ---
        VBox boiteVues = new VBox(5);
        Label titre = new Label("Déplacement de la caméra :");
        titre.setStyle("-fx-font-weight: bold; -fx-font-size: 11px;");
        boiteVues.getChildren().addAll(titre, checkVueHaute, checkVueBasse, boiteCoord);

        this.getChildren().addAll(grille, boiteVues);
    }

    /**
     * Met a jour l'affichage des coordonnees X/Y/Z de la camera.
     *
     * POURQUOI : Appele depuis ControleCamera apres chaque deplacement.
     * Permet de voir en temps reel ou est la camera -> facilite le
     * repositionnement pendant la demo.
     *
     * @param x coordonnee X de la camera
     * @param y coordonnee Y de la camera (negatif = en hauteur)
     * @param z coordonnee Z de la camera
     */
    public void setCoordonnees(double x, double y, double z) {
        lblCoordonnees.setText(
            String.format("X:%.0f  Y:%.0f  Z:%.0f", x, y, z)
        );
    }

    // --- Getters ---
    public Button   getBtnHaut()        { return btnHaut; }
    public Button   getBtnBas()         { return btnBas; }
    public Button   getBtnGauche()      { return btnGauche; }
    public Button   getBtnDroite()      { return btnDroite; }
    public Button   getBtnZoomIn()      { return btnZoomIn; }
    public Button   getBtnZoomOut()     { return btnZoomOut; }
    public CheckBox getCheckVueHaute()  { return checkVueHaute; }
    public CheckBox getCheckVueBasse()  { return checkVueBasse; }
    public Label    getLblCoordonnees() { return lblCoordonnees; }
}
