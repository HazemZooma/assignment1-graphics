import javax.media.opengl.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import assignment1.App_constants.Constants;
import assignment1.base_shapes.Circle;
import assignment1.project_shapes.*;
import assignment1.base_shapes.Rectangle;
import assignment1.Shape;

public class TheCountrySide implements GLEventListener {

    private final List<Shape> shapes = new ArrayList<>();

    @Override
    public void init(GLAutoDrawable drawable) {
        GL gl = drawable.getGL();
        gl.glClearColor(Constants.LIGHT_BLUE[0], Constants.LIGHT_BLUE[1], Constants.LIGHT_BLUE[2], 1.0f);
        gl.glMatrixMode(GL.GL_PROJECTION);
        gl.glLoadIdentity();
        gl.glOrtho(-250, 250, -150, 150, -1, 1);

        Sun sun = new Sun.Builder()
                .atPosition(200, 100)
                .radius(35)
                .rayLength(10)
                .rayThickness(2)
                .rayCount(12)
                .sunColor(Constants.YELLOW)
                .rayColor(Constants.YELLOW)
                .build();

        Cloud cloud1 = new Cloud(-100, 100, 10, Constants.WHITE);
        Cloud cloud2 = new Cloud(90, 100, 20, Constants.WHITE);

        Tree tree1 = new Tree(-15, -20, 20, 50, 50, false);
        Tree tree2 = new Tree(215, -30, 20, 40, 40, true , 215 , -10);
        Tree tree3 = new Tree(150, -20, 20, 50, 40, false , 150 , -10);

        Rectangle grassBackground = new Rectangle(
                0, -120, Constants.DARK_GREEN, 510, 140
        );

        Rectangle grassForeground = new Rectangle(
                0, -150, Constants.LIGHT_GREEN, 510, 60
        );

        Rectangle road = new Rectangle(
                0, -100, 510, 40,
                Constants.TAN_GREY, 0, 0
        );

        Circle grass1 = new Circle(-135, -50, 10, Constants.LIGHT_GREEN);
        Circle grass2 = new Circle(-15, -70, 10, Constants.LIGHT_GREEN);
        Circle grass3 = new Circle(0, -66, 14, Constants.LIGHT_GREEN);
        Circle grass4 = new Circle(120, -60, 10, Constants.LIGHT_GREEN);
//

        Fence fence = new Fence.Builder()
                .setStartX(-240)
                .setCenterY(-70)
                .setPicketWidth(7)
                .setPicketHeight(30)
                .setNumPickets(8)
                .setSpacing(9)
                .setColor(Constants.FENCE_BROWN)
                .build();

        House house1 = new House.Builder(-190, -37, 85, 60, Constants.ORANGE_BROWN)
                .door(20, 30, Constants.DARK_BROWN)
                .window(20, 20, Constants.LIGHT_BLUE)
                .roof(40, Constants.DARK_BROWN)
                .doorPosition(House.DoorPosition.LEFT)
                .build();

        Shape semiCircle = new Circle(0 , 100 , 10 , Constants.DARK_BROWN , Math.toRadians(180) , Math.toRadians(360) );
        shapes.add(semiCircle);

        House house2 = new House.Builder(-75, -30, 85, 60, Constants.ORANGE_BROWN)
                .door(20, 30, Constants.DARK_BLUE_GREY)
                .window(25, 25, Constants.LIGHT_BLUE)
                .roof( 50, Constants.DARK_BROWN)
                .doorPosition(House.DoorPosition.LEFT)
                .build();

        House house3 = new House.Builder(75, -30, 85, 60, Constants.LIGHT_TAN)
                .door(20, 30, Constants.DARK_BLUE_GREY)
                .window(25, 25, Constants.LIGHT_BLUE)
                .roof( 50, Constants.DARK_BLUE_GREY)
                .doorPosition(House.DoorPosition.LEFT)
                .build();


        Villager villager1 = new Villager.Builder()
                .atPosition(-60, -50)
                .skinColor(Constants.SKIN_TONE)
                .bodyColor(Constants.BLUE)
                .headRadius(8)
                .bodySize(8, 15)
                .limbSize(2, 8)
                .handSize(10, 3)
                .limbSlope(-2, 2)
                .build();

        Villager villager2 = new Villager.Builder()
                .atPosition(40, -50)
                .skinColor(Constants.SKIN_TONE)
                .bodyColor(Constants.RED)
                .headRadius(11)
                .bodySize(14, 18)
                .limbSize(3, 8)
                .handSize(10, 4)
                .limbSlope(-5, 5)
                .build();

        shapes.addAll(Arrays.asList(
                sun, cloud1, cloud2,
                grassBackground, grassForeground, road,
                grass1,
                house1, house2,house3,
                tree1, tree2, tree3,
                grass2, grass3, grass4,
                fence, villager1, villager2
        ));
    }

    @Override
    public void display(GLAutoDrawable drawable) {
        GL gl = drawable.getGL();
        gl.glClear(GL.GL_COLOR_BUFFER_BIT);
        for (Shape shape : shapes) {
            shape.draw(gl);
        }
    }

    @Override
    public void reshape(GLAutoDrawable glAutoDrawable, int i, int i1, int i2, int i3) {
    }

    @Override
    public void displayChanged(GLAutoDrawable glAutoDrawable, boolean b, boolean b1) {
    }
}