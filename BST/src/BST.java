
public class BST {
    private Node root;

    public Node getRoot() {
        return root;
    }

    public BST() {
        this.root = null;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public Node insertRec(Node current, int key) {
        //warunek stopu
        if (current == null) {
            return new Node(key);
        }
        if (key < current.key) {
            current.left = insertRec(current.left, key);
        }
        if (key > current.key) {
            current.right = insertRec(current.right, key);
        }
        return current;
    }

    public void insert(int v) {
        root = insertRec(root, v);
    }

    public boolean contains(int key) {
        return search(key) != null;
    }
    public Node searchRec(Node current, int key){
        if(current == null){
            return null;
        }
        if(current.key == key){
            return current;
        }
        if(current.key < key){
            return searchRec(current.right, key);
        }
        else{
            return searchRec(current.left, key);
        }
    }
    public Node search(int key){
        return searchRec(root, key);
    }

    public int findMin() {
        if (root == null) {
            throw new IllegalStateException("Drzewo jest puste");
        }
        Node current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current.key;
    }

    public int findMax() {
        if (root == null) {
            throw new IllegalStateException("Drzewo jest puste");
        }
        Node current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.key;
    }

    public void deleteMaxInLeftSubtree(){
        if(root == null){
            return;
        }


    }

    public Node deleteRec(Node current, int key) {
        if (current == null) {
            return null;
        }
        if (key < current.key) {
            current.left = deleteRec(current.left, key);
        } else if (key > current.key) {
            current.right = deleteRec(current.right, key);  //na prawo
        } else {
            // Przypadek 1 (liść) i Przypadek 2 (tylko prawe dziecko)
            if (current.left == null) {
                return current.right;
            }
            // Przypadek 2 (tylko lewe dziecko)
            if (current.right == null) {
                return current.left;
            }
            //przypadek 3
            int successorKey = findMinKey(current.left);
            current.key = successorKey;
            current.right = deleteRec(current.right, successorKey);
        }
        return current;
    }

    private int findMinKey(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node.key;
    }

    public void delete(int key) {
        root = deleteRec(root, key);
    }

    //dodatkowe funkcje
    public int sizeRec(Node current) {
        if (current == null) {
            return 0;
        }
        return 1 + sizeRec(current.left) + sizeRec(current.right);
    }

    public int heightRec(Node current) {
        if (current == null) {
            return -1;
        }
        return 1 + Math.max(heightRec(current.left), heightRec(current.right));
    }

    public int countLeavesRec(Node current) {
        if (current == null) {
            return 0;
        }
        if (current.left == null && current.right == null) {
            return 1; //to jest liść
        }
        return countLeavesRec(current.left) + countLeavesRec(current.right);
    }
    public boolean isValidBSTRec(Node current, long min, long max){
        if(current == null){
            return true;
        }
        if(current.key <= min || current.key >= max){
            return false;
        }
        return isValidBSTRec(current.left, min, current.key) && isValidBSTRec(current.right, current.key, max);
    }
    public boolean isValidBST() {
        return isValidBSTRec(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private void preOrderRec(Node current){
        if(current == null){
            return;
        }
        System.out.print(current.key + " ");
        preOrderRec(current.left);
        preOrderRec(current.right);
    }
    private void postOrderRec(Node current){
        if(current == null){
            return;
        }
        postOrderRec(current.left);
        postOrderRec(current.right);
        System.out.print(current.key + " ");
    }
    public void printPreOrder() {
        preOrderRec(root);
        System.out.println();
    }
    public void printPostOrder() {
        postOrderRec(root);
        System.out.println();
    }


}

