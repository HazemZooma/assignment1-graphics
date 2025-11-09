package assignment1.ProjectShapes;

import core.Shape;
import core.base_shapes.Circle;
import com.jogamp.opengl.GL2;

import java.util.ArrayList;
import java.util.List;


public class Cloud extends Shape {
    private final List<Circle> circles = new ArrayList<>();

    public Cloud(float posX, float posY, float baseRadius, float[] color) {
        super(posX, posY, color);

        Circle center = Circle.createCircle(0, 0, baseRadius, color);

        Circle left = Circle.createCircle(-baseRadius * 0.8f, 0, baseRadius * 0.9f, color);

        Circle right = Circle.createCircle(baseRadius * 0.8f, 0, baseRadius * 0.9f, color);


        Circle topLeft = Circle.createCircle(-baseRadius * 0.5f, baseRadius * 0.6f,baseRadius * 0.7f, color);

        Circle topRight = Circle.createCircle(baseRadius * 0.5f, baseRadius * 0.6f,baseRadius * 0.7f, color);

        circles.add(center);
        circles.add(left);
        circles.add(right);
        circles.add(topLeft);
        circles.add(topRight);
    }

    @Override
    protected void onDraw(GL2 gl) {
        for (Circle circle : circles) {
            circle.draw(gl);
        }
    }
}
