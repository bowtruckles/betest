package Vue;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * Classe VueDistanceConflit : permet de régler la distance seuil de conflit.
 * 
 * POURQUOI : L'utilisateur peut changer la distance en dessous de laquelle
 * deux aéronefs sont considérés en conflit. Ce panneau est encadré en
 * pointillés ROSE/ROUGE comme dans le sujet ("Distance conflit:").
 * 
 * COMMENT : Un TextField permet de saisir la valeur. Le contrôleur lira
 * cette valeur et mettra à jour le ModeleCircuit.distanceConflit.
 * 
 * @author BE15
 */
public class VueDistanceConflit extends VBox {
	
	/** Champ de saisie de la distance souhaitée */
	private TextField champDistance;
	
	public VueDistanceConflit() {
		// --- Style : bordure pointillée ROSE/ROUGE ---
		this.setStyle(
			"-fx-border-color: #FF6B8A; " +
			"-fx-border-style: dashed; " +
			"-fx-border-width: 2; " +
			"-fx-padding: 8;"
		);
		this.setSpacing(5);
		this.setAlignment(Pos.CENTER);
		
		// --- Titre ---
		Label titre = new Label("Distance conflit:");
		titre.setStyle("-fx-font-weight: bold; -fx-font-size: 11px;");
		
		// --- Ligne avec label + champ de saisie ---
		Label lblDistance = new Label("distance souhaitée:");
		lblDistance.setStyle("-fx-font-size: 11px;");
		
		champDistance = new TextField("400.0");
		champDistance.setPrefWidth(80);
		champDistance.setStyle("-fx-font-size: 11px;");
		
		HBox ligneDistance = new HBox(8);
		ligneDistance.setAlignment(Pos.CENTER);
		ligneDistance.getChildren().addAll(lblDistance, champDistance);
		
		this.getChildren().addAll(titre, ligneDistance);
	}
	
	/**
	 * Retourne la distance saisie par l'utilisateur.
	 * @return la distance en double, ou 400.0 si la saisie est invalide
	 */
	public double getDistanceSouhaitee() {
		try {
			return Double.parseDouble(champDistance.getText().trim());
		} catch (NumberFormatException e) {
			return 400.0; // valeur par défaut si saisie invalide
		}
	}
	
	/**
	 * Met à jour l'affichage de la distance.
	 * @param distance la nouvelle valeur
	 */
	public void setDistanceAffichee(double distance) {
		champDistance.setText(String.valueOf(distance));
	}
	
	public TextField getChampDistance() { return champDistance; }
}
