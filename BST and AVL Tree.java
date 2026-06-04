import java.util.*;

class AVLNode {
    String word;
    AVLNode left, right;
    int height;

    AVLNode(String word) {
        this.word = word;
        height = 1;
    }
}

public class AVLDictionary {

    static int height(AVLNode node) {
        return node == null ? 0 : node.height;
    }

    static int getBalance(AVLNode node) {
        return node == null ? 0 : height(node.left) - height(node.right);
    }

    static AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.left;
        AVLNode t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    static AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.right;
        AVLNode t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    static AVLNode insert(AVLNode node, String word) {
        if (node == null)
            return new AVLNode(word);

        if (word.compareTo(node.word) < 0)
            node.left = insert(node.left, word);
        else if (word.compareTo(node.word) > 0)
            node.right = insert(node.right, word);
        else
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        if (balance > 1 && word.compareTo(node.left.word) < 0)
            return rightRotate(node);

        if (balance < -1 && word.compareTo(node.right.word) > 0)
            return leftRotate(node);

        if (balance > 1 && word.compareTo(node.left.word) > 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if (balance < -1 && word.compareTo(node.right.word) < 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    static void prefixSearch(AVLNode root, String prefix) {
        if (root != null) {
            prefixSearch(root.left, prefix);
            if (root.word.startsWith(prefix))
                System.out.println(root.word);
            prefixSearch(root.right, prefix);
        }
    }

    public static void main(String[] args) {
        String[] words = {"apple","banana","cherry","date","elderberry",
                "fig","grape","honeydew","kiwi","lemon","mango","nectarine"};

        AVLNode root = null;

        for (String word : words)
            root = insert(root, word);

        System.out.println("Words with prefix 'gr':");
        prefixSearch(root, "gr");
    }
}