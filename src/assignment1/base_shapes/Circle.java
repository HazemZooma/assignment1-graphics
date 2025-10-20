package assignment1.base_shapes;

import assignment1.App_constants.Constants;
import assignment1.Shape;
import javax.media.opengl.GL;

public class Circle extends Shape {
    private int radius;
    private double startAngle;
    private double endAngle ;

    public Circle(){}

    public Circle(int centerX, int centerY, int radius, float[] color,
                  double startAngle, double endAngle) {
        super(centerX, centerY, color);
        this.radius = radius;
        this.startAngle = startAngle;
        this.endAngle = endAngle;
    }

    public Circle(int centerX, int centerY, int radius, float[] color) {
        this(centerX, centerY, radius, color, 0, Constants.THREE_SIXTY);
    }

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }
    @Override
    public void draw(GL gl) {

        gl.glBegin(GL.GL_POLYGON);
        applyColor(gl);
        for (double a =startAngle; a <=endAngle; a += Constants.ONE_DEGREE) {
            double x = getCenterX() + (radius * Math.cos(a));
            double y = getCenterY() + (radius * Math.sin(a));
            gl.glVertex2d(x, y);
        }

        gl.glEnd();
    }

}