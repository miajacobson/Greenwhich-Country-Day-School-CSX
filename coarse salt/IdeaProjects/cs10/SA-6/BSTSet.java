import java.security.Key;
import java.util.ArrayList;
import java.util.Iterator;

public class BSTSet<T extends Comparable<T>> implements SimpleSet<T> {
    private BST<T, Object> root = null;
    int size = 0;

    public BSTSet(){
        this.root = null;
        this.size = 0;

    }

    @Override
    public boolean add(T item) {
        if (root == null) {
            root = new BST<T, Object>(item, null);
            size +=1;
            return true;
        }
        try {
            root.find(item);
            System.out.println("cannot add an item already in Set");
            return false;

        } catch (Exception e) {
            root.insert(item, null);
            size += 1;
            return true;
        }
    }


    @Override
    public boolean remove(T item) {
        try {
            root = root.delete(item);
            size = size - 1;
            return true;

        } catch (Exception e) {
            System.out.println("cannot remove an item not in Set");
            return false;
        }
    }

    @Override
    public void clear() {
        root = null;
        size = 0;
    }

    @Override
    public boolean contains(T item) {
        try {
            root.find(item);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean isEmpty() {
        if (root == null) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public Iterator<T> iterator() {
        return null;
    }

    public void inorder(BST<T, Object> tree, ArrayList<T> treeList) {

        if (tree == null) {
            return;
        } else {
            inorder(tree.getLeft(), treeList);
            treeList.add((T) tree.getKey());

            inorder(tree.getRight(), treeList);
        }

    }

    private class BSTIterator implements Iterator<T> {
        ArrayList<T> treeList = new ArrayList<T>();
        int current = 0;


        public BSTIterator() {
            inorder(root, treeList);
        }

        public boolean hasNext() {
            if (current < size) {
                return true;
            } else {
                return false;
            }
        }


        public T next() {
            if (current >= size) {
                throw new IndexOutOfBoundsException();
            } else {
                current += 1;
                return treeList.get(current - 1);
            }
        }
    }



    /**
     * test cases
     */
    public static void main(String[] args) throws Exception {
        BSTSet<String> root = new BSTSet<>();

        root.add("A");
        root.add("B");
        root.add("C");
        root.add("F");
        root.add("M");
        root.add("E");
        root.add("H");
        root.add("J");
        root.add("P");

        System.out.println("size?"); //check size method
        System.out.println(root.size);

        System.out.println("Delete A"); //check remove method
        System.out.println(root.remove("A"));
        System.out.println("Delete B");
        System.out.println(root.remove("B"));
        System.out.println("Delete X"); //delete item not in set
        System.out.println(root.remove("X"));

        System.out.println("Add H"); //add item already in set
        System.out.println(root.add("H"));

        System.out.println("Contains B?"); //check contains method
        System.out.println(root.contains("B"));
        System.out.println("Contains H?");
        System.out.println(root.contains("H"));

        System.out.println("Is empty?"); //check isEmpty
        System.out.println(root.isEmpty());

        System.out.println("size?"); //check size method
        System.out.println(root.size);

        System.out.println("clear");//test clear method
        root.clear();
        System.out.println("size?");
        System.out.println(root.size);
    }
}