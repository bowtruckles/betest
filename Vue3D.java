package Vue;

import Modele.Plot;
import java.util.ArrayList;
import javafx.scene.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.shape.CullFace;
import javafx.scene.shape.DrawMode;
import javafx.scene.shape.Sphere;
import javafx.scene.text.Text;
import javafx.scene.transform.Rotate;
import javafx.scene.transform.Translate;

/**
 * Classe Vue3D : sous-scene 3D qui affiche le circuit et les aeronefs.
 *
 * POURQUOI : JavaFX permet de creer une sous-scene 3D (SubScene) separee
 * de l'IHM principale (2D). On y place une camera perspective et des
 * objets 3D (sol, piste, plots, aeronefs).
 *
 * AXES JavaFX 3D (a retenir pour l'oral) :
 *   X positif = droite
 *   Y positif = BAS (axe Y inverse vs convention mathematique !)
 *   Z positif = vers l'observateur (sortant de l'ecran)
 *   => Pour monter la camera : Y NEGATIF
 *   => Pour reculer (zoom out) : Z NEGATIF
 *
 * CENTRE DU CIRCUIT (calcule depuis les coordonnees du sujet) :
 *   X : min=-600, max=1200  -> centre = 300
 *   Z : min=-1200, max=0    -> centre = -600
 *   => Camera centree sur X=300, Z=-600 pour voir tout le circuit
 *
 * POSITIONS CAMERA :
 *   Vue initiale : X=300, Y=-2000, Z=400,  Rotate(-60) -> vue 3/4
 *   Vue haute    : X=300, Y=-3500, Z=-600, Rotate(-90) -> top-down
 *   Vue basse    : X=300, Y=-200,  Z=-600, Rotate(-5)  -> laterale, piste en haut
 *
 * BONUS : methode getCameraXYZ() pour afficher les coordonnees dans l'IHM.
 *
 * @author BE15
 */
public class Vue3D extends SubScene {

    private Group root3D;
    private PerspectiveCamera camera;
    private Group groupePlots;
    private Group groupeAeronefs;

    // Suivi de la position courante de la camera (pour affichage X/Y/Z)
    // COMMENT : JavaFX accumule les Translate -> on traque la position manuellement.
    private double camX = 100;
    private double camY = -2500;
    private double camZ = 2500;

    // Callback pour notifier la vue quand la camera bouge (affichage X/Y/Z)
    private CameraListener cameraListener = null;

    /**
     * Interface pour notifier l'IHM des nouvelles coordonnees camera.
     * POURQUOI : Vue3D ne connait pas VueDeplacementCamera directement
     * (separation des classes). On utilise un listener pour communiquer.
     */
    public interface CameraListener {
        void onCameraDeplacee(double x, double y, double z);
    }

    public void setCameraListener(CameraListener listener) {
        this.cameraListener = listener;
    }

    public Vue3D(double largeur, double hauteur) {
        super(new Group(), largeur, hauteur, true, SceneAntialiasing.BALANCED);
        this.root3D = (Group) this.getRoot();

        // --- Sol vert ---
        Box sol = new Box(6000, 1, 6000);
        sol.setCullFace(CullFace.BACK);
        sol.setDrawMode(DrawMode.FILL);
        sol.setMaterial(new PhongMaterial(Color.DARKGREEN));
        root3D.getChildren().add(sol);

        // --- Piste grise ---
        // COMMENT : La piste va de (100,0,1000) a (1000,0,1000) (phase J nouvelle geo).
        // Centre de la piste en X = 550, Y=0 (au sol), Z=1000.
        // Largeur 900, epaisseur 2 (invisible de cote), profondeur 80 (visible).
        Box piste = new Box(900, 2, 80);
        piste.setCullFace(CullFace.BACK);
        piste.setMaterial(new PhongMaterial(Color.DARKGRAY));
        piste.setTranslateX(550);    // centre piste entre x=100 et x=1000
        piste.setTranslateY(0);      // au niveau du sol
        piste.setTranslateZ(1000);   // nouvelle position Z (etait 0 en v1)
        root3D.getChildren().add(piste);

        // --- Repere d'axes ---
        tracerRepere();

        // --- Groupes dynamiques ---
        groupePlots    = new Group();
        groupeAeronefs = new Group();
        root3D.getChildren().addAll(groupePlots, groupeAeronefs);

        // --- Eclairage ---
        PointLight pointLight = new PointLight(Color.WHITE);
        pointLight.setTranslateX(100);
        pointLight.setTranslateY(-2000);
        pointLight.setTranslateZ(400);
        root3D.getChildren().add(pointLight);

        AmbientLight ambient = new AmbientLight(Color.color(0.4, 0.4, 0.4));
        root3D.getChildren().add(ambient);

        // --- Camera : vue initiale 3/4 ---
        //
        // VALEURS CALCULEES depuis le centre du circuit :
        //   Centre X = 300, Centre Z = -600
        //   Y = -2000 : hauteur raisonnable pour voir le circuit en entier
        //   Z = 400   : en avant du circuit (Z>0 = vers l'observateur)
        //   Rotate(-60) : inclinaison 3/4, on voit le circuit et un peu de sol
        //
        // POURQUOI ces valeurs et pas les anciennes :
        //   Ancienne vue : Translate(300, -600, 200) + Rotate(-80)
        //   -> trop proche (Y=-600 trop bas) et angle trop raide (-80 = presque top-down)
        //   -> la piste etait minuscule et le circuit presque invisible
        //
        this.camera = new PerspectiveCamera(true);
        this.camera.setFarClip(20000);
        this.camera.setNearClip(1);
        this.camera.getTransforms().addAll(
            new Translate(camX, camY, camZ),
            new Rotate(-55, 0, 0, 0, Rotate.X_AXIS)
        );
        this.setCamera(camera);
        this.setFill(Color.LIGHTBLUE);
    }

    private void tracerRepere() {
        Sphere zero = new Sphere(12);
        zero.setMaterial(new PhongMaterial(Color.RED));
        root3D.getChildren().add(zero);

        Box axeX = new Box(600, 4, 4);
        axeX.setMaterial(new PhongMaterial(Color.BLUE));
        axeX.setTranslateX(300);
        root3D.getChildren().add(axeX);

        Box axeY = new Box(4, 600, 4);
        axeY.setMaterial(new PhongMaterial(Color.RED));
        axeY.setTranslateY(-300);
        root3D.getChildren().add(axeY);

        Box axeZ = new Box(4, 4, 600);
        axeZ.setMaterial(new PhongMaterial(Color.GREEN));
        axeZ.setTranslateZ(300);
        root3D.getChildren().add(axeZ);
    }

    public void afficherPlots(ArrayList<Plot> plots) {
        groupePlots.getChildren().clear();
        PhongMaterial matPlot = new PhongMaterial(Color.RED);
        for (int i = 0; i < plots.size(); i++) {
            Plot p = plots.get(i);
            Sphere s = new Sphere(8);
            s.setMaterial(matPlot);
            s.setTranslateX(p.getX());
            s.setTranslateY(-p.getY());
            s.setTranslateZ(p.getZ());
            groupePlots.getChildren().add(s);
        }
    }

    public Group creerAeronef3D(String indicatif, String nomType) {
        Group g = new Group();

        Sphere corps = new Sphere(15);
        corps.setMaterial(new PhongMaterial(Color.ORANGE));

        Text label = new Text("<" + indicatif + "\n" + nomType + ">");
        label.setFill(Color.WHITE);
        label.setTranslateY(-25);
        label.setStyle("-fx-font-size: 10px; -fx-font-weight: bold;");

        g.getChildren().addAll(corps, label);
        groupeAeronefs.getChildren().add(g);
        g.setUserData(indicatif);
        return g;
    }

    public void viderAeronefs() {
        groupeAeronefs.getChildren().clear();
    }

    // ==================== CAMERA ====================

    /**
     * Vue haute : top-down, circuit entier visible, piste en haut au centre.
     *
     * POURQUOI ces valeurs :
     *   X = 300  : centre horizontal du circuit (-600 a 1200)
     *   Y = -3500: hauteur suffisante pour voir les 1800u de large et 1200u de profond
     *   Z = -600 : centre Z du circuit (-1200 a 0)
     *   Rotate(-90) : vue exactement de dessus (camera regarde vers le bas)
     *
     * La piste (Z=0, X=0..1000) est donc en haut de la vue (Z min du circuit).
     */
    public void setVueHaute() {
        // Centre circuit nouvelle geo : X=100, Z=400
        camX = 100;
        camY = -4000;   // hauteur suffisante pour voir tout le circuit (largeur 2600)
        camZ = 400;     // centre Z du circuit
        camera.getTransforms().clear();
        camera.getTransforms().addAll(
            new Translate(camX, camY, camZ),
            new Rotate(-90, 0, 0, 0, Rotate.X_AXIS)
        );
        notifierCameraDeplacee();
    }

    /**
     * Vue basse : vue laterale depuis le sol, piste visible au centre-haut.
     *
     * POURQUOI ces valeurs :
     *   X = 300  : centre horizontal
     *   Y = -200 : tres pres du sol (camera au niveau des avions)
     *   Z = -600 : centre Z du circuit (on regarde depuis l'interieur vers la piste)
     *   Rotate(-5) : tres legere inclinaison, vue presque horizontale
     *
     * AVANT (bugue) : Z=6000 -> camera derriere le circuit = on voyait le dos du sol
     */
    public void setVueBasse() {
        // Vue laterale : on recule en Z+ pour voir le circuit de cote
        camX = 100;     // centre X
        camY = -500;    // au niveau des avions en vol
        camZ = 2500;    // en arriere du circuit (circuit va jusqu'a Z=1000)
        camera.getTransforms().clear();
        camera.getTransforms().addAll(
            new Translate(camX, camY, camZ),
            new Rotate(-10, 0, 0, 0, Rotate.X_AXIS)
        );
        notifierCameraDeplacee();
    }

    /**
     * Deplace la camera et met a jour le suivi X/Y/Z.
     *
     * POURQUOI on traque camX/Y/Z :
     *   JavaFX accumule les transformations dans une liste.
     *   Il n'y a pas de getter simple "donne moi la position actuelle".
     *   On tient donc a jour nos propres variables de suivi.
     *
     * @param dx deplacement X (gauche/droite)
     * @param dy deplacement Y (haut/bas - Y negatif = monter)
     * @param dz deplacement Z (avant/arriere)
     */
    public void deplacerCamera(double dx, double dy, double dz) {
        camX += dx;
        camY += dy;
        camZ += dz;
        camera.getTransforms().add(new Translate(dx, dy, dz));
        notifierCameraDeplacee();
    }

    /**
     * Retourne la position courante de la camera sous forme de tableau.
     * BONUS : utilise par VueDeplacementCamera pour afficher X/Y/Z.
     * @return [x, y, z] position camera
     */
    public double[] getCameraXYZ() {
        return new double[]{camX, camY, camZ};
    }

    /**
     * Notifie le listener (VueDeplacementCamera) des nouvelles coordonnees.
     * COMMENT : appele apres chaque deplacement ou changement de vue.
     */
    private void notifierCameraDeplacee() {
        if (cameraListener != null) {
            cameraListener.onCameraDeplacee(camX, camY, camZ);
        }
    }

    public PerspectiveCamera getCameraPerspective() { return camera; }
    public Group getGroupeAeronefs()                { return groupeAeronefs; }
}
