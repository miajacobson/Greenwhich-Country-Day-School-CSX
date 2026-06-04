public class LinkedDeqeue<T> implements SimpleDeque<T> {

    private Element head;    // front of the linked list
    private Element tail;    // end of linked list
    private int size;        // # elements in the list

    /**
     * The linked elements in the list: each has a piece of data and a next pointer
     */
    private class Element {
        private T data;
        private Element next;
        private Element previous;

        private Element(T data, Element next, Element previous) { // pass in a presoius
            this.data = data;
            this.next = next;
            this.previous = previous;
        }
    }

    public LinkedDeqeue() {
        tail = null;
        head = null;
        size = 0;
    }

    /**
     * Add item at the front of the deque
     * run-time complexity : O(1)
     */
    public void addFirst(T item) {
        if (size !=0) {
            head = new Element(item, head, null); //new item gets next pointer set to head
            head.next.previous = head;
            size += 1;
        }
        else if(size ==0){
            head = new Element(item, head, null); //new item gets next pointer set to head
            tail = head;
            size += 1;
        }
    }

    /**
     * Add item at the end of the deque
     * run-time complexity : O(1)
     */
    public void addLast(T item) {
        if (size !=0) {
            Element e = new Element(item, null, tail);
            tail.next = e;
            tail = e;
            size += 1;
        }

        else if (size == 0) {// when empty needs to set head
            Element e = new Element(item, null, tail);
            tail = e;
            head = tail;
            size += 1;
        }
    }

    /**
     * Removes and returns the item at the front of the deque
     * throws exception if deque is empty
     * run-time complexity : O(1)
     */
    public T removeFirst() throws Exception { //return head.data
        if (head != null) {
            T temp = head.data;
            head = head.next;
            head.previous = null;

            if (size == 1) {
                tail = null;
            }
            size = size - 1;
            return temp;
        }
        else {
            throw new Exception("deque is empty");
        }
    }

    /**
     * Removes and returns the item at the end of the deque
     * throws exception if deque is empty
     * run-time complexity : O(1)
     */
    public T removeLast() throws Exception {
        if (head != null) {
            T temp = tail.data;
            tail = tail.previous;
            tail.next = null;
            size = size - 1;
            return temp;
        } else {
            throw new Exception("deque is empty");
        }
    }

    /**
     * Returns the item at the front of the deque
     * throws exception if deque is empty
     * run-time complexity : O(1)
     */
    public T getFirst() throws Exception {
        if (head != null) {
            return head.data;
        } else {
            throw new Exception("deque is empty");
        }
    }

    /**
     * Returns the item at the end of the deque
     * throws exception if deque is empty
     * run-time complexity : O(1)
     */
    public T getLast() throws Exception {
        if (head != null) {
            return tail.data;
        } else {
            throw new Exception("deque is empty");
        }
    }

    /**
     * Clears the deque
     * run-time complexity : O(1)
     */
    public void clear() {
        tail = null;
        head = null;
        size = 0;
    }

    /**
     * Returns true if the deque contains the item, false otherwise
     * run-time complexity : O(n)
     */
    public boolean contains(T item) {
        Element current = head;
        while (current != null) {
            if (item == current.data) {
                return true;
            }
            else{
                current = current.next;
            }
        }
        return false;
    }

    /**
     * Returns true if the deque is empty, false otherwise
     * run-time complexity : O(1)
     */
    public boolean isEmpty() {
        if (size == 0) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Returns # elements in the deque
     * run-time complexity : O(1)
     */
    public int size() {
        return size;
    }

    /**
     * Return a String representation of the List
     * @return box and pointer diagram with end marked with [/]
     */
    public String toString() {
        String result = "";
        for (Element x = head; x != null; x = x.next)
            result += x.data + ",";
        return result;
    }

    public static void main(String[] args) throws Exception {
        LinkedDeqeue<String> list = new LinkedDeqeue<>();

        System.out.println("add b to head");
        list.addFirst("b");
        System.out.println(list);

        System.out.println("size?");
        System.out.println(list.size());

        System.out.println("add a to head");
        list.addFirst("a");
        System.out.println(list);

        System.out.println("add c to tail");
        list.addLast("c");
        System.out.println(list);

        System.out.println("add d to tail");
        list.addLast("d");
        System.out.println(list);

        System.out.println("remove first item");
        list.removeFirst();
        System.out.println(list);

        System.out.println("remove last item");
        list.removeLast();
        System.out.println(list);

        System.out.println("is list empty?");
        System.out.println(list.isEmpty());

        System.out.println("get first item");
        list.getFirst();
        System.out.println(list.getFirst());

        System.out.println("get last item");
        list.getLast();
        System.out.println(list.getLast());

        System.out.println("does list contain 'f'?");
        System.out.println(list.contains("f"));

        System.out.println("clear list");
        list.clear();

        System.out.println("is list empty?");
        System.out.println(list.isEmpty());

    }
}