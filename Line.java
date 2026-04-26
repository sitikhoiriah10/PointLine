/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PointLine;

/**
 *
 * @author HP
 */
public class Line {
    private Point begin;
    private Point end;

    // Constructor 1
    public Line(Point begin, Point end) {
        this.begin = begin;
        this.end = end;
    }

    // Constructor 2
    public Line(int x1, int y1, int x2, int y2) {
        this.begin = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    // Getter & Setter
    public Point getBegin() {
        return begin;
    }

    public void setBegin(Point begin) {
        this.begin = begin;
    }

    public Point getEnd() {
        return end;
    }

    public void setEnd(Point end) {
        this.end = end;
    }

    // Method tambahan
    public int getBeginX() {
        return begin.getX();
    }

    public int getBeginY() {
        return begin.getY();
    }

    public int getEndX() {
        return end.getX();
    }

    public int getEndY() {
        return end.getY();
    }

    // Hitung panjang garis
    public double getLength() {
        int xDiff = begin.getX() - end.getX();
        int yDiff = begin.getY() - end.getY();
        return Math.sqrt(xDiff * xDiff + yDiff * yDiff);
    }

    // toString
    public String toString() {
        return "Line[begin=" + begin + ", end=" + end + "]";
    }
}
