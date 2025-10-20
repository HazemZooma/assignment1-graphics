import com.sun.opengl.util.FPSAnimator;

import javax.media.opengl.GLCanvas;
import javax.media.opengl.GLEventListener;
import javax.swing.*;
import java.awt.*;
import java.util.Scanner;

public class naturalScenes extends JFrame {

    public static void main(String[] args) {
        new naturalScenes();
    }
    public naturalScenes(){
        super("The country side");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        TheCountrySide listener = new TheCountrySide();
        GLCanvas glCanvas = new GLCanvas();
        glCanvas.addGLEventListener(listener);
//        glCanvas.addKeyListener(listener);
//        glCanvas.addMouseListener(listener);
//        glCanvas.addMouseMotionListener(listener);
//        animator = new FPSAnimator(glCanvas,60);
        add(glCanvas,BorderLayout.CENTER);
        setSize(1400,1400);
        CenterWindow();
        setVisible(true);
    }
    public void CenterWindow(){
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        Dimension frameSize = this.getSize();

        if (frameSize.width > screenSize.width) frameSize.width = screenSize.width;
        if (frameSize.height > screenSize.height) frameSize.height = screenSize.height;

        this.setLocation(
                (screenSize.width - frameSize.width) >> 1,
                (screenSize.height - frameSize.height) >> 1
        );
    }
}
