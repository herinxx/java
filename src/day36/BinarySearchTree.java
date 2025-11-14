package day36;


public	class BinarySearchTree {
	    class TreeNode {
	        int value;
	        TreeNode left, right;

	        public TreeNode(int value) {
	            this.value = value;
	            left = right = null;
	        }
	    }
	    

	    private TreeNode root;

	    public BinarySearchTree() {
	        root = null;
	    }

	    // Insert a node
	    public TreeNode insert(TreeNode root, int value) {
	        if (root == null) {
	            root = new TreeNode(value);
	            return root;
	        }

	        if (value < root.value) {
	            root.left = insert(root.left, value);
	        } else if (value > root.value) {
	            root.right = insert(root.right, value);
	        }

	        return root;
	    }

	    // Delete a node
	    public TreeNode delete(TreeNode root, int value) {
	        if (root == null) {
	            return root;
	        }

	        if (value < root.value) {
	            root.left = delete(root.left, value);
	        } else if (value > root.value) {
	            root.right = delete(root.right, value);
	        } else {
	            // Node with only one child or no child
	            if (root.left == null) {
	                return root.right;
	            } else if (root.right == null) {
	                return root.left;
	            }

	            // Node with two children: Get the inorder successor (smallest in the right subtree)
	            root.value = minValue(root.right);

	            // Delete the inorder successor
	            root.right = delete(root.right, root.value);
	        }

	        return root;
	    }

	    // Find the minimum value node in the tree
	    private int minValue(TreeNode root) {
	        int minValue = root.value;
	        while (root.left != null) {
	            minValue = root.left.value;
	            root = root.left;
	        }
	        return minValue;
	    }
	    
	 // Count the number of nodes in the BST
	   int countNodes(TreeNode root) {
	        if (root == null) {
	            return 0;
	        }
	        // Count the current node and recursively count the nodes in left and right subtrees
	        return 1 + countNodes(root.left) + countNodes(root.right);
	    }

	    private int maxValue(TreeNode root) {
	    	int maxValue = root.value;
	    	while(root.right !=null) {
	    		maxValue = root.right.value;
	    		root = root.right;
	    		}
	    	return maxValue;
	    	}

	    // Inorder traversal (left, root, right)
	    public void inorder(TreeNode root) {
	        if (root != null) {
	            inorder(root.left);
	            System.out.print(root.value + " ");
	            inorder(root.right);
	            
	        }
	    }

	    // Reverse Inorder traversal (right, root, left)
	    public void reverseInorder(TreeNode root) {
	        if (root != null) {
	            reverseInorder(root.right);
	            System.out.print(root.value + " ");
	            reverseInorder(root.left);
	        }
	    }

	    public static void main(String[] args) {
	        BinarySearchTree tree = new BinarySearchTree();

	        tree.root = tree.insert(tree.root, 50);
	        tree.root = tree.insert(tree.root, 30);
	        tree.root = tree.insert(tree.root, 20);
	        tree.root = tree.insert(tree.root, 40);
	        tree.root = tree.insert(tree.root, 70);
	        tree.root = tree.insert(tree.root, 60);
	        tree.root = tree.insert(tree.root, 80);

	        System.out.println("Inorder traversal:");
	        tree.inorder(tree.root);
	        System.out.println();

	        System.out.println("Reverse Inorder traversal:");
	        tree.reverseInorder(tree.root);
	        System.out.println();
	        

	        System.out.println("Minvalue:");
	        System.out.println(tree.minValue(tree.root));
	        
	        int nodeCount = tree.countNodes(tree.root);
	        System.out.println("Number of nodes in the BST: " + nodeCount);

	        
	        System.out.println("Maxvalue:");
	        System.out.println(tree.maxValue(tree.root));
	        

	        tree.root = tree.delete(tree.root, 20);
	        System.out.println("After deletion of 20, Inorder traversal:");
	        tree.inorder(tree.root);
	        System.out.println();
	        
	        nodeCount = tree.countNodes(tree.root);
	        System.out.println("Number of nodes after deletion: " + nodeCount);
	    }
	        
	    }
	


