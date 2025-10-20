package assignment1.project_shapes;

import assignment1.App_constants.Constants;
import assignment1.Shape;
import assignment1.base_shapes.Circle;
import assignment1.base_shapes.Rectangle;

import javax.media.opengl.GL;
import java.util.ArrayList;
import java.util.List;

public class Sun extends Shape {
    private Circle core;
    private final List<Rectangle> rays = new ArrayList<>();


    @Override
    public void draw(GL gl) {
        if (core != null) core.draw(gl);
        for (Rectangle ray : rays) {
            ray.draw(gl);
        }
    }

    public static class Builder {
        private int centerX;
        private int centerY;
        private int radius = 30;
        private float[] sunColor = Constants.YELLOW;
        private int rayLength = 25;
        private int rayThickness = 6;
        private int rayCount = 12;
        private float[] rayColor = Constants.YELLOW;

        public Builder atPosition(int x, int y) {
            this.centerX = x;
            this.centerY = y;
            return this;
        }

        public Builder radius(int r) {
            this.radius = r;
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

        public Builder rayLength(int len) {
            this.rayLength = len;
            return this;
        }

        public Builder rayThickness(int thickness) {
            this.rayThickness = thickness;
            return this;
        }

        public Builder rayCount(int count) {
            this.rayCount = count;
            return this;
        }

        public Sun build() {
            Sun sun = new Sun();

            sun.core = new Circle(centerX, centerY, radius, sunColor);
            
            double angleStep = 360.0 / rayCount;

            for (int i = 0; i < rayCount; i++) {
                double angle = Math.toRadians(i * angleStep);

                double rayCenterX = centerX + (radius + rayLength / 2.0) * Math.cos(angle);
                double rayCenterY = centerY + (radius + rayLength / 2.0) * Math.sin(angle);

                int slopX = (int) (rayThickness * Math.cos(angle + Math.PI / 2));
                int slopY = (int) (rayThickness * Math.sin(angle + Math.PI / 2));

                Rectangle ray = new Rectangle(
                        (int) rayCenterX,
                        (int) rayCenterY,
                        rayThickness,
                        rayLength,
                        rayColor,
                        slopX,
                        slopY
                );

                sun.rays.add(ray);
            }

            return sun;
        }
    }
}

