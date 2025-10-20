package assignment1.base_shapes;

import assignment1.Shape;

import javax.media.opengl.GL;

public class Rectangle extends Shape {
    private int width;
    private int height;
    private int sloppingX;
    private int sloppingY;

    public Rectangle() {}

    public Rectangle(int centerX, int centerY, int width, int height, float[] color,
                     int sloppingX, int sloppingY) {
        super(centerX, centerY, color);
        this.width = width;
        this.height = height;
        this.sloppingX = sloppingX;
        this.sloppingY = sloppingY;
    }

    public Rectangle(int centerX, int centerY, float[] color, int width, int height) {
        super(centerX, centerY, color);
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw(GL gl) {
        gl.glBegin(GL.GL_POLYGON);
        applyColor(gl);

        gl.glVertex2d(getCenterX() - width / 2.0, getCenterY() - height / 2.0);
        gl.glVertex2d(getCenterX() + width / 2.0, getCenterY() - height / 2.0);


        gl.glVertex2d(getCenterX() + width / 2.0 + sloppingX, getCenterY() + height / 2.0 + sloppingY);
        gl.glVertex2d(getCenterX() - width / 2.0 + sloppingX, getCenterY() + height / 2.0 + sloppingY);

        gl.glEnd();
    }
}
