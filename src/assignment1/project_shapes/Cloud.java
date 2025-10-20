package assignment1.project_shapes;

import assignment1.Shape;
import assignment1.base_shapes.Circle;

import javax.media.opengl.GL;
import java.util.ArrayList;
import java.util.List;

public class Cloud extends Shape {
    private final List<Circle> circles = new ArrayList<>();


    public Cloud(int centerX, int centerY, int baseRadius, float[] color) {
        super(centerX, centerY, color);


        circles.add(new Circle(centerX, centerY, baseRadius, color));

        circles.add(new Circle(centerX - (int) (baseRadius * 0.8), centerY, (int) (baseRadius * 0.9), color));
        circles.add(new Circle(centerX + (int) (baseRadius * 0.8), centerY, (int) (baseRadius * 0.9), color));

        circles.add(new Circle(centerX - (int) (baseRadius * 0.5), centerY + (int) (baseRadius * 0.6), (int) (baseRadius * 0.7), color));
        circles.add(new Circle(centerX + (int) (baseRadius * 0.5), centerY + (int) (baseRadius * 0.6), (int) (baseRadius * 0.7), color));
    }

    @Override
    public void draw(GL gl) {
        for (Circle circle : circles) {
            circle.draw(gl);
        }
    }
}
