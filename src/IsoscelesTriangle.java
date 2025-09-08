import java.awt.*;
class IsoscelesTriangle extends SolidPolygon {

    public IsoscelesTriangle(Color color, Point top_vertex, int height, int width) {
        super(color, 3);
        int[] x_points = {top_vertex.x+width/2, top_vertex.x, top_vertex.x+width};
        int[] y_points = {top_vertex.y, top_vertex.y+height, top_vertex.y+ height};
        createPolygon(x_points, y_points);
    }
}
