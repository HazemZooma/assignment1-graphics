package assignment1.ProjectShapes;

import core.App_constants.Colors;
import core.Shape;
import core.base_shapes.Circle;
import core.base_shapes.Rectangle;
import core.base_shapes.Triangle;
import com.jogamp.opengl.GL2;

import java.util.ArrayList;
import java.util.List;

public class Tree extends Shape {

    private final Rectangle stem;
    private final List<Circle> circleLeaves = new ArrayList<>();
    private final List<Triangle> triangleLeaves = new ArrayList<>();
    private final boolean isTriangle;

    private Tree(Builder builder) {
        super(builder.posX, builder.posY, builder.treeColor);

        this.isTriangle = builder.isTriangle;

        stem = new Rectangle(builder.posX, builder.posY, builder.stemWidth, builder.stemHeight, Colors.TREE_BROWN);
        System.out.println("pos x : " + builder.posX + " pos y " + builder.posY);
        if (isTriangle) {
            Triangle bottom = new Triangle(builder.posX, builder.posY + builder.stemHeight / 2f + builder.leafHeight * 0.4f, builder.leafWidth, builder.leafHeight, builder.leafColor);

            Triangle top = new Triangle(builder.posX , builder.posY + builder.stemHeight / 2f + builder.leafHeight * 0.9f, (int) (builder.leafWidth * 0.8f), builder.leafHeight, builder.leafColor);

            triangleLeaves.add(bottom);
            triangleLeaves.add(top);
        } else {
            Circle center = Circle.createCircle(builder.posX, builder.posY + builder.stemHeight / 2f + builder.leafRadius * 0.5f,builder.leafRadius, builder.leafColor);

            Circle left = Circle.createCircle(builder.posX - builder.leafRadius, builder.posY +builder.stemHeight / 2f,(int) (builder.leafRadius * 0.9f), builder.leafColor);

            Circle right = Circle.createCircle(builder .posX + builder.leafRadius, builder.posY + builder.stemHeight / 2f ,(int) (builder.leafRadius * 0.9f), builder.leafColor);

            circleLeaves.add(center);
            circleLeaves.add(left);
            circleLeaves.add(right);
        }
    }


    @Override
    protected void onDraw(GL2 gl) {
        stem.draw(gl);

        if (isTriangle)
            triangleLeaves.forEach(leaf -> leaf.draw(gl));
        else
            circleLeaves.forEach(leaf -> leaf.draw(gl));
    }

    public static class Builder {
        private float posX, posY;
        private int stemWidth = 20;
        private int stemHeight = 60;

        private int leafWidth = 60;
        private int leafHeight = 40;
        private int leafRadius = 25;

        private float[] leafColor = Colors.DARK_GREEN;
        private float[] treeColor = Colors.TREE_BROWN;

        private boolean isTriangle = false;

        public Builder at(float posX, float posY) {
            this.posX = posX;
            this.posY = posY;
            return this;
        }

        public Builder stem(int width, int height) {
            this.stemWidth = width;
            this.stemHeight = height;
            return this;
        }

        public Builder circleLeaves(int radius, float[] color) {
            this.leafRadius = radius;
            this.leafColor = color;
            this.isTriangle = false;
            return this;
        }

        public Builder triangleLeaves(int width, int height, float[] color) {
            this.leafWidth = width;
            this.leafHeight = height;
            this.leafColor = color;
            this.isTriangle = true;
            return this;
        }

        public Builder treeColor(float[] color) {
            this.treeColor = color;
            return this;
        }

        public Tree build() {
            return new Tree(this);
        }
    }
}
