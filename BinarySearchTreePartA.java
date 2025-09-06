/* Name:	Tiffany Nguyen
 * Course:	CMPSCI 3130
 * Title:	Project 3 - Part A
 */

public class BinarySearchTreePartA {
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

		void insert(int key) {
			root = insertItem(root, key);
		}

		Node insertItem(Node root, int key)	{
			if (root == null) {
				root = new Node(key);
				return root;
			}

			if (key < root.key) {
				root.left = insertItem(root.left, key);
			}
			else if (key > root.key) {
				root.right = insertItem(root.right, key);
			}

			return root;
		}

		void delete(int key) {
			root = deleteItem(root, key);
		}

		Node deleteItem(Node root, int key)	{
			if (root == null) {
				return root;
			}

			if (key < root.key) {
				root.left = deleteItem(root.left, key);
			}
			else if (key > root.key) {
				root.right = deleteItem(root.right, key);
			}
			else {
			  if (root.left == null) {
			    return root.right;
			  }
			  else if (root.right == null) {
			    return root.left;
			  }
			  root.key = getSmallest(root.right);
			  root.right = deleteItem(root.right, root.key);
			}

			return root;
		}

		void inOrder(Node root)	{
			if (root != null) {
				inOrder(root.left);
				System.out.print(root.key + " ");
				inOrder(root.right);
			}
		}
		
		void preOrder(Node root) {
			if (root != null) {
				System.out.print(root.key + " ");
				preOrder(root.left);
				preOrder(root.right);
			}
		}
		
		void postOrder(Node root) {
			if (root != null) {
				postOrder(root.left);
				postOrder(root.right);
				System.out.print(root.key + " ");
			}
		}
		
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
		
		boolean search(Node root, int key) {
		  if (root == null) {
		    return false;
		  }
		  else if (root.key == key) {
		    System.out.print(root.key + " --> ");
		    return true;
		  }
		  else if (root.key < key) {
		    System.out.print(root.key + " --> ");
		    return search(root.right, key);
		  }
		  else {
		    System.out.print(root.key + " --> ");
		    return search(root.left, key);
		  }
		}
		
		int getSmallest(Node root) {
		  if (root.left == null) {
		    return root.key;
		  }
		  else {
		    return getSmallest(root.left);
		  }
		}
		
		int getLargest(Node root) {
		  if (root.right == null) {
		    return root.key;
		  }
		  else {
		    return getLargest(root.right);
		  }
		}
		
		static void traversal(BinarySearchTreePartA bst) {
		  System.out.print("     Inorder:   ");
			bst.inOrder(root);
			System.out.print("\n     Postorder: ");
			bst.postOrder(root);
			System.out.print("\n     Preorder:  ");
			bst.preOrder(root);
		}
		
		static void printSearch(BinarySearchTreePartA bst, int key){
		  if (bst.search(root, key)) {
			  System.out.println("Key Found");
			}
			else {
			  System.out.println("NIL: Key NOT Found");
			}
		}

		public static void main(String[] args) {
			BinarySearchTreePartA bst = new BinarySearchTreePartA();
		  int[] intArr = new int[]{ 30, 10, 45, 38, 20, 50, 25, 33, 8, 12 };
		  System.out.print("Integer Array:  ");
		  for (int i : intArr) {
		    System.out.print(i + " ");
		    bst.insert(i);
		  }

	    // Tree traversal
	    System.out.println("\n\nTraversals:");
	    traversal(bst);
			
			// Height of tree, smallest key in tree, and largest key in tree
			System.out.println("\nHeight of Tree: " + bst.getHeight(root));
			System.out.println("Smallest Key:   " + bst.getSmallest(root));
			System.out.println("Largest Key:   " + bst.getLargest(root));
			
			// Search tree for specific key
			System.out.println("\nSearch Tree for Keys");
			System.out.print("Key \"38\": ");
	    printSearch(bst, 38);
			
			System.out.print("Key \"9\":  ");
	    printSearch(bst, 9);
			
			// Delete key 10
			System.out.println("\nDeleting Key \"10\".");
			bst.delete(10);
			
			// Tree traversal after deleting key "10"
	    System.out.println("\nTraversals (with Key Deletion):");
			traversal(bst);
		}
}
