import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTreeTest {

    @Test
    void insert() {
        Node node = new Node();
        node.data = "Homework";
        node.right = null;
        node.left = null;
        String data = "dog";

        BinarySearchTree tree = new BinarySearchTree();
        if(node == null){
            tree.CreateNode(data);
        }
        else{
            if(data.length()<=node.data.length()){
                node.left = tree.insert(node.left,data);
            } else if(data.length()>=node.data.length()){
                node.right = tree.insert(node.right,data);
            }
        }
        assertEquals(node.left,tree.insert(node.left,data));
    }

    @Test
    void recursiveSearch() {
        BinarySearchTree tree = new BinarySearchTree();
        Node root = null;
        for (String word : new String[]{"dog", "house", "about"}) {
            root = tree.insert(root, word);
        }
        assertTrue(tree.recursiveSearch(root, new String("house")));
        assertFalse(tree.recursiveSearch(root, "cat"));
    }
}
