package com.kingshuk.corejava.algorithms.trees;


public class BinarySearchTree {
    private BSTNode root;
    private int height;
    private int depth;

    public BSTNode insertRecursive(BSTNode givenRoot, int value) {
        if (root == null || givenRoot == null) {
            BSTNode bstNode = new BSTNode(value);

            if (root == null) {
                root = bstNode;
            }

            return bstNode;

        }

        if (value < givenRoot.getData()) {
            givenRoot.setLeft(insertRecursive(givenRoot.getLeft(), value));
        } else {
            givenRoot.setRight(insertRecursive(givenRoot.getRight(), value));
        }

        return givenRoot;
    }

    public void inOrderTraversal(BSTNode node){
        if(node !=null){
            inOrderTraversal(node.getLeft());
            System.out.println(" "+ node.getData());
            inOrderTraversal(node.getRight());
        }
    }

    public void preOrderTraversal(BSTNode node){
        if(node !=null){
            System.out.println(" "+ node.getData());
            preOrderTraversal(node.getLeft());
            preOrderTraversal(node.getRight());
        }
    }

    public void postOrderTraversal(BSTNode node){
        if(node !=null){
            postOrderTraversal(node.getLeft());
            postOrderTraversal(node.getRight());
            System.out.println(" "+ node.getData());
        }
    }

    public int findMaxOfBinaryTree(BSTNode root){
        int max = -1;

        if(root != null){
            int lMax = findMaxOfBinaryTree(root.getLeft());
            int rMax = findMaxOfBinaryTree(root.getRight());

            max = Math.max(Math.max(lMax, rMax), root.getData());
        }

        return max;
    }

    public void printTree(BSTNode root) {
        printTreeHelper(root, "", true);
    }

    private void printTreeHelper(BSTNode node, String prefix, boolean isTail) {
        if (node == null) return;

        // Print current node with dynamic branch symbols
        System.out.println(prefix + (isTail ? "└── " : "├── ") + node.getData());

        // Prepare prefixes for children
        String childPrefix = prefix + (isTail ? "    " : "│   ");

        // If both children exist, left is not the tail, right is the tail
        if (node.getLeft() != null && node.getRight() != null) {
            printTreeHelper(node.getLeft(), childPrefix, false);
            printTreeHelper(node.getRight(), childPrefix, true);
        } else if (node.getLeft() != null) {
            printTreeHelper(node.getLeft(), childPrefix, true);
        } else if (node.getRight() != null) {
            printTreeHelper(node.getRight(), childPrefix, true);
        }
    }
}
