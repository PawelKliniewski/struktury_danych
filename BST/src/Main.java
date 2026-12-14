import java.io.File;
import java.io.IOException;
import java.util.Random;

void main() throws IOException {
    Random random = new Random();

    int n = 20;
    BST bst = new BST();
    int keyToDelete = -1;

    for (int i = 0; i < n; i++) {
        int val = random.nextInt(101);
        bst.insert(val);
        if (i == 0) {
            keyToDelete = val; // pierwszy wstawiony klucz (korzen)
        }
    }

    System.out.print("In-order przed usunieciem: ");
    ///bst.printInOrder();
    System.out.println("Minimum: " + bst.findMin() + ", Maksimum: " + bst.findMax());
    System.out.println("Czy zawiera " + keyToDelete + "? " + bst.contains(keyToDelete));

    TreeDrawer.drawBST(bst, new File("bst_before.png"));

    System.out.println("Usuwany klucz: " + keyToDelete);
    bst.delete(keyToDelete);

    System.out.print("In-order po usunieciu: ");
    ///bst.printInOrder();
    System.out.println("Czy zawiera " + keyToDelete + "? " + bst.contains(keyToDelete));

    TreeDrawer.drawBST(bst, new File("bst_after.png"));
}