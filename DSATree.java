public class DSATree {
    public static class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;

        public TreeNode(int data) {
            this.data = data;
        }

        public int getData() {
            return data;
        }

        public TreeNode getLeft() {
            return left;
        }

        public TreeNode getRight() {
            return right;
        }
    }

    public static class Traversal {
        public void inOrder(TreeNode root) {
            if (root == null) {
                return;
            }
            inOrder(root.left);
            System.out.print(root.data + "-->");
            inOrder(root.right);
        }

        public void preOrder(TreeNode root) {
            if (root == null) {
                return;
            }
            System.out.print(root.data + "-->");
            preOrder(root.left);
            preOrder(root.right);
        }

        public void postOrder(TreeNode root) {
            if (root == null) {
                return;
            }
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.data + "-->");
        }
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        Traversal traversal = new Traversal();

        System.out.print("In-order: ");
        traversal.inOrder(root);
        System.out.println();

        System.out.print("Pre-order: ");
        traversal.preOrder(root);
        System.out.println();

        System.out.print("Post-order: ");
        traversal.postOrder(root);
        System.out.println();
    }
}
