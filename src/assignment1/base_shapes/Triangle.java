package assignment1.base_shapes;

import assignment1.Shape;

import javax.media.opengl.GL;

public class Triangle extends Shape {
    private int base;
    private int height;

    public Triangle() {}

    public Triangle(int centerX, int centerY, int base, int height, float[] color) {
        super(centerX, centerY, color);
        this.base = base;
        this.height = height;
    }

    public int getBase() {
        return base;
    }

    public void setBase(int base) {
        this.base = base;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    @Override
    public void draw(GL gl) {
        gl.glBegin(GL.GL_POLYGON);
        applyColor(gl);

        double halfBase = base / 2.0;

        gl.glVertex2d(getCenterX() - halfBase, getCenterY() - height / 2.0);
        gl.glVertex2d(getCenterX() + halfBase, getCenterY() - height / 2.0);
        gl.glVertex2d(getCenterX(), getCenterY() + height / 2.0);

        gl.glEnd();
    }
}
