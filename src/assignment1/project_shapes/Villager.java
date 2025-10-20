package assignment1.project_shapes;

import assignment1.App_constants.Constants;
import assignment1.Shape;
import assignment1.base_shapes.Circle;
import assignment1.base_shapes.Rectangle;

import javax.media.opengl.GL;

public class Villager extends Shape {
    private Circle head;
    private Rectangle body;
    private Rectangle leftHand;
    private Rectangle rightHand;
    private Rectangle leftLeg;
    private Rectangle rightLeg;

    private Villager() {}

    @Override
    public void draw(GL gl) {
        if (head != null) head.draw(gl);
        if (body != null) body.draw(gl);
        if (leftHand != null) leftHand.draw(gl);
        if (rightHand != null) rightHand.draw(gl);
        if (leftLeg != null) leftLeg.draw(gl);
        if (rightLeg != null) rightLeg.draw(gl);
    }

    public static class Builder {
        private int baseX;
        private int baseY;
        private float[] skinColor = Constants.SKIN_TONE;
        private float[] bodyColor = Constants.LIGHT_BLUE;
        private int headRadius = 15;
        private int bodyWidth = 25;
        private int bodyHeight = 40;
        private int limbWidth = 8;
        private int limbHeight = 25;
        private int limbSlopX = 5;
        private int limbSlopY = 0;
        private int handWidth = 10;
        private int handHeight = 3;

        public Builder atPosition(int x, int y) {
            this.baseX = x;
            this.baseY = y;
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

        public Builder limbSlope(int slopX, int slopY) {
            this.limbSlopX = slopX;
            this.limbSlopY = slopY;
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
            Villager villager = new Villager();

            villager.body = new Rectangle(baseX, baseY, bodyWidth, bodyHeight, bodyColor, 0, 0);

            villager.head = new Circle(baseX, baseY + bodyHeight / 2 + headRadius, headRadius, skinColor);

            villager.leftHand = new Rectangle(baseX - bodyWidth / 2 - handWidth / 2,
                    baseY,
                    handWidth, handHeight, bodyColor,
                    0, 0);

            villager.rightHand = new Rectangle(baseX + bodyWidth / 2 + handWidth / 2,
                    baseY,
                    handWidth, handHeight, bodyColor,
                    0, 0);


            villager.leftLeg = new Rectangle(baseX - bodyWidth /2 + limbSlopX,
                    baseY - bodyHeight/2 - limbHeight / 2 - limbSlopY,
                    limbWidth, limbHeight, bodyColor , -limbSlopX , limbSlopY);

            villager.rightLeg = new Rectangle(baseX + bodyWidth/2 - limbSlopX,
                    baseY - bodyHeight /2 - limbHeight / 2 - limbSlopY,
                    limbWidth, limbHeight, bodyColor , limbSlopX , limbSlopY);

            return villager;
        }
    }
}

