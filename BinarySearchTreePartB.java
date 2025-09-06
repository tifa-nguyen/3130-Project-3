/* Name:	Tiffany Nguyen
 * Course:	CMPSCI 3130
 * Title:	Project 3 - Part B
 */

import java.util.Random;

class BinarySearchTreePartB {

  // Class for node properties
	class Node {
		int key;
		Node left;
		Node right;

		public Node(int item) {
			key = item;
			left = null;
			right = null;
		}
	}

	static Node root;

  // Function to update the tree with a inserted key.
	void insert(int key) {
		root = insertItem(root, key);
	}

  // Function to insert a key.
	Node insertItem(Node root, int key)	{
		if (root == null) {
			root = new Node(key);
			return root;
		}

    if (key == root.key) {
			root.right = insertItem(root.left, key);
		}
		else if (key < root.key) {
			root.left = insertItem(root.left, key);
		}
		else if (key > root.key) {
			root.right = insertItem(root.right, key);
		}

		return root;
	}
	
	// Function to get the height of the tree.
	int getHeight(Node root) {
	  if (root == null) {
	    return 0;
	  }
	  else {
	    int l = getHeight(root.left);
	    int r = getHeight(root.right);
	    if (l > r) {
	      return (l + 1);
	    }
	    else {
	      return (r + 1);
	    }
	  }
	}

  static int randomKey() {
    Random rand = new Random();
    int min = 1;
    int max = 500;
    
    return rand.nextInt(max - min) + min;
  }

  static void printHeight(int N) {
    int[] t = new int[]{ 5, 10, 15 };
    
    for (int trees : t) {
      double totalHeight = 0;
      System.out.println("[" + N + " Keys | " + trees + " Trees]");
      
      for (int i = 0; i < trees; i++) {
        BinarySearchTreePartB bst = new BinarySearchTreePartB();
        for (int k = 0; k < N; k++) {
          bst.insert(randomKey());
        }
        
        double height = bst.getHeight(root);
        System.out.println("   [Tree " + (i + 1) + "] Height: " + (int)height);
        totalHeight += height;
      }
      
      double averageHeight = totalHeight / trees;
      
      System.out.println("\n   Average Height of " + trees + " trees: " + averageHeight + "\n");
    }
  }

	public static void main(String[] args) {
	  int[] N = new int[]{ 100, 500, 1000 };
	  
	  for (int keys : N) {
	    printHeight(keys);
	  }
	}
}