package assignment1.project_shapes;

import assignment1.App_constants.Constants;
import assignment1.Shape;
import assignment1.base_shapes.Rectangle;
import assignment1.base_shapes.Triangle;

import javax.media.opengl.GL;

public class House extends Shape {

    private final Rectangle houseBody;
    private final Rectangle door;
    private final Rectangle window;
    private final Rectangle windowCrossVertical;
    private final Rectangle windowCrossHorizontal;
    private final Rectangle doorKnob;
    private final Triangle roof;

    public enum DoorPosition {
        LEFT, RIGHT
    }

    private House(Builder builder) {
        super(builder.centerX, builder.centerY, builder.houseColor);

        this.houseBody = new Rectangle(builder.centerX, builder.centerY,
                builder.houseWidth, builder.houseHeight, builder.houseColor, 0, 0);

        int halfWidth = builder.houseWidth / 2;
        int halfHeight = builder.houseHeight / 2;

        int doorOffsetX, windowOffsetX;

        if (builder.doorPosition == DoorPosition.LEFT) {
            doorOffsetX = builder.centerX - (halfWidth / 2);
            windowOffsetX = builder.centerX + (halfWidth / 2);
        } else {
            doorOffsetX = builder.centerX + (halfWidth / 2);
            windowOffsetX = builder.centerX - (halfWidth / 2);
        }

        this.door = new Rectangle(
                doorOffsetX,
                builder.centerY - (halfHeight / 2),
                builder.doorWidth,
                builder.doorHeight,
                builder.doorColor,
                0, 0
        );

        this.doorKnob = new Rectangle(
                doorOffsetX + (builder.doorWidth / 3),
                builder.centerY - builder.doorHeight /2,
                builder.doorWidth / 10,
                builder.doorWidth / 10,
                Constants.YELLOW,
                0, 0
        );


        this.window = new Rectangle(
                windowOffsetX,
                builder.centerY + (halfHeight / 4),
                builder.windowWidth,
                builder.windowHeight,
                builder.windowColor,
                0, 0
        );

        float crossThickness = builder.windowWidth * 0.1f;

        this.windowCrossVertical = new Rectangle(
                windowOffsetX,
                builder.centerY + (halfHeight / 4),
                (int) crossThickness,
                builder.windowHeight,
                Constants.FENCE_BROWN,
                0, 0
        );

        this.windowCrossHorizontal = new Rectangle(
                windowOffsetX,
                builder.centerY + (halfHeight / 4),
                builder.windowWidth,
                (int) crossThickness,
                Constants.FENCE_BROWN,
                0, 0
        );


        int roofCenterY = builder.centerY + (builder.houseHeight / 2) + (builder.roofHeight / 2);
        this.roof = new Triangle(builder.centerX, roofCenterY,
                builder.houseWidth, builder.roofHeight, builder.roofColor);
    }

    @Override
    public void draw(GL gl) {
        if (houseBody != null) houseBody.draw(gl);
        if (door != null) door.draw(gl);
        if (doorKnob != null) doorKnob.draw(gl);
        if (window != null) window.draw(gl);
        if (windowCrossVertical != null) windowCrossVertical.draw(gl);
        if (windowCrossHorizontal != null) windowCrossHorizontal.draw(gl);
        if (roof != null) roof.draw(gl);
    }

    public static class Builder {
        private int centerX, centerY;
        private int houseWidth, houseHeight;
        private float[] houseColor;

        private Builder(){}



        private int doorWidth, doorHeight;
        private float[] doorColor;

        private int windowWidth, windowHeight;
        private float[] windowColor;

        private int roofHeight;
        private float[] roofColor;

        private DoorPosition doorPosition = DoorPosition.LEFT;

        public Builder(int centerX, int centerY, int houseWidth, int houseHeight, float[] houseColor) {
            this.centerX = centerX;
            this.centerY = centerY;
            this.houseWidth = houseWidth;
            this.houseHeight = houseHeight;
            this.houseColor = houseColor;
        }

        public Builder door(int width, int height, float[] color) {
            this.doorWidth = width;
            this.doorHeight = height;
            this.doorColor = color;
            return this;
        }

        public Builder window(int width, int height, float[] color) {
            this.windowWidth = width;
            this.windowHeight = height;
            this.windowColor = color;
            return this;
        }

        public Builder roof(int height, float[] color) {
            this.roofHeight = height;
            this.roofColor = color;
            return this;
        }

        public Builder doorPosition(DoorPosition position) {
            this.doorPosition = position;
            return this;
        }

        public House build() {
            return new House(this);
        }
    }
}