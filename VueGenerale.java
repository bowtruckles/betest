package Vue;

import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

/**
 * Classe VueGenerale : vue principale qui assemble toute l'IHM.
 * 
 * POURQUOI : C'est le conteneur racine de l'application. Il organise l'interface
 * exactement comme dans le sujet :
 *   - TOP : MenuBar (File, Camera, Paramètres, Help) + VueGlobale (boutons + timer + slider)
 *   - CENTER : Vue3D (la scène 3D avec le circuit et les aéronefs)
 *   - RIGHT : VueControles (tous les panneaux de contrôle à droite)
 * 
 * COMMENT : On utilise un BorderPane qui est le layout classique pour ce type d'IHM.
 * Le MenuBar est créé ici avec les items du sujet. Les actions des menus seront
 * connectées dans le contrôleur (ControleMenu) à l'étape 4.
 * 
 * @author BE15
 */
public class VueGenerale extends BorderPane {
	
	/** La barre de menus (File, Camera, Paramètres, Help) */
	private MenuBar menuBar;
	
	/** La barre du haut (boutons icônes + timer + slider) */
	private VueGlobale vueGlobale;
	
	/** La scène 3D */
	private Vue3D vue3D;
	
	/** Le panneau de contrôles à droite */
	private VueControles vueControles;
	
	// --- Items du menu File (accessibles par le contrôleur) ---
	private MenuItem menuChargerCircuit;
	private MenuItem menuChargerTypesAeronefs;
	private MenuItem menuChargerAeronefs;

	public VueGenerale() {
		
		// ========== MENU BAR ==========
		// COMMENT : On crée les 4 menus du sujet (File, Camera, Paramètres, Help)
		menuBar = new MenuBar();
		
		// Menu File : chargement des fichiers de données
		Menu menuFile = new Menu("File");
		menuChargerCircuit = new MenuItem("Charger circuitAD");
		menuChargerTypesAeronefs = new MenuItem("Charger type aéronefs");
		menuChargerAeronefs = new MenuItem("Charger aéronefs");
		menuFile.getItems().addAll(menuChargerCircuit, menuChargerTypesAeronefs, menuChargerAeronefs);
		
		// Menu Camera : préréglages de vue
		Menu menuCamera = new Menu("Camera");
		MenuItem menuVueHaute = new MenuItem("Vue haute");
		MenuItem menuVueBasse = new MenuItem("Vue basse");
		MenuItem menuVueCircuit = new MenuItem("Vue circuit AD");
		menuCamera.getItems().addAll(menuVueHaute, menuVueBasse, menuVueCircuit);
		
		// Menu Paramètres
		Menu menuParametres = new Menu("Paramètres");
		MenuItem menuDistanceConflit = new MenuItem("Distance conflit...");
		menuParametres.getItems().add(menuDistanceConflit);
		
		// Menu Help
		Menu menuHelp = new Menu("Help");
		MenuItem menuAPropos = new MenuItem("A propos");
		menuHelp.getItems().add(menuAPropos);
		
		menuBar.getMenus().addAll(menuFile, menuCamera, menuParametres, menuHelp);
		
		// ========== INSTANCIATION DES SOUS-VUES ==========
		vueGlobale = new VueGlobale();
		vue3D = new Vue3D(700, 500); // taille initiale de la scène 3D
		vueControles = new VueControles();
		
		// ========== ASSEMBLAGE DANS LE BORDERPANE ==========
		// TOP : MenuBar + VueGlobale empilés verticalement
		VBox haut = new VBox();
		haut.getChildren().addAll(menuBar, vueGlobale);
		this.setTop(haut);
		
		// CENTER : la scène 3D
		this.setCenter(vue3D);
		
		// RIGHT : le panneau de contrôles
		this.setRight(vueControles);
	}

	// ========== GETTERS pour le contrôleur ==========
	
	public MenuBar getMenuBar() { return menuBar; }
	public VueGlobale getVueGlobale() { return vueGlobale; }
	public Vue3D getVue3D() { return vue3D; }
	public VueControles getVueControles() { return vueControles; }
	
	// Items menu File
	public MenuItem getMenuChargerCircuit() { return menuChargerCircuit; }
	public MenuItem getMenuChargerTypesAeronefs() { return menuChargerTypesAeronefs; }
	public MenuItem getMenuChargerAeronefs() { return menuChargerAeronefs; }
}
