import java.awt.*;
class Parallelogram extends SolidPolygon {
    public Parallelogram(Color color, Point upper_left, Point lower_right, int offset) {
        super(color, 4);
        int[] x_points = {lower_right.x, upper_left.x - offset, upper_left.x, lower_right.x + offset};
        int[] y_points = {lower_right.y, lower_right.y, upper_left.y, upper_left.y};
        createPolygon(x_points, y_points);

    }
}
