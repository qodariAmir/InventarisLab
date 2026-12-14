package InventarisLab;
import java.io.Serializable;

public class Node implements Serializable {

    private static final long serialVersionUID = 1L;
    Barang data;
    Node left;
    Node right;

    // Constructor
    public Node(Barang data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}
