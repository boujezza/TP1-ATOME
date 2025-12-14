package net.thevpc.gaming.helloworld;

import net.thevpc.gaming.atom.annotations.AtomScene;
import net.thevpc.gaming.atom.annotations.AtomSceneEngine;
import net.thevpc.gaming.atom.annotations.Inject;
import net.thevpc.gaming.atom.annotations.OnSceneStarted;
import net.thevpc.gaming.atom.debug.AdjustViewController;
import net.thevpc.gaming.atom.engine.SceneEngine;
import net.thevpc.gaming.atom.engine.SpriteFilter;
import net.thevpc.gaming.atom.model.Orientation;
import net.thevpc.gaming.atom.model.Point;
import net.thevpc.gaming.atom.presentation.*;
import net.thevpc.gaming.atom.presentation.components.SLabel;
import net.thevpc.gaming.atom.presentation.layers.Layers;
import java.awt.*;
import net.thevpc.gaming.atom.presentation.components.SceneComponentState;
import net.thevpc.gaming.atom.presentation.components.TextStyle;
import net.thevpc.gaming.atom.presentation.Alignment;
import net.thevpc.gaming.atom.annotations.OnNextFrame;
import net.thevpc.gaming.atom.model.Sprite;
import net.thevpc.gaming.atom.presentation.SpriteDrawingContext;
import net.thevpc.gaming.atom.presentation.DefaultSpriteView;

/**
 * Created by vpc on 9/23/16.
 */
@AtomScene(
        id = "hello",
        title = "Hello World",
        tileWidth = 80,
        tileHeight = 80
)
@AtomSceneEngine(
        id = "hello",
        columns = 10,
        rows = 10,
        fps = 25
)
public class HelloWorldScene {

    @Inject
    private Scene scene;
    @Inject
    private SceneEngine sceneEngine;
    
    //#####3.2##############
    // 🔹 Font et Style personnalisés pour le label
    private static final Font verdana18P = new Font("Verdana", Font.PLAIN, 18);
    private static final TextStyle viesLabelStyle = new TextStyle("viesLabelStyle")
            .setFont(verdana18P)
            .setForeColor(Color.WHITE)
            .setAlignment(Alignment.LEFT);

    // 🔹 Label de vies
    private SLabel viesLabel;

    
    @OnSceneStarted
    private void init() {
        scene.addLayer(Layers.fillBoardGradient(
                Color.GRAY,
                Color.RED, Orientation.NORTH));
        scene.addLayer(Layers.debug());
        scene.addLayer(Layers.fillScreen(Color.BLUE));

        //3.1.2
        //scene.addLayer(Layers.fillBoard(Color.BLUE));
        //3.1.3
        // scene.addLayer(Layers.fillScreen(Color.ORANGE));
        //3.1.5
        scene.addLayer(Layers.fillScreenImage("/background.jpg"));
        scene.addController(new SpriteController(SpriteFilter.byName("Ball1")).setArrowKeysLayout());
        
        //////add Ball#####
        //scene.addController(new SpriteController(SpriteFilter.byName("Ball2")).setArrowKeysLayout());

        
        scene.addController(new AdjustViewController());
        scene.addComponent(
                new SLabel("Click CTRL-D to switch debug mode, use Arrows to move the ball")
                        .setLocation(Point.ratio(0.5f, 0.5f))
        );

        //#####3.2###
        // 🔹 Label dynamique pour les vies
        

        scene.setSpriteView(SpriteFilter.byKind("Ball"), new ImageSpriteView("/ball.png", 8, 4));
        

    //3.3.3######
        //scene.setSpriteView(SpriteFilter.byName("Ball2"), new DefaultSpriteView() {
        //    @Override
        //    public void draw(SpriteDrawingContext context) {
        //        Graphics2D g = context.getGraphics();
        //        Shape shape = context.getSpriteShape();
        //        g.setColor(Color.MAGENTA);
        //        g.fill(shape);
        //    }
        //});

        //###"3.3.4###
                // Affichage deuxième balle avec image animée personnalisée
        scene.setSpriteView(SpriteFilter.byName("Ball2"),
            new ImageSpriteView("/ball.png", 8, 4)
        );


// --- Label de vies ---
        viesLabel = new SLabel("Vies : 3");
        viesLabel.setTextStyle(SceneComponentState.DEFAULT, viesLabelStyle);
        viesLabel.setLocation(Point.ratio(0.1f, 0.05f)); // position relative
        scene.addComponent(viesLabel);
    }
            // 🔁 Méthode appelée à chaque frame (mise à jour dynamique)
    @OnNextFrame
    public void aChaqueTic() {
        // Exemple : mise à jour automatique du label
        Sprite ball = sceneEngine.findSpriteByName("Ball1");
        if (ball != null && viesLabel != null) {
            viesLabel.setText("Vies : " + ball.getLife());
        }
    }

}
