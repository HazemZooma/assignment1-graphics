package assignment1.project_shapes;

import assignment1.App_constants.Constants;
import assignment1.Shape;
import assignment1.base_shapes.Circle;
import assignment1.base_shapes.Rectangle;
import assignment1.base_shapes.Triangle;

import javax.media.opengl.GL;
import java.util.ArrayList;
import java.util.List;

public class Tree extends Shape {
    private Rectangle stem;
    private List<Circle> circleLeaves = new ArrayList<>();
    private List<Triangle> triangleLeaves = new ArrayList<>();
    private boolean isTriangle;

    public Tree(){}

    public Tree(int centerX, int centerY,
                int stemWidth, int stemHeight,
                int leavesSize, boolean isTriangle,
                int leavesCenterX , int leavesCenterY) {

        this(centerX, centerY , stemWidth , stemHeight , leavesSize , isTriangle);
        int stemCenterY = centerY - (stemHeight / 2);
        stem = new Rectangle(centerX, stemCenterY, stemWidth, stemHeight, Constants.TREE_BROWN, 0, 0);

        if (isTriangle) {
            triangleLeaves.clear();
            triangleLeaves.add(new Triangle(leavesCenterX, leavesCenterY , leavesSize , leavesSize, Constants.DARK_GREEN));
            triangleLeaves.add(new Triangle(leavesCenterX, leavesCenterY + 10 , leavesSize, leavesSize, Constants.DARK_GREEN));
        } else {
            circleLeaves.add(new Circle(leavesCenterX, leavesCenterY, leavesSize / 2, Constants.DARK_GREEN));
            circleLeaves.add(new Circle(leavesCenterX , leavesCenterY , leavesSize / 2, Constants.DARK_GREEN));
            circleLeaves.add(new Circle(leavesCenterX , leavesCenterY, leavesSize / 2, Constants.DARK_GREEN));
        }

    }

    public Tree(int centerX, int centerY,
                int stemWidth, int stemHeight,
                int leavesSize, boolean isTriangle) {
        super(centerX, centerY);
        this.isTriangle = isTriangle;

        int stemCenterY = centerY - (stemHeight / 2);
        stem = new Rectangle(centerX, stemCenterY, stemWidth, stemHeight, Constants.TREE_BROWN, 0, 0);

         int leavesCenterY = stemCenterY + (stemHeight / 2);
        
        if (isTriangle) {
            triangleLeaves.add(new Triangle(centerX, leavesCenterY + leavesSize, leavesSize , leavesSize, Constants.DARK_GREEN));
            triangleLeaves.add(new Triangle(centerX, leavesCenterY + leavesSize/3 , leavesSize, leavesSize, Constants.DARK_GREEN));
        } else {
            circleLeaves.add(new Circle(centerX, leavesCenterY + leavesSize/2 + 10, leavesSize / 2, Constants.DARK_GREEN));
            circleLeaves.add(new Circle(centerX -(stemWidth), leavesCenterY + leavesSize/3 , leavesSize / 2, Constants.DARK_GREEN));
            circleLeaves.add(new Circle(centerX + stemWidth, leavesCenterY + leavesSize/3, leavesSize / 2, Constants.DARK_GREEN));
        }
    }

    @Override
    public void draw(GL gl) {
        stem.draw(gl);
        if (isTriangle && triangleLeaves != null)
            triangleLeaves.forEach(e -> e.draw(gl));
        else if (!isTriangle && circleLeaves != null)
            circleLeaves.forEach((e) -> e.draw(gl));
    }
}
