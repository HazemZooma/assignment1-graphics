package assignment1;

import assignment1.App_constants.Constants;
import javax.media.opengl.GL;

public abstract class Shape {
    private int centerX;
    private int centerY;
    private float[] color = Constants.WHITE;

    public Shape(){}

    public Shape(int centerX , int centerY){
        this.centerX = centerX;
        this.centerY = centerY;
    }

    public Shape(int centerX, int centerY, float[] color) {
        this.centerX = centerX;
        this.centerY = centerY;
        this.color = color;
    }

    public int getCenterX() {
        return centerX;
    }

    public void setCenterX(int centerX) {
        this.centerX = centerX;
    }

    public int getCenterY() {
        return centerY;
    }

    public void setCenterY(int centerY) {
        this.centerY = centerY;
    }

    public float[] getColor() {
        return color;
    }

    public void setColor(float[] color) {
        this.color = color;
    }

    public abstract void draw(GL gl);

    public void applyColor(GL gl){
        gl.glColor3f(getColor()[0], getColor()[1], getColor()[2]);
    }
}
