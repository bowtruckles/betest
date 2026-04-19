package Vue;

import javafx.geometry.Insets;
import javafx.scene.layout.VBox;

/**
 * Classe VueControles : panneau droit de l'IHM qui assemble toutes les sous-vues.
 * 
 * POURQUOI : Le côté droit de l'interface contient tous les contrôles et indicateurs.
 * Cette classe assemble les sous-panneaux dans l'ordre du sujet (de haut en bas) :
 *   1. Déplacement caméra (pointillés noirs)
 *   2. Distance conflit (pointillés roses)
 *   3. LEDs + Boutons poussoirs (pointillés cyan)
 *   4. Buzzer (pointillés rouge foncé) + Conflits (pointillés orange)
 * 
 * COMMENT : On utilise un ScrollPane au cas où la fenêtre serait trop petite
 * pour afficher tous les panneaux. Le spacing et padding reproduisent l'espacement
 * visible dans les captures du sujet.
 * 
 * @author BE15
 */
public class VueControles extends VBox {
	
	private VueDeplacementCamera vueCamera;
	private VueDistanceConflit vueDistance;
	private VueActionneurs vueActionneurs;
	private VueGestionConflits vueConflits;

	public VueControles() {
		this.setSpacing(8);
		this.setPadding(new Insets(5));
		this.setPrefWidth(350); // largeur du panneau droit
		
		// Instanciation de chaque sous-vue
		vueCamera = new VueDeplacementCamera();
		vueDistance = new VueDistanceConflit();
		vueActionneurs = new VueActionneurs();
		vueConflits = new VueGestionConflits();
		
		// --- Ligne du bas : Buzzer à gauche + Conflits à droite ---
		// COMMENT : Dans le sujet, le buzzer et les conflits sont côte à côte
		javafx.scene.layout.HBox ligneBas = new javafx.scene.layout.HBox(8);
		ligneBas.getChildren().addAll(
			vueActionneurs.getPanneauBuzzer(), 
			vueConflits
		);
		
		// Assemblage vertical
		this.getChildren().addAll(
			vueCamera,
			vueDistance,
			vueActionneurs,
			ligneBas
		);
	}
	
	// --- Getters pour le contrôleur ---
	
	public VueDeplacementCamera getVueCamera() { return vueCamera; }
	public VueDistanceConflit getVueDistance() { return vueDistance; }
	public VueActionneurs getVueActionneurs() { return vueActionneurs; }
	public VueGestionConflits getVueConflits() { return vueConflits; }
}
