package Vue;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

/**
 * Classe VueGestionConflits : affiche les informations de conflit.
 * 
 * POURQUOI : Quand deux aéronefs sont trop proches, on affiche ici les noms
 * des deux vols en conflit. Ces mêmes infos sont envoyées à l'écran LCD physique.
 * Correspond au panneau encadré en pointillés ORANGE dans le sujet.
 * 
 * COMMENT : Deux labels "premier vol:" et "conflit proche:" sont mis à jour
 * par le contrôleur. Le style reproduit l'encadré orange du sujet.
 * 
 * @author BE15
 */
public class VueGestionConflits extends VBox {

	private Label lblPremierVol;
	private Label lblConflitProche;

	public VueGestionConflits() {
		// --- Style du panneau : bordure pointillée ORANGE ---
		this.setStyle(
			"-fx-border-color: orange; " +
			"-fx-border-style: dashed; " +
			"-fx-border-width: 2; " +
			"-fx-padding: 8;"
		);
		this.setSpacing(5);
		this.setAlignment(Pos.CENTER_LEFT);
		
		// --- Titre ---
		Label titre = new Label("Gestion des conflits :");
		titre.setStyle("-fx-font-weight: bold; -fx-font-size: 11px; -fx-text-fill: orange;");
		
		// --- Labels des vols en conflit ---
		lblPremierVol = new Label("premier vol:");
		lblPremierVol.setStyle("-fx-font-size: 11px;");
		
		lblConflitProche = new Label("conflit proche:");
		lblConflitProche.setStyle("-fx-font-size: 11px;");

		this.getChildren().addAll(titre, lblPremierVol, lblConflitProche);
	}
	
	/**
	 * Met à jour les noms des vols en conflit dans les labels.
	 * @param premierVol indicatif du premier vol (ou "" si aucun)
	 * @param conflitProche indicatif du vol le plus proche (ou "" si aucun)
	 */
	public void mettreAJourConflits(String premierVol, String conflitProche) {
		lblPremierVol.setText("premier vol:" + premierVol);
		lblConflitProche.setText("conflit proche:" + conflitProche);
	}

	// --- Getters ---
	public Label getLblPremierVol() { return lblPremierVol; }
	public Label getLblConflitProche() { return lblConflitProche; }
}
