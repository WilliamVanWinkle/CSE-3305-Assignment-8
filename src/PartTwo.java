// Name:	William VanWinkle
// Class:	CS 3305/W02
// Term:    Fall 2024
// Instructor:  Sharon Perry
// Assignment:  8-Part-2-AVL

//HARD CODED DATA

//Write a complete test program to test if the AVLTree class in Listing 26.3 on page 972 of the Liang textbook meets all requirements of an AVL Tree.

//An AVL tree must have the following properties:
    //It is a binary search tree.
    //For each node in the tree, the height of the left subtree and the height of the right subtree differ by at most one (the balance property).

import chapter25.*;
import chapter26.*;
public class PartTwo {
    public static void main(String[] args) {
        int[] integers = {8, 26, 49, 14, 1, 20, 35};
        AVLTree avlTree = new AVLTree();

        //Iterates through array integers and inserts each integer into the AVL Tree
        for (int i = 0; i < integers.length; i++) {
            avlTree.insert(integers[i]);
        }


        System.out.print("Preorder: ");
        avlTree.preorder();
        System.out.println();

        System.out.print("Inorder: ");
        avlTree.inorder();
        System.out.println();

        System.out.print("Postorder: ");
        avlTree.postorder();
        System.out.println();

        System.out.println(" ");
        System.out.println("Balance Factors: ");

        avlTree.printBalanceFactor(avlTree.getRoot());
    }
}
