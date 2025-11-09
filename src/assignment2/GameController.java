package assignment2;

import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.jogamp.opengl.GL2;
import com.jogamp.opengl.GLAutoDrawable;
import com.jogamp.opengl.GLEventListener;
import core.App_constants.Colors;
import core.App_constants.Constants;
import core.SceneGroup;
import core.Shape;
import core.base_shapes.Circle;
import core.base_shapes.Rectangle;

import javax.swing.*;


public class GameController implements GLEventListener  , KeyListener, MouseListener, MouseMotionListener {
    List<Circle> enemies = new ArrayList<>();
    SceneGroup sceneRoot;
    Rectangle player;
    Random random = new Random();
    boolean isWin = false;
    int canvasWidth = 800 , canvasHeight = 600;
    float SCREEN_LEFT = Constants.World.MIN_X;
    float SCREEN_RIGHT = Constants.World.MAX_X;
    float SCREEN_TOP = Constants.World.MAX_Y;
    float SCREEN_BOTTOM = Constants.World.MIN_Y;
    float SCREEN_WIDTH = Constants.World.WIDTH;
    float SCREEN_HEIGHT = Constants.World.HEIGHT;
    float dx = random.nextBoolean() ? 2 : -2 , dy = (random.nextFloat() - 0.5f) * 2;

    @Override
    public void init(GLAutoDrawable glAutoDrawable) {
        GL2 gl = glAutoDrawable.getGL().getGL2();
        gl.glClearColor(Colors.LIGHT_BLUE[0], Colors.LIGHT_BLUE[1], Colors.LIGHT_BLUE[2], 1.0f);
        gl.glMatrixMode(GL2.GL_PROJECTION);
        gl.glLoadIdentity();
        gl.glOrtho(Constants.World.MIN_X, Constants.World.MAX_X, Constants.World.MIN_Y, Constants.World.MAX_Y, -1, 1);
        sceneRoot = new SceneGroup();

        player = new Rectangle(0 , 0 , 30 , 30 , Colors.BLACK);
        sceneRoot.add(player);

        initEnemies(10);

    }

    @Override
    public void display(GLAutoDrawable glAutoDrawable) {
        GL2 gl = glAutoDrawable.getGL().getGL2();
        gl.glClear(GL2.GL_COLOR_BUFFER_BIT);

        if (!isWin) {
            handleClear();
            handleEnimyMovement();
            handleWinMessage();
            sceneRoot.draw(gl);
        }
    }

    @Override
    public void reshape(GLAutoDrawable glAutoDrawable, int x, int y, int width, int height) {
        this.canvasHeight = height;
        this.canvasWidth = width;
    }

    @Override
    public void dispose(GLAutoDrawable glAutoDrawable) {

    }

    public void initEnemies(int initialCount){
        for (int i = 0; i < initialCount; i++) {
            float randX = random.nextBoolean() ?  Constants.World.MAX_X : Constants.World.MIN_X;
            float randY = (Constants.World.MIN_Y + random.nextFloat() * Constants.World.WIDTH);
            Circle circle = Circle.createCircle(0 , 0 , 10 , Colors.randomColor());
            circle.getTransformation().translateTo(randX , randY);

            float dx = random.nextBoolean() ? 2 : -2;
            float dy = (random.nextFloat() - 0.5f) * 2;
            circle.getTransformation().setDx(dx);
            circle.getTransformation().setDy(dy);

            enemies.add(circle);
            sceneRoot.add(circle);
        }

    }

    public void handleEnimyMovement() {
        for (Circle enemy : enemies ) {

            float[] transform = enemy.getTransformation().getTranslation();
            float x = transform[0];
            float y = transform[1];

            x += enemy.getTransformation().getDx();
            y += enemy.getTransformation().getDy();


            float halfWidth = enemy.getRadiusX();
            float halfHeight = enemy.getRadiusY();


            if (x + halfWidth >= SCREEN_RIGHT) {
                x = SCREEN_RIGHT - halfWidth;
                enemy.getTransformation().setDx(-enemy.getTransformation().getDx());
            } else if (x - halfWidth <= SCREEN_LEFT) {
                x = SCREEN_LEFT + halfWidth;
                enemy.getTransformation().setDx(-enemy.getTransformation().getDx());
            }
            if (y + halfHeight >= SCREEN_TOP) {
                y = SCREEN_TOP - halfHeight;
                enemy.getTransformation().setDy(-enemy.getTransformation().getDy());
            } else if (y - halfHeight <= SCREEN_BOTTOM) {
                y = SCREEN_BOTTOM + halfHeight;
                enemy.getTransformation().setDy(-enemy.getTransformation().getDy());
            }

            enemy.getTransformation().translateTo(x, y);
        }
    }

    public Circle collisionDetection() {
        for (Circle enemy : enemies) {
            float[] enemyPos = enemy.getTransformation().getTranslation();
            float enemyX = enemyPos[0];
            float enemyY = enemyPos[1];
            float radius = enemy.getRadiusX();

            float[] playerPos = player.getTransformation().getTranslation();
            float playerX = playerPos[0];
            float playerY = playerPos[1];
            float playerWidth = player.getWidth();
            float playerHeight = player.getHeight();

            float left = playerX - playerWidth / 2;
            float right = playerX + playerWidth / 2;
            float top = playerY + playerHeight / 2;
            float bottom = playerY - playerHeight / 2;

            float closestX = Math.max(left, Math.min(enemyX, right));
            float closestY = Math.max(bottom, Math.min(enemyY, top));

            float distanceX = enemyX - closestX;
            float distanceY = enemyY - closestY;
            float distanceSquared = distanceX * distanceX + distanceY * distanceY;

            if (distanceSquared <= radius * radius) {
                return enemy;
            }
        }
        return null;
    }

    public void handleClear(){
        Circle enemy = collisionDetection();
        if(enemy!= null){
            enemies.remove(enemy);
            sceneRoot.getChildren().remove(enemy);
        }
    }

    public void handleWinMessage(){
        if(enemies.isEmpty()){
            isWin = true;
            SwingUtilities.invokeLater(() -> {
                int result = JOptionPane.showOptionDialog(null,
                        "You won! What would you like to do?",
                        "Game Over",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.INFORMATION_MESSAGE,
                        null,
                        new String[]{"Restart", "Exit"},
                        "Restart");

                if (result == JOptionPane.YES_OPTION) {
                    initEnemies(10);
                    player.getTransformation().translateTo(0,0);
                    player.getTransformation().setScale(1,1);
                    isWin = false;
                } else if (result == JOptionPane.NO_OPTION) {
                    System.exit(0);
                }
            });
        }
    }



    @Override
    public void keyTyped(KeyEvent keyEvent) {

    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {

    }

    @Override
    public void keyReleased(KeyEvent keyEvent) {

    }

    @Override
    public void mouseClicked(MouseEvent mouseEvent) {

    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseDragged(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseMoved(MouseEvent e) {
        float[] coords = convertToGL(e.getX(), e.getY());

        player.getTransformation().translateTo(coords[0] , coords[1]);

    }

    private float[] convertToGL(int mouseX, int mouseY) {
        float glX = (mouseX / (float) canvasWidth) * (Constants.World.WIDTH) + Constants.World.MIN_X;
        float glY = Constants.World.MAX_Y - (mouseY / (float) canvasHeight) * (Constants.World.HEIGHT);
        return new float[]{glX, glY};
    }
}
