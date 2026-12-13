import java.util.ArrayList;

class AVLTree<E extends Comparable<E>> extends BST<E> {

    /** Creates an empty AVL tree. */
    public AVLTree() {
    }

    /** Creates an AVL tree from an array, inserting the elements in order. */
    public AVLTree(E[] objects) {
        super(objects);
    }

    @Override
    protected AVLTreeNode<E> createNewNode(E e) {
        return new AVLTreeNode<>(e);
    }

    /** Inserts like a BST, then rebalances along the path back to the root. */
    @Override
    public boolean insert(E e) {
        boolean successful = super.insert(e);
        if (!successful) {
            return false;
        }
        balancePath(e);
        return true;
    }

    /** BST.delete does the removal; this rebalances the affected path. */
    @Override
    protected void afterDelete(TreeNode<E> changedParent) {
        if (changedParent != null) {
            balancePath(changedParent.element);
        }
    }

    // ---------------------------------------------------------------- balance

    /** Recomputes a node's height from its children. */
    private void updateHeight(AVLTreeNode<E> node) {
        if (node.left == null && node.right == null) {
            node.height = 0;
        } else if (node.left == null) {
            node.height = 1 + ((AVLTreeNode<E>) node.right).height;
        } else if (node.right == null) {
            node.height = 1 + ((AVLTreeNode<E>) node.left).height;
        } else {
            node.height = 1 + Math.max(((AVLTreeNode<E>) node.right).height,
                    ((AVLTreeNode<E>) node.left).height);
        }
    }

    /**
     * Walks the path from the node holding e back up to the root, fixing heights
     * and rotating.
     */
    private void balancePath(E e) {
        ArrayList<TreeNode<E>> path = path(e);
        for (int i = path.size() - 1; i >= 0; i--) {
            AVLTreeNode<E> a = (AVLTreeNode<E>) path.get(i);
            updateHeight(a);
            AVLTreeNode<E> parentOfA = (a == root) ? null : (AVLTreeNode<E>) path.get(i - 1);

            switch (balanceFactor(a)) {
                case -2:
                    if (balanceFactor((AVLTreeNode<E>) a.left) <= 0) {
                        balanceLL(a, parentOfA); // left-left
                    } else {
                        balanceLR(a, parentOfA); // left-right
                    }
                    break;
                case +2:
                    if (balanceFactor((AVLTreeNode<E>) a.right) >= 0) {
                        balanceRR(a, parentOfA); // right-right
                    } else {
                        balanceRL(a, parentOfA); // right-left
                    }
                    break;
                default:
                    break; // -1, 0, +1 are fine
            }
        }
    }

    /** Balance factor = height(right) - height(left). Must be -1, 0 or +1. */
    private int balanceFactor(AVLTreeNode<E> node) {
        if (node.right == null) {
            return -node.height;
        } else if (node.left == null) {
            return +node.height;
        } else {
            return ((AVLTreeNode<E>) node.right).height - ((AVLTreeNode<E>) node.left).height;
        }
    }

    /** Points the parent (or root) at the new top of a rotated subtree. */
    private void reconnect(AVLTreeNode<E> oldTop, AVLTreeNode<E> newTop, AVLTreeNode<E> parentOfOldTop) {
        if (oldTop == root) {
            root = newTop;
        } else if (parentOfOldTop.left == oldTop) {
            parentOfOldTop.left = newTop;
        } else {
            parentOfOldTop.right = newTop;
        }
    }

    /** LL: a's left child b becomes the top; rotate right. */
    private void balanceLL(AVLTreeNode<E> a, AVLTreeNode<E> parentOfA) {
        AVLTreeNode<E> b = (AVLTreeNode<E>) a.left;
        reconnect(a, b, parentOfA);
        a.left = b.right;
        b.right = a;
        updateHeight(a);
        updateHeight(b);
    }

    /** LR: a's left child b has a right child c; c becomes the top. */
    private void balanceLR(AVLTreeNode<E> a, AVLTreeNode<E> parentOfA) {
        AVLTreeNode<E> b = (AVLTreeNode<E>) a.left;
        AVLTreeNode<E> c = (AVLTreeNode<E>) b.right;
        reconnect(a, c, parentOfA);
        a.left = c.right;
        b.right = c.left;
        c.left = b;
        c.right = a;
        updateHeight(a);
        updateHeight(b);
        updateHeight(c);
    }

    /** RR: a's right child b becomes the top; rotate left. */
    private void balanceRR(AVLTreeNode<E> a, AVLTreeNode<E> parentOfA) {
        AVLTreeNode<E> b = (AVLTreeNode<E>) a.right;
        reconnect(a, b, parentOfA);
        a.right = b.left;
        b.left = a;
        updateHeight(a);
        updateHeight(b);
    }

    /** RL: a's right child b has a left child c; c becomes the top. */
    private void balanceRL(AVLTreeNode<E> a, AVLTreeNode<E> parentOfA) {
        AVLTreeNode<E> b = (AVLTreeNode<E>) a.right;
        AVLTreeNode<E> c = (AVLTreeNode<E>) b.left;
        reconnect(a, c, parentOfA);
        a.right = c.left;
        b.left = c.right;
        c.left = a;
        c.right = b;
        updateHeight(a);
        updateHeight(b);
        updateHeight(c);
    }

    // -------------------------------------------------------------------- node

    /** A tree node that also remembers its height. A leaf has height 0. */
    public static class AVLTreeNode<E> extends BST.TreeNode<E> {
        protected int height = 0;

        public AVLTreeNode(E e) {
            super(e);
        }
    }
}

class Checker<E extends Comparable<E>> {

    private final BST<E> tree;

    public Checker(BST<E> tree) {
        this.tree = tree;
    }

    public boolean isBalanced() {
        return isBalanced(tree.getRoot());
    }

    private boolean isBalanced(BST.TreeNode<E> node) {
        if (node == null) {
            return true;
        }
        if (Math.abs(height(node.left) - height(node.right)) > 1) {
            return false;
        }
        return isBalanced(node.left) && isBalanced(node.right);
    }

    private int height(BST.TreeNode<E> node) {
        if (node == null) {
            return -1;
        }
        return 1 + Math.max(height(node.left), height(node.right));
    }
}

public class Exercise26_02_Giyash {
    public static void main(String[] args) {
        Integer[] values = { 50, 30, 70, 20, 40, 60, 80, 10 };
        Integer[] sorted = { 10, 20, 30, 40, 50, 60, 70, 80 };
        Integer[] vShape = { 50, 40, 30, 20, 60, 70, 80 };

        System.out.println("AVLTree, 26.1 order:   "
                + new Checker<>(new AVLTree<>(values)).isBalanced() + "   (expected true)");
        System.out.println("AVLTree, sorted order: "
                + new Checker<>(new AVLTree<>(sorted)).isBalanced() + "   (expected true)");
        System.out.println("BST, sorted order:     "
                + new Checker<>(new BST<>(sorted)).isBalanced() + "   (expected false)");
        System.out.println("BST, V shape:          "
                + new Checker<>(new BST<>(vShape)).isBalanced() + "   (expected false)");
    }
}
