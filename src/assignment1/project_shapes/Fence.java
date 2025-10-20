package assignment1.project_shapes;

import assignment1.Shape;
import assignment1.base_shapes.Rectangle;

import javax.media.opengl.GL;
import java.util.ArrayList;
import java.util.List;

public class Fence extends Shape {
    private final List<Rectangle> pickets;
    private final List<Rectangle> rails;

    private final int picketWidth;
    private final int picketHeight;
    private final int spacing;
    private final int numPickets;

    private Fence(Builder builder) {
        super(builder.startX, builder.centerY, builder.color);
        this.picketWidth = builder.picketWidth;
        this.picketHeight = builder.picketHeight;
        this.spacing = builder.spacing;
        this.numPickets = builder.numPickets;

        this.pickets = new ArrayList<>();
        this.rails = new ArrayList<>();

        createPickets(builder.startX, builder.centerY, builder.color);
        createRails(builder.startX, builder.centerY, builder.color);
    }

    private void createPickets(int startX, int centerY, float[] color) {
        int x = startX;
        for (int i = 0; i < numPickets; i++) {
            pickets.add(new Rectangle(
                    x, centerY,
                    picketWidth, picketHeight,
                    color, 0, 0
            ));
            x += picketWidth + spacing;
        }
    }

    private void createRails(int startX, int centerY, float[] color) {
        int fenceWidth = numPickets * (picketWidth + spacing);
        int railWidth = fenceWidth -spacing;
        int railHeight = (int) (picketHeight * 0.1);

        int topY = centerY + (picketHeight / 4);
        int bottomY = centerY - (picketHeight / 4);

        rails.add(new Rectangle(startX - spacing + 3+ fenceWidth / 2, topY, railWidth, railHeight, color, 0, 0));
        rails.add(new Rectangle(startX - spacing +3 + fenceWidth / 2, bottomY, railWidth, railHeight, color, 0, 0));
    }

    @Override
    public void draw(GL gl) {
        for (Rectangle picket : pickets) {
            picket.draw(gl);
        }
        for (Rectangle rail : rails) {
            rail.draw(gl);
        }
    }


    public static class Builder {
        private int startX;
        private int centerY;
        private int picketWidth = 10;
        private int picketHeight = 50;
        private int spacing = 5;
        private int numPickets = 10;
        private float[] color = {0.6f, 0.4f, 0.2f};

        public Builder setStartX(int startX) {
            this.startX = startX;
            return this;
        }

        public Builder setCenterY(int centerY) {
            this.centerY = centerY;
            return this;
        }

        public Builder setPicketWidth(int picketWidth) {
            this.picketWidth = picketWidth;
            return this;
        }

        public Builder setPicketHeight(int picketHeight) {
            this.picketHeight = picketHeight;
            return this;
        }

        public Builder setSpacing(int spacing) {
            this.spacing = spacing;
            return this;
        }

        public Builder setNumPickets(int numPickets) {
            this.numPickets = numPickets;
            return this;
        }

        public Builder setColor(float[] color) {
            this.color = color;
            return this;
        }

        public Fence build() {
            if (color == null)
                throw new IllegalStateException("Fence color must not be null");
            if (numPickets <= 0)
                throw new IllegalStateException("Number of pickets must be greater than 0");

            return new Fence(this);
        }
    }
}
