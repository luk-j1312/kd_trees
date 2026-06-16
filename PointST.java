import edu.princeton.cs.algs4.Point2D;
import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.RectHV;
import edu.princeton.cs.algs4.RedBlackBST;

public class PointST<Value> {

    //  instance variable, implement ST using RedBlackBST
    private RedBlackBST<Point2D, Value> bst;

    //  construct an empty symbol table of points
    public PointST() {
        bst = new RedBlackBST<>();
    }

    //  is the symbol table empty?
    public boolean isEmpty() {
        return bst.isEmpty();
    }

    //  number of points
    public int size() {
        return bst.size();
    }

    //  associate the value val with point p
    public void put(Point2D p, Value val) {
        if (val == null || p == null) {
            throw new IllegalArgumentException("Argument cannot be null.");
        }

        //  p acts as key; replace old val with val if p already maps to an
        //  old val
        bst.put(p, val);
    }

    //  value associated with point p
    public Value get(Point2D p) {
        if (p == null) {
            throw new IllegalArgumentException("Key cannot be null.");
        }

        return bst.get(p);
    }

    //  does the symbol table contain point p?
    public boolean contains(Point2D p) {
        if (p == null) {
            throw new IllegalArgumentException("Key cannot be null.");
        }

        return bst.contains(p);
    }

    //  all points in the symbol table
    public Iterable<Point2D> points() {
        return bst.keys();
    }

    //  all points that are inside the rectangle (or on the boundary)
    public Iterable<Point2D> range(RectHV rect) {
        if (rect == null) {
            throw new IllegalArgumentException("Argument cannot be null.");
        }

        //  avoids pruning by BST ordering
        Queue<Point2D> within = new Queue<>();
        Iterable<Point2D> allKeys = points();
        for (Point2D point : allKeys) {
            if (rect.contains(point)) within.enqueue(point);
        }

        return within;
    }

    //  a nearest neighbor of point p; null if the symbol table is empty
    public Point2D nearest(Point2D p) {
        if (p == null) {
            throw new IllegalArgumentException("Point cannot be null.");
        }
        else if (isEmpty()) return null;

        Point2D champion = null;
        Iterable<Point2D> allKeys = points();
        for (Point2D point : allKeys) {
            double distSqPoint = p.distanceSquaredTo(point);
            if (champion == null ||
                    distSqPoint < p.distanceSquaredTo(champion)) {
                champion = point;
            }
        }

        return champion;
    }

    //  unit testing (optional)
    public static void main(String[] args) {
    }

}
