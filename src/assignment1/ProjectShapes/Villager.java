package assignment1.ProjectShapes;

import core.App_constants.Colors;
import core.Shape;
import core.base_shapes.Circle;
import core.base_shapes.Rectangle;
import com.jogamp.opengl.GL2;

public class Villager extends Shape {
    private Circle head;
    private Rectangle body;
    private Rectangle leftHand;
    private Rectangle rightHand;
    private Rectangle leftLeg;
    private Rectangle rightLeg;

    private Villager(Builder builder) {
        super(builder.posX, builder.posY, builder.skinColor);
        createBodyParts(builder);
    }

    private void createBodyParts(Builder builder) {
        this.body = new Rectangle(builder.posX, builder.posY, builder.bodyWidth, builder.bodyHeight, builder.bodyColor);

        this.head = Circle.createCircle(builder.posX, builder.posY + builder.bodyHeight / 2 + builder.headRadius, builder.headRadius, builder.skinColor);

        this.leftHand = new Rectangle(builder.posX -builder.bodyWidth / 2 - builder.handWidth / 2, builder.posY,
                builder.handWidth, builder.handHeight, builder.bodyColor);
        this.rightHand = new Rectangle(builder.posX + builder.bodyWidth / 2 + builder.handWidth / 2, builder.posY,
                builder.handWidth, builder.handHeight, builder.bodyColor);

        this.leftLeg = Rectangle.createParallelogram(
                (int) builder.posX -builder.bodyWidth / 4,
                (int) builder.posY -builder.bodyHeight / 2 - builder.limbHeight / 2,
                builder.limbWidth, builder.limbHeight, builder.limbSlopX, builder.bodyColor
        );
        this.rightLeg = Rectangle.createParallelogram(
                (int) builder.posX + builder.bodyWidth / 4,
                (int) builder.posY -builder.bodyHeight / 2 - builder.limbHeight / 2,
                builder.limbWidth, builder.limbHeight, -builder.limbSlopX, builder.bodyColor
        );
    }

    @Override
    protected void onDraw(GL2 gl) {
        if (leftLeg != null) leftLeg.draw(gl);
        if (rightLeg != null) rightLeg.draw(gl);
        if (body != null) body.draw(gl);
        if (leftHand != null) leftHand.draw(gl);
        if (rightHand != null) rightHand.draw(gl);
        if (head != null) head.draw(gl);
    }

    public Circle getHead() { return head; }
    public Rectangle getBody() { return body; }
    public Rectangle getLeftHand() { return leftHand; }
    public Rectangle getRightHand() { return rightHand; }
    public Rectangle getLeftLeg() { return leftLeg; }
    public Rectangle getRightLeg() { return rightLeg; }

    public static class Builder {
        private float posX = 0;
        private float posY = 0;
        private float[] skinColor = Colors.SKIN_TONE;
        private float[] bodyColor = Colors.SKIN_TONE_MEDIUM;
        private int headRadius = 15;
        private int bodyWidth = 25;
        private int bodyHeight = 40;
        private int limbWidth = 8;
        private int limbHeight = 25;
        private int limbSlopX = 5;
        private int handWidth = 10;
        private int handHeight = 3;

        public Builder at(float x, float y) {
            this.posX = x;
            this.posY = y;
            return this;
        }

        public Builder headRadius(int r) {
            this.headRadius = r;
            return this;
        }

        public Builder bodySize(int width, int height) {
            this.bodyWidth = width;
            this.bodyHeight = height;
            return this;
        }

        public Builder limbSize(int width, int height) {
            this.limbWidth = width;
            this.limbHeight = height;
            return this;
        }

        public Builder handSize(int width, int height) {
            this.handWidth = width;
            this.handHeight = height;
            return this;
        }

        public Builder limbSlope(int slopX) {
            this.limbSlopX = slopX;
            return this;
        }

        public Builder skinColor(float[] color) {
            this.skinColor = color;
            return this;
        }

        public Builder bodyColor(float[] color) {
            this.bodyColor = color;
            return this;
        }

        public Villager build() {
            if (skinColor == null || bodyColor == null)
                throw new IllegalStateException("Colors must not be null");
            if (headRadius <= 0 || bodyWidth <= 0 || bodyHeight <= 0)
                throw new IllegalStateException("Dimensions must be greater than 0");

            return new Villager(this);
        }
    }
}