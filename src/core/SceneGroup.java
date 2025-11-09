    package core;
    
    import com.jogamp.opengl.GL2;
    import java.util.ArrayList;
    import java.util.Arrays;
    import java.util.List;
    
    
    public class SceneGroup extends Shape {
        private final List<Shape> children = new ArrayList<>();
    
        public SceneGroup() {}
    
        public SceneGroup(Shape ...shapes){
            children.addAll(Arrays.asList(shapes));
        }
    
        public void add(Shape s) {
            if (s != null) children.add(s);
        }
    
        public void addAll(List<Shape> list) {
            if (list != null) children.addAll(list);
        }
    
        public void addAll(Shape ...shapes) {
            if (shapes != null) children.addAll(Arrays.asList(shapes));
        }
    
        public List<Shape> getChildren() {
            return children;
        }
    
        public void clearScene(){
            children.clear();
        }
    
        public boolean contains(Shape shape){
            return children.contains(shape);
        }
    
        @Override
        protected void onDraw(GL2 gl) {
            for (Shape child : children) {
                child.draw(gl);
            }
        }
    }
