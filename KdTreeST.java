import edu.princeton.cs.algs4.Point2D;
import edu.princeton.cs.algs4.Queue;
import edu.princeton.cs.algs4.RectHV;

public class KdTreeST<Value> {

    //  splits along x
    private static final boolean VERTICAL = true;

    //  splits along y
    private static final boolean HORIZONTAL = false;

    //  number of points stored in tree
    private int n;

    //  instance variable for tree's root node
    private Node root;

    private class Node {

        //  key
        private Point2D point;

        //  key's corresponding value
        private Value val;

        //  reference to left ("<") child node
        private Node left;

        //  reference to right (">=") child node
        private Node right;

        //  axis-aligned rectangle containing points in given subtree
        private RectHV rect;

        //  constructor for Node
        Node(Point2D point, Value val, RectHV rect) {
            this.point = point;
            this.val = val;
            this.rect = rect;
        }
    }

    //  construct an empty symbol table of points
    public KdTreeST() {
        n = 0;
        root = null;
    }

    //  is the symbol table empty?
    public boolean isEmpty() {
        return n == 0;
    }

    //  number of points
    public int size() {
        return n;
    }


    //  associate the value val with point p
    public void put(Point2D p, Value val) {
        if (val == null || p == null) {
            throw new IllegalArgumentException("Argument cannot be null.");
        }

        root = put(p, val, root, VERTICAL,
                   Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY,
                   Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY);
    }

    //  put helper method
    private Node put(Point2D p, Value val, Node node, boolean orientation,
                     double xmin, double ymin, double xmax, double ymax) {
        if (node == null) {
            n++;
            return new Node(p, val, new RectHV(xmin, ymin, xmax, ymax));
        }

        Point2D currentP = node.point;

        //  update value if point is same
        if (currentP.equals(p)) {
            node.val = val;
            return node;
        }


        //  recursive comparison for when comparing x-coords
        if (orientation == VERTICAL) {
            if (p.x() < currentP.x()) node.left = put(p, val, node.left,
                                                      HORIZONTAL, xmin, ymin,
                                                      currentP.x(), ymax);
            else node.right = put(p, val, node.right, HORIZONTAL, currentP.x(),
                                  ymin, xmax, ymax);
        }

        //  recursive comparison when y-coords
        else {
            if (p.y() < currentP.y()) node.left = put(p, val, node.left,
                                                      VERTICAL, xmin, ymin,
                                                      xmax, currentP.y());
            else node.right = put(p, val, node.right, VERTICAL, xmin,
                                  currentP.y(), xmax, ymax);
        }

        return node;
    }


    //  value associated with point p
    public Value get(Point2D p) {
        if (p == null) {
            throw new IllegalArgumentException("Argument is null.");
        }
        return get(p, VERTICAL, root);
    }

    //  get helper method
    private Value get(Point2D p, boolean orientation, Node node) {
        if (node == null) return null;

        Point2D currentP = node.point;

        //  match
        if (currentP.equals(p)) return node.val;

        if ((orientation == VERTICAL && p.x() < node.point.x())
                || (orientation == HORIZONTAL && p.y() < node.point.y()))
            return get(p, !orientation, node.left);
        else return get(p, !orientation, node.right);
    }


    //  does the symbol table contain point p?
    public boolean contains(Point2D p) {
        if (p == null) {
            throw new IllegalArgumentException("Argument is null.");
        }

        return get(p) != null;
    }

    //  all points in the symbol table in level order
    public Iterable<Point2D> points() {
        Queue<Node> nodes = new Queue<>();
        Queue<Point2D> allKeys = new Queue<>();

        if (root != null) nodes.enqueue(root);

        while (!nodes.isEmpty()) {
            Node current = nodes.dequeue();
            allKeys.enqueue(current.point);
            if (current.left != null) nodes.enqueue(current.left);
            if (current.right != null) nodes.enqueue(current.right);
        }

        return allKeys;
    }

    //  all points that are inside the rectangle (or on the boundary)
    public Iterable<Point2D> range(RectHV rect) {
        if (rect == null) {
            throw new IllegalArgumentException("Argument is null.");
        }

        Queue<Point2D> within = new Queue<>();
        range(root, rect, within);

        return within;
    }

    //  range helper method
    private void range(Node current, RectHV rect, Queue<Point2D> within) {
        if (current == null) return;

        //  skip subtree if its associated rect does not intersect query
        if (!rect.intersects(current.rect)) return;
        if (rect.contains(current.point)) within.enqueue(current.point);

        //  recursively updates queue
        range(current.left, rect, within);
        range(current.right, rect, within);
    }


    //  a nearest neighbor of point p; null if the symbol table is empty
    public Point2D nearest(Point2D p) {
        if (p == null) {
            throw new IllegalArgumentException("Argument is null.");
        }
        if (isEmpty()) return null;
        return nearest(p, root.point, VERTICAL, root);
    }

    //  nearest helper method
    private Point2D nearest(Point2D query, Point2D champion,
                            boolean orientation, Node current) {
        if (current == null) return champion;

        //  skip if current node's rect does not contain closer point
        double currentRectDistSq = current.rect.distanceSquaredTo(query);
        if (currentRectDistSq >= champion.distanceSquaredTo(query))
            return champion;

        //  then also check node's point itself
        double currentPointDistSq = current.point.distanceSquaredTo(query);
        if (currentPointDistSq < champion.distanceSquaredTo(query))
            champion = current.point;

        //  explore whichever tree on same side of line as query point
        Node a;
        Node b;
        if ((orientation == VERTICAL && query.x() < current.point.x()) ||
                (orientation == HORIZONTAL && query.y() < current.point.y())) {
            a = current.left;
            b = current.right;
        }
        else {
            a = current.right;
            b = current.left;
        }


        //  check both subtrees
        champion = nearest(query, champion, !orientation, a);
        champion = nearest(query, champion, !orientation, b);

        return champion;
    }


    //  unit testing (optional)
    public static void main(String[] args) {
    }

}
