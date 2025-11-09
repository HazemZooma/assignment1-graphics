package assignment1.ProjectShapes;

import core.App_constants.Colors;
import core.Shape;
import core.base_shapes.Rectangle;
import core.base_shapes.Triangle;
import com.jogamp.opengl.GL2;


public class House extends Shape {

    private final Rectangle houseBody;
    private final Rectangle door;
    private final Rectangle window;
    private final Rectangle windowCrossVertical;
    private final Rectangle windowCrossHorizontal;
    private final Rectangle doorKnob;
    private final Triangle roof;

    private House(Builder builder) {
        super(builder.posX, builder.posY, builder.houseColor);

        this.houseBody = new Rectangle(builder.posX, builder.posY, builder.houseWidth, builder.houseHeight, builder.houseColor);

        float doorX = builder.posX + (
                (builder.doorPosition == DoorPosition.LEFT)
                ? -builder.houseWidth / 4
                : builder.houseWidth / 4);
        this.door = new Rectangle(doorX, builder.posY -builder.houseHeight / 4, builder.doorWidth, builder.doorHeight, builder.doorColor);

        float windowX = builder.posX + ((builder.doorPosition == DoorPosition.LEFT)
                ? builder.houseWidth / 4
                : -builder.houseWidth / 4);
        this.window = new Rectangle(windowX, builder.posY + builder.houseHeight / 4, builder.windowWidth, builder.windowHeight, builder.windowColor);


        float crossThickness = builder.windowWidth * 0.1f;
        this.windowCrossVertical = new Rectangle(windowX, builder.posY + builder.houseHeight / 4, (int) crossThickness, builder.windowHeight, Colors.FENCE_BROWN);
        this.windowCrossHorizontal = new Rectangle(windowX, builder.posY + builder.houseHeight / 4, builder.windowWidth, (int) crossThickness, Colors.FENCE_BROWN);


        float knobX = doorX + (builder.doorWidth / 3);
        this.doorKnob = new Rectangle(knobX, builder.posY -builder.houseHeight / 4, builder.doorWidth / 10, builder.doorWidth / 10, Colors.YELLOW);

        this.roof = new Triangle(builder.posX , builder.posY + (builder.houseHeight + builder.roofHeight) / 2, builder.houseWidth, builder.roofHeight, builder.roofColor);
    }

    public Rectangle getHouseBody() {
        return houseBody;
    }

    public Rectangle getDoor() {
        return door;
    }

    public Rectangle getWindow() {
        return window;
    }

    public Rectangle getWindowCrossVertical() {
        return windowCrossVertical;
    }

    public Rectangle getWindowCrossHorizontal() {
        return windowCrossHorizontal;
    }

    public Rectangle getDoorKnob() {
        return doorKnob;
    }

    @Override
    protected void onDraw(GL2 gl) {
        houseBody.draw(gl);
        door.draw(gl);
        doorKnob.draw(gl);
        window.draw(gl);
        windowCrossVertical.draw(gl);
        windowCrossHorizontal.draw(gl);
        roof.draw(gl);
    }

    public Triangle getRoof() {
        return roof;
    }

    public enum DoorPosition {
        LEFT, RIGHT
    }

    public static class Builder {
        private float posX, posY;
        private int houseWidth, houseHeight;
        private float[] houseColor;

        private int doorWidth, doorHeight;
        private float[] doorColor;

        private int windowWidth, windowHeight;
        private float[] windowColor;

        private int roofHeight;
        private float[] roofColor;

        private DoorPosition doorPosition = DoorPosition.LEFT;

        public Builder(int houseWidth, int houseHeight, float[] houseColor) {
            this.houseWidth = houseWidth;
            this.houseHeight = houseHeight;
            this.houseColor = houseColor;
        }

        public Builder at(float posX, float posY) {
            this.posX = posX;
            this.posY = posY;
            return this;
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
