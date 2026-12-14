public class NodeAVL {
    int key;
    int bl;
    Node left;
    Node right;
    private NodeAVL(int key){
        this.key = key;
        this.bl = 0;
        this.left = null;
        this.right = null;
    }
    public int getKey() { return key; }
    public int getBl() { return bl; }
    public Node getLeft() { return left; }
    public Node getRight() { return right; }

}
