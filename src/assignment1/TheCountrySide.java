package assignment1;

import assignment1.ProjectShapes.*;
import core.App_constants.Colors;
import core.SceneGroup;
import core.base_shapes.Circle;
import core.base_shapes.Rectangle;
import core.base_shapes.Triangle;

import com.jogamp.opengl.GL2;
import com.jogamp.opengl.GLAutoDrawable;
import com.jogamp.opengl.GLEventListener;

public class TheCountrySide implements GLEventListener {

    private SceneGroup sceneRoot;
    private float zoom = 1.0f;
    private boolean zoomIn = true;
    private long lastZoomTime = 0;
    private final long ZOOM_DURATION = 2000;
    private Triangle roof;
    private House house2;
    Circle ring;


    @Override
    public void init(GLAutoDrawable drawable) {
        GL2 gl = drawable.getGL().getGL2();
        gl.glClearColor(Colors.LIGHT_BLUE[0], Colors.LIGHT_BLUE[1], Colors.LIGHT_BLUE[2], 1.0f);
        gl.glMatrixMode(GL2.GL_PROJECTION);
        gl.glLoadIdentity();
        gl.glOrtho(-250, 250, -150, 150, -1, 1);
        sceneRoot = new SceneGroup();

        Rectangle r1 = Rectangle.createParallelogram(30 ,30 ,50, 50, 10, Colors.DARK_GREEN);

        Rectangle r2 = new Rectangle(-50 , 50 , 20, 30, Colors.RED);

//        sceneRoot.add(r1);
//        sceneRoot.add(r2);

        Sun sun = new Sun.Builder()
                .at(100,46)
                .radius(35)
                .rayLength(15)
                .rayWidth(4)
                .rayCount(10)
                .sunColor(Colors.YELLOW)
                .rayColor(Colors.YELLOW)
                .build();


        Cloud cloud1 = new Cloud(-100 , 100 ,10, Colors.WHITE);

        Cloud cloud2 = new Cloud(90 , 100 ,20, Colors.WHITE);

        Tree tree1 = new Tree.Builder()
                .at(20, -15)
                .stem(15, 60)
                .circleLeaves(15, Colors.DARK_GREEN)
                .build();

        Tree tree2 = new Tree.Builder()
                .at(87 , -25)
                .stem(15, 40)
                .triangleLeaves(40, 40, Colors.DARK_GREEN)
                .build();

        Tree tree3 = new Tree.Builder()
                .at(110,-25)
                .stem(30, 40)
                .circleLeaves(20, Colors.DARK_GREEN)
                .build();

        Tree tree4 = new Tree.Builder()
                .stem(10 , 20)
                .at(0 ,40 )
                .treeColor(Colors.YELLOW)
                .triangleLeaves(30 , 50 , Colors.RED)
                .build();
        sceneRoot.add(tree4);



        Rectangle grassBackground = new Rectangle(0,-120 , 510, 140, Colors.DARK_GREEN);

        Rectangle grassForeground = new Rectangle(0,-150 , 510, 60, Colors.LIGHT_GREEN);

        Rectangle road = new Rectangle(0,-100 , 510, 40, Colors.TAN_GREY);

        Circle grass1 = Circle.createCircle(-110, -50 , 10, Colors.LIGHT_GREEN);

        Circle grass2 = Circle.createCircle(-15 , -70 , 10, Colors.LIGHT_GREEN);

        Circle grass3 = Circle.createCircle(0, -66 , 14, Colors.LIGHT_GREEN);

        Circle grass4 = Circle.createCircle(150 , -60 , 10, Colors.LIGHT_GREEN);

        Fence fence = new Fence.Builder()
                .at(-170 , -70)
                .setPicketWidth(20)
                .setPicketHeight(30)
                .setNumPickets(3)
                .setSpacing(12)
                .setColor(Colors.FENCE_BROWN)
                .build();

        House house1 = new House.Builder(85, 60, Colors.ORANGE_BROWN)
                .at(-85 , -20)
                .door(20, 30, Colors.DARK_BROWN)
                .window(20, 20, Colors.LIGHT_BLUE)
                .roof(40, Colors.DARK_BROWN)
                .doorPosition(House.DoorPosition.LEFT)
                .build();

        Circle semiCircle = Circle.createArc(0, 100, 10, Math.toRadians(180), Math.toRadians(360), Colors.DARK_BROWN);

        house2 = new House.Builder(85, 60, Colors.ORANGE_BROWN)
                .at(-15, -15)
                .door(20, 30, Colors.DARK_BLUE_GREY)
                .window(25, 25, Colors.LIGHT_BLUE)
                .roof(50, Colors.DARK_BROWN)
                .doorPosition(House.DoorPosition.LEFT)
                .build();

        House house3 = new House.Builder(85, 60, Colors.LIGHT_TAN)
                .at(55, -20)
                .door(20, 30, Colors.DEEP_BLUE)
                .window(25, 25, Colors.LIGHT_BLUE)
                .roof(50, Colors.DARK_BLUE_GREY)
                .doorPosition(House.DoorPosition.LEFT)
                .build();

        Villager villager3 = new Villager.Builder()
                .at(0, 0).build();
        sceneRoot.add(villager3);

        Villager villager1 = new Villager.Builder()
                .at(-60 , -50)
                .skinColor(Colors.SKIN_TONE_LIGHT)
                .bodyColor(Colors.BLUE)
                .headRadius(8)
                .bodySize(8, 15)
                .limbSize(2, 8)
                .handSize(10, 3)
                .limbSlope(-5)
                .build();

        Villager villager2 = new Villager.Builder()
                .at(40 , -50)
                .skinColor(Colors.SKIN_TONE_LIGHT)
                .bodyColor(Colors.RED)
                .headRadius(11)
                .bodySize(14, 18)
                .limbSize(3, 8)
                .handSize(10, 4)
                .limbSlope(-5)
                .build();

        sceneRoot.addAll(
                sun, cloud1, cloud2,
                grassBackground, grassForeground, road,
                grass1,
                house1,
                house2,
                house3,
                tree1, tree2, tree3,
                grass2, grass3, grass4,
                fence, villager1, villager2
        );

        this.roof = house2.getRoof();

        lastZoomTime = System.currentTimeMillis();
        ring = Circle.createRing(0 , 0, 10 , 5 , Colors.BLACK);

        sceneRoot.add(ring);
//        sceneRoot.getChildren().removeIf(zooma -> zooma instanceof House);
    }

    @Override
    public void dispose(GLAutoDrawable drawable) {
    }

    @Override
    public void display(GLAutoDrawable drawable) {
        GL2 gl = drawable.getGL().getGL2();
        gl.glClear(GL2.GL_COLOR_BUFFER_BIT);


        ring.getTransformation().translateOnOrbit(0 , 0 , 120 , 50 , 4f);


        toggleZoom();
        sceneRoot.getTransformation().rotateAroundSelf(-1);
//        house2.getWindow().getTransformation().translateOnOrbit(0 ,0 , 50 ,150 , -5f);
//        house2.getDoorKnob().getTransformation().translateOnOrbit(0 ,0 , 50 ,150 , -5f);
//        house2.getTransformation().rotateAroundSelf(x);
//        sceneRoot.getTransformation().translateBy(5 , 5);

        sceneRoot.draw(gl);
    }

    @Override
    public void reshape(GLAutoDrawable drawable, int x, int y, int width, int height) {
    }

    private void toggleZoom(float zoomFactor, float zoomInLimit, float zoomOutLimit) {
        if (zoomIn) {
            zoom *= zoomFactor;
            if (zoom >= zoomOutLimit) {
                zoomIn = false;
            }
        } else {
            zoom /= zoomFactor;
            if (zoom <= zoomInLimit) {
                zoomIn = true;
            }
        }

        sceneRoot.getTransformation().setScale(zoom, zoom);
    }

    private void toggleZoom() {
        toggleZoom(1.03f, 0.3f, 3f);
    }
}