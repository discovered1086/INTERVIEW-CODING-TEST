import com.kingshuk.corejava.algorithms.trees.BSTNode;
import com.kingshuk.corejava.algorithms.trees.BinarySearchTree;

void main(){
    BinarySearchTree bstTree = new BinarySearchTree();

    BSTNode rootNode = bstTree.insertRecursive(null, 10);
    BSTNode bstNode = bstTree.insertRecursive(rootNode, 15);
    bstNode = bstTree.insertRecursive(bstNode, 9);
    bstNode = bstTree.insertRecursive(bstNode, 12);
    bstNode = bstTree.insertRecursive(bstNode, 60);
    bstNode = bstTree.insertRecursive(bstNode, 24);
    bstTree.insertRecursive(bstNode, 6);

    bstTree.printTree(rootNode);

//    bstTree.inOrderTraversal(rootNode);

//    bstTree.preOrderTraversal(rootNode);

    IO.println("Max element: "+ bstTree.findMaxOfBinaryTree(rootNode));
}
