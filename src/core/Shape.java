package core;

import core.App_constants.Colors;
import core.engine.Transformation;
import com.jogamp.opengl.GL2;


public abstract class Shape {
    private float[] color = Colors.WHITE;
    protected final Transformation transformation = new Transformation();

    public Shape(){}

    public Shape(float posX , float posY , float[] color) {
        this.transformation.translateBy(posX, posY);
        this.color = color;
    }


    public float[] getColor() {
        return color.clone();
    }

    public Transformation getTransformation() {
        return transformation;
    }

    public void setColor(float[] color) {
        this.color = color;
    }


    public final void draw(GL2 gl) {
        gl.glPushMatrix();
        transformation.apply(gl);
        onDraw(gl);
        gl.glPopMatrix();
    }

    protected abstract void onDraw(GL2 gl);

    public void applyColor(GL2 gl){
        gl.glColor3f(getColor()[0], getColor()[1], getColor()[2]);
    }
}
