import java.awt.*;
class SolidPolygon extends Polygon_{

    public SolidPolygon(Color color, int vertextCount) {

        super(color, vertextCount);
    }

    @Override
    public void drawPolygon(Graphics graphics, Polygon polygon) {
        graphics.fillPolygon(polygon);
    }

}
