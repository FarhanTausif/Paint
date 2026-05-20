package edu.cmu.hcii.paint;

import java.awt.*;

public class LinePaint extends PaintObject {

    private Point[] points;

    public LinePaint() {

    }

    public double getStartX() {
        return points[0].getX();
    }

    public double getStartY() {
        return points[0].getY();
    }

    public double getEndX() {
        return points[points.length - 1].getX();
    }

    public double getEndY() {
        return points[points.length - 1].getY();
    }

    public void define(Point[] points) {
        this.points = points;
    }

    public Rectangle getBoundingBox() {
        int startX = (int)getStartX();
        int startY = (int)getStartY();
        int endX = (int)getEndX();
        int endY = (int)getEndY();

        int padding = thickness / 2 + 1;

        int minX = Math.min(startX, endX) - padding;
        int minY = Math.min(startY, endY) - padding;
        int maxX = Math.max(startX, endX) + padding;
        int maxY = Math.max(startY, endY) + padding;

        return new Rectangle(minX, minY, maxX - minX, maxY - minY);
    }

    public void paint(Graphics2D g) {
        Stroke oldStroke = g.getStroke();

        g.setStroke(new BasicStroke(thickness));
        g.setColor(color);

        g.drawLine(
            (int)getStartX(),
            (int)getStartY(),
            (int)getEndX(),
            (int)getEndY()
        );

        g.setStroke(oldStroke);
    }
}