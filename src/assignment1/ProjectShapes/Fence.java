package assignment1.ProjectShapes;

import core.Shape;
import core.base_shapes.Rectangle;
import com.jogamp.opengl.GL2;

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
        super(builder.posX , builder.posY , builder.color);
        this.picketWidth = builder.picketWidth;
        this.picketHeight = builder.picketHeight;
        this.spacing = builder.spacing;
        this.numPickets = builder.numPickets;

        this.pickets = new ArrayList<>();
        this.rails = new ArrayList<>();

        createPickets();
        createRails();
    }

    private void createPickets() {
        int totalWidth = numPickets * picketWidth + (numPickets - 1) * spacing;
        int startX = -totalWidth / 2 + picketWidth / 2;

        for (int i = 0; i < numPickets; i++) {
            int x = startX + i * (picketWidth + spacing);
            Rectangle picket = new Rectangle(x, 0 , picketWidth, picketHeight, getColor());
            pickets.add(picket);
        }
    }

    private void createRails() {
        int totalWidth = numPickets * picketWidth + (numPickets - 1) * spacing;
        int railWidth = totalWidth;
        int railHeight = (int) (picketHeight * 0.1);

        int topY = picketHeight / 4;
        int bottomY = -picketHeight / 4;

        Rectangle topRail = new Rectangle(0 , topY ,railWidth, railHeight, getColor());
        rails.add(topRail);

        Rectangle bottomRail = new Rectangle(0 , bottomY , railWidth, railHeight, getColor());
        rails.add(bottomRail);
    }


    @Override
    protected void onDraw(GL2 gl) {
        for (Rectangle picket : pickets) {
            picket.draw(gl);
        }
        for (Rectangle rail : rails) {
            rail.draw(gl);
        }
    }

    public static class Builder {
        private float posX , posY;
        private int picketWidth = 10;
        private int picketHeight = 50;
        private int spacing = 5;
        private int numPickets = 10;
        private float[] color = {0.6f, 0.4f, 0.2f};

        public Builder at(float posX , float posY){
            this.posX = posX;
            this.posY = posY;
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