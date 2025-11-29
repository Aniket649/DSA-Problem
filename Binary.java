import java.util.*;

public class Binary {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree {
        static int idx = -1;

        public static Node buildTree(int nodes[]) {
            idx++;
            if (nodes[idx] == -1) {
                return null;
            }
            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);
            return newNode;
        }
    }

    // inorder tree
    public static void inorder(Node root) {
        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");
        inorder(root.left);
        inorder(root.right);
    }

    // postorder tree
    public static void postorder(Node root) {
        if (root == null) {
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

    // levelorder tree
    public static void levelorder(Node root) {
        if (root == null) {
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while (!q.isEmpty()) {
            Node currNode = q.remove();
            if (currNode == null) {
                System.out.println();
                if (q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }

            } else {
                System.out.print(currNode.data + " ");
                if (currNode.left != null) {
                    q.add(currNode.left);
                }
                if (currNode.right != null) {
                    q.add(currNode.left);
                }
            }
        }
    }

    // count of tree
    public static int countofNodes(Node root) {
        if (root == null) {
            return 0;
        }
        int leftNodes = countofNodes(root.left);
        int rightNodes = countofNodes(root.right);

        return leftNodes + rightNodes + 1;
    }

    // sum of tree
    public static int sumofNodes(Node root) {
        if (root == null) {
            return 0;
        }
        int leftSum = sumofNodes(root.left);
        int rightSum = sumofNodes(root.right);

        return leftSum + rightSum + root.data;
    }

    // height of tree
    public static int height(Node root) {
        if (root == null) {
            return 0;
        }
        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        int myHeight = Math.max(leftHeight, rightHeight) + 1;
        return myHeight;

    }

    // Diameter of tree
    public static int diameter1(Node root) {
        if (root == null) {
            return 0;
        }
        int diam1 = diameter1(root.left);
        int diam2 = diameter1(root.right);
        int diam3 = height(root.left) + height(root.right) + 1;

        return Math.max(diam3, Math.max(diam1, diam2));
    }


    //Diameter and height
   static class TreeInfo{
    int ht;
    int diam;

    TreeInfo(int ht, int  diam){
        this.ht=ht;
        this.diam=diam;
    }
    public static TreeInfo diameter(Node root){
        if(root == null){
           return new TreeInfo(0,0);
        }
        
        TreeInfo left = diameter(root.left);
        TreeInfo right = diameter(root.right);
         
        int myHeight = Math.max(left.ht,right.ht)+1;
        int diam1= left.diam;
        int diam2= right.diam;
        int diam3= left.ht + right.ht+1;

        int mydiam= Math.max(Math.max(diam1,diam2),diam3);
        TreeInfo myInfo =new TreeInfo(myHeight,mydiam);
        return myInfo;
    }                                                      
    }
       public static void main(String args[]) {
        int nodes[] = { 1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1 };
        BinaryTree tree = new BinaryTree();

        Node root = tree.buildTree(nodes);

        System.out.println(diameter2(root).diam);
    }
}

