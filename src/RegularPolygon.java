import java.awt.*;

class RegularPolygon extends SolidPolygon {
    public RegularPolygon(Color color, Point center, int sides, int radius) {
        super(color, sides);
        int[] x_points = new int[sides];
        int[] y_points = new int[sides];

        for(int i = 0; i < sides; i++) {

            double angle = 2.0 * Math.PI * i / sides; // (n-2) * pi / n
            x_points[i] = (int) (center.x + radius *Math.cos(angle));
            y_points[i] = (int) (center.y + radius * Math.sin(angle));

        }

        createPolygon(x_points, y_points);
    }
}
