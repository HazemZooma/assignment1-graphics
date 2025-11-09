package assignment1.ProjectShapes;

import core.App_constants.Colors;
import core.Shape;
import core.base_shapes.Circle;
import core.base_shapes.Rectangle;
import com.jogamp.opengl.GL2;

import java.util.ArrayList;
import java.util.List;


public class Sun extends Shape {

    private final Circle core;
    private final List<Rectangle> rays;

    private Sun(float posX, float posY, Circle core, List<Rectangle> rays, float[] color) {
        super(posX, posY, color);
        this.core = core;
        this.rays = rays;
    }

    @Override
    protected void onDraw(GL2 gl) {
        if (core != null) core.draw(gl);
        for (Rectangle ray : rays) {
            ray.draw(gl);
        }
    }

    public static class Builder {
        float posX , posY;
        private float radius = 30f;
        private int rayLength = 20;
        private int rayWidth = 5;
        private int rayCount = 12;

        private float[] sunColor = Colors.YELLOW;
        private float[] rayColor = Colors.YELLOW;

        public Builder at(float posX , float posY){
            this.posX = posX;
            this.posY = posY;
            return this;
        }

        public Builder radius(float r) {
            this.radius = r;
            return this;
        }

        public Builder rayLength(int len) {
            this.rayLength = len;
            return this;
        }

        public Builder rayWidth(int width) {
            this.rayWidth = width;
            return this;
        }

        public Builder rayCount(int count) {
            this.rayCount = count;
            return this;
        }

        public Builder sunColor(float[] color) {
            this.sunColor = color;
            return this;
        }

        public Builder rayColor(float[] color) {
            this.rayColor = color;
            return this;
        }

        public Sun build() {
            Circle core = Circle.createCircle(posX, posY, radius, sunColor);
            List<Rectangle> rays = new ArrayList<>();

            double angleStep = 360.0 / rayCount;

            for (int i = 0; i < rayCount; i++) {
                Rectangle ray = new Rectangle(posX, posY + radius + rayLength / 2f ,rayWidth, rayLength, rayColor);
                ray.getTransformation().rotateAroundPoint((float) (i * angleStep) , posX , posY);
                rays.add(ray);
            }

            return new Sun(posX , posY , core, rays, sunColor);
        }
    }
}
