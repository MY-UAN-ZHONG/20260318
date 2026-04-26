// 定義二元樹節點結構 [cite: 545]
class TreeNode {
    char key;
    TreeNode left, right;

    public TreeNode(char item) {
        key = item;
        left = right = null;
    }
}

public class Assignment2 {
    TreeNode root;

    // 1. Preorder Traversal (根 -> 左 -> 右) [cite: 594]
    void printPreorder(TreeNode node) {
        if (node == null) return;
        System.out.print(node.key + " ");
        printPreorder(node.left);
        printPreorder(node.right);
    }

    // 2. Inorder Traversal (左 -> 根 -> 右) [cite: 604-605]
    void printInorder(TreeNode node) {
        if (node == null) return;
        printInorder(node.left);
        System.out.print(node.key + " ");
        printInorder(node.right);
    }

    // 3. Postorder Traversal (左 -> 右 -> 根) [cite: 616-617]
    void printPostorder(TreeNode node) {
        if (node == null) return;
        printPostorder(node.left);
        printPostorder(node.right);
        System.out.print(node.key + " ");
    }

    // 計算樹的高度 (Height) [cite: 531-532]
    int getHeight(TreeNode node) {
        if (node == null) return -1; // 依照投影片定義，單一節點深度為0 [cite: 524]
        return 1 + Math.max(getHeight(node.left), getHeight(node.right));
    }

    public static void main(String[] args) {
        Assignment2 tree = new Assignment2();

        // 建立投影片第 21 頁的範例二元樹 
        tree.root = new TreeNode('A');
        tree.root.left = new TreeNode('B');
        tree.root.right = new TreeNode('C');
        tree.root.left.left = new TreeNode('D');
        tree.root.left.right = new TreeNode('E');
        tree.root.right.left = new TreeNode('F');
        tree.root.right.right = new TreeNode('G');

        System.out.println("=== Assignment 2: Rooted Tree & Binary Tree ===");
        System.out.println("Tree Height (高度): " + tree.getHeight(tree.root));

        System.out.print("\nPreorder Traversal: ");
        tree.printPreorder(tree.root);

        System.out.print("\nInorder Traversal: ");
        tree.printInorder(tree.root);

        System.out.print("\nPostorder Traversal: ");
        tree.printPostorder(tree.root);

        System.out.println("\n\n--- Time Complexity Analysis ---");
        System.out.println("Each node is visited exactly once: O(V)");
        System.out.println("V = number of vertices [cite: 593]");
        System.out.println("===============================================");
    }
}