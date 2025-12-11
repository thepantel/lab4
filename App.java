import java.util.LinkedList;
import java.util.Queue;

public class App {
    
    static class TreeNode {
        int data;
        TreeNode left;
        TreeNode right;
        
        TreeNode(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    
    static class BinaryTreeTraversal {
        public void preOrder(TreeNode root) {
            if (root != null) {
                System.out.print(root.data + " ");
                preOrder(root.left);
                preOrder(root.right);
            }
        }
        
        public void inOrder(TreeNode root) {
            if (root != null) {
                inOrder(root.left);
                System.out.print(root.data + " ");
                inOrder(root.right);
            }
        }
        
        public void postOrder(TreeNode root) {
            if (root != null) {
                postOrder(root.left);
                postOrder(root.right);
                System.out.print(root.data + " ");
            }
        }
        
        public void levelOrder(TreeNode root) {
            if (root == null) return;
            
            Queue<TreeNode> queue = new LinkedList<>();
            queue.add(root);
            
            while (!queue.isEmpty()) {
                TreeNode current = queue.poll();
                System.out.print(current.data + " ");
                
                if (current.left != null) {
                    queue.add(current.left);
                }
                if (current.right != null) {
                    queue.add(current.right);
                }
            }
        }
        
        public int height(TreeNode root) {
            if (root == null) {
                return 0;
            }
            return 1 + Math.max(height(root.left), height(root.right));
        }
    }
    
    static class FullBinaryTree {
        TreeNode root;
        
        public void buildFullTree() {
            root = new TreeNode(1);
            root.left = new TreeNode(2);
            root.right = new TreeNode(3);
            root.left.left = new TreeNode(4);
            root.left.right = new TreeNode(5);
            root.right.left = new TreeNode(6);
            root.right.right = new TreeNode(7);
            
            root.left.left.left = new TreeNode(8);
            root.left.left.right = new TreeNode(9);
        }
        
        public boolean isFull(TreeNode node) {
            if (node == null) {
                return true;
            }
            
            if (node.left == null && node.right == null) {
                return true;
            }
            if (node.left != null && node.right != null) {
                return isFull(node.left) && isFull(node.right);
            }
            
            return false;
        }
    }
    
    static class BinarySearchTree {
        TreeNode root;
        
        public void insert(int data) {
            root = insertRec(root, data);
        }
        
        private TreeNode insertRec(TreeNode root, int data) {
            if (root == null) {
                root = new TreeNode(data);
                return root;
            }
            
            if (data < root.data) {
                root.left = insertRec(root.left, data);
            } else if (data > root.data) {
                root.right = insertRec(root.right, data);
            }
            
            return root;
        }
        
        public void buildFromArray(int[] arr) {
            for (int value : arr) {
                insert(value);
            }
        }
        
        public TreeNode search(int key) {
            return searchRec(root, key);
        }
        
        private TreeNode searchRec(TreeNode root, int key) {
            if (root == null || root.data == key) {
                return root;
            }
            
            if (key < root.data) {
                return searchRec(root.left, key);
            }
            
            return searchRec(root.right, key);
        }
    }
    
    static class BalancedBinaryTree {
        TreeNode root;
        
        public void buildBalancedTree(int[] sortedArray) {
            root = buildBalancedTreeRec(sortedArray, 0, sortedArray.length - 1);
        }
        
        private TreeNode buildBalancedTreeRec(int[] arr, int start, int end) {
            if (start > end) {
                return null;
            }
            
            int mid = (start + end) / 2;
            TreeNode node = new TreeNode(arr[mid]);
            
            node.left = buildBalancedTreeRec(arr, start, mid - 1);
            node.right = buildBalancedTreeRec(arr, mid + 1, end);
            
            return node;
        }
        
        public boolean isBalanced(TreeNode root) {
            return checkBalance(root) != -1;
        }
        
        private int checkBalance(TreeNode node) {
            if (node == null) {
                return 0;
            }
            
            int leftHeight = checkBalance(node.left);
            if (leftHeight == -1) return -1;
            
            int rightHeight = checkBalance(node.right);
            if (rightHeight == -1) return -1;
            
            if (Math.abs(leftHeight - rightHeight) > 1) {
                return -1;
            }
            
            return Math.max(leftHeight, rightHeight) + 1;
        }
    }
    
    static class LevelOrderTree {
        TreeNode root;
        
        public void insert(int data) {
            TreeNode newNode = new TreeNode(data);
            
            if (root == null) {
                root = newNode;
                return;
            }
            
            Queue<TreeNode> queue = new LinkedList<>();
            queue.add(root);
            
            while (!queue.isEmpty()) {
                TreeNode current = queue.poll();
                
                if (current.left == null) {
                    current.left = newNode;
                    break;
                } else {
                    queue.add(current.left);
                }
                
                if (current.right == null) {
                    current.right = newNode;
                    break;
                } else {
                    queue.add(current.right);
                }
            }
        }
        
        public void delete(int key) {
            if (root == null) {
                return;
            }
            
            if (root.left == null && root.right == null) {
                if (root.data == key) {
                    root = null;
                }
                return;
            }
            
            Queue<TreeNode> queue = new LinkedList<>();
            queue.add(root);
            
            TreeNode keyNode = null;
            TreeNode deepest = null;
            TreeNode parentOfDeepest = null;
            
            while (!queue.isEmpty()) {
                deepest = queue.poll();
                
                if (deepest.data == key) {
                    keyNode = deepest;
                }
                
                if (deepest.left != null) {
                    parentOfDeepest = deepest;
                    queue.add(deepest.left);
                }
                
                if (deepest.right != null) {
                    parentOfDeepest = deepest;
                    queue.add(deepest.right);
                }
            }
            
            if (keyNode != null && deepest != null) {
                keyNode.data = deepest.data;
                if (parentOfDeepest != null) {
                    if (parentOfDeepest.right == deepest) {
                        parentOfDeepest.right = null;
                    } else {
                        parentOfDeepest.left = null;
                    }
                }
            }
        }
        
        private TreeNode findDeepestRightNode(TreeNode root) {
            if (root == null) return null;
            
            Queue<TreeNode> queue = new LinkedList<>();
            queue.add(root);
            TreeNode deepest = null;
            
            while (!queue.isEmpty()) {
                deepest = queue.poll();
                
                if (deepest.right != null) {
                    queue.add(deepest.right);
                } else if (deepest.left != null) {
                    queue.add(deepest.left);
                }
            }
            
            return deepest;
        }
    }
    
    public static void main(String[] args) {
        System.out.println("Базовые методы обхода дерева\n");
        
        BinaryTreeTraversal traversal = new BinaryTreeTraversal();
        TreeNode demoTree = createDemoTree();
        
        System.out.print("Pre-order обход: ");
        traversal.preOrder(demoTree);
        System.out.println();
        
        System.out.print("In-order обход: ");
        traversal.inOrder(demoTree);
        System.out.println();
        
        System.out.print("Post-order обход: ");
        traversal.postOrder(demoTree);
        System.out.println();
        
        System.out.print("Level-order обход: ");
        traversal.levelOrder(demoTree);
        System.out.println();
        
        System.out.println("Высота дерева: " + traversal.height(demoTree));
        
        System.out.println("\nПолное бинарное дерево\n");
        
        FullBinaryTree fullTree = new FullBinaryTree();
        fullTree.buildFullTree();
        
        System.out.print("Level-order обход полного дерева: ");
        traversal.levelOrder(fullTree.root);
        System.out.println();
        
        System.out.println("Является ли дерево полным: " + fullTree.isFull(fullTree.root));
        
        System.out.println("\nБинарное дерево поиска (BST)\n");
        
        BinarySearchTree bst = new BinarySearchTree();
        int[] bstArray = {50, 30, 70, 20, 40, 60, 80};
        bst.buildFromArray(bstArray);
        
        System.out.print("In-order обход BST: ");
        traversal.inOrder(bst.root);
        System.out.println();
        
        int searchKey = 40;
        TreeNode found = bst.search(searchKey);
        System.out.println("Поиск элемента " + searchKey + ": " + (found != null ? "Найден" : "Не найден"));
        
        System.out.println("\nСбалансированное дерево\n");
        
        BalancedBinaryTree balancedTree = new BalancedBinaryTree();
        int[] sortedArray = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        balancedTree.buildBalancedTree(sortedArray);
        
        System.out.print("Level-order обход сбалансированного дерева: ");
        traversal.levelOrder(balancedTree.root);
        System.out.println();
        
        System.out.println("Является ли дерево сбалансированным: " + balancedTree.isBalanced(balancedTree.root));
        
        System.out.println("\nБинарное дерево с вставкой по уровню\n");
        
        LevelOrderTree levelTree = new LevelOrderTree();
        int[] levelArray = {10, 20, 30, 40, 50, 60, 70};
        
        for (int value : levelArray) {
            levelTree.insert(value);
        }
        
        System.out.print("Level-order обход дерева с вставкой по уровню: ");
        traversal.levelOrder(levelTree.root);
        System.out.println();
        
        System.out.println("Удаляем элемент 20");
        levelTree.delete(20);
        
        System.out.print("Level-order обход после удаления: ");
        traversal.levelOrder(levelTree.root);
        System.out.println();
        
        System.out.println("\n Сравнительный анализ\n");
        
        System.out.println("1. BST оптимален для поиска и сортировки");
        System.out.println("2. Сбалансированные деревья обеспечивают O(log n) для всех операций");
        System.out.println("3. Вставка по уровню проста, но не сохраняет свойства BST");
        System.out.println("4. Полные деревья эффективно используют память");
    }
    
    private static TreeNode createDemoTree() {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);
        return root;
    }
}