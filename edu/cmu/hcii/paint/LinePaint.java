package edu.cmu.hcii.paint;

import java.awt.*;

public class LinePaint extends PaintObject {

    private Point startPoint;
    private Point endPoint;

    public LinePaint() {
    }

    public double getStartX() { return startPoint.getX(); }
    public double getStartY() { return startPoint.getY(); }
    public double getEndX() { return endPoint.getX(); }
    public double getEndY() { return endPoint.getY(); }

    public void define(Point[] points) {

        if(points.length >= 1) {
            startPoint = points[0];
        }
        if(points.length >= 2) {
            endPoint = points[points.length - 1];
        } else if(points.length == 1) {
            endPoint = points[0];
        }

    }

    public Rectangle getBoundingBox() {

        int x1 = (int) startPoint.getX();
        int y1 = (int) startPoint.getY();
        int x2 = (int) endPoint.getX();
        int y2 = (int) endPoint.getY();

        int minX = Math.min(x1, x2) - thickness / 2;
        int minY = Math.min(y1, y2) - thickness / 2;
        int maxX = Math.max(x1, x2) + thickness / 2;
        int maxY = Math.max(y1, y2) + thickness / 2;

        return new Rectangle(minX, minY, maxX - minX, maxY - minY);

    }

    public void paint(Graphics2D g) {

        Stroke oldStroke = g.getStroke();
        g.setStroke(new BasicStroke(thickness, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(color);

        g.drawLine((int)startPoint.getX(), (int)startPoint.getY(),
                   (int)endPoint.getX(), (int)endPoint.getY());

        g.setStroke(oldStroke);

    }

}

