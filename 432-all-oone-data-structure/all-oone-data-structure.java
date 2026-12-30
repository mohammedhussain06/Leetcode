import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class AllOne {
    private class Node {
        int count;
        Set<String> keys;
        Node prev;
        Node next;

        Node(int count) {
            this.count = count;
            this.keys = new HashSet<>();
        }
    }

    private final Map<String, Node> map;
    private final Node head;
    private final Node tail;

    public AllOne() {
        map = new HashMap<>();
        head = new Node(0); // Dummy head (min side)
        tail = new Node(0); // Dummy tail (max side)
        head.next = tail;
        tail.prev = head;
    }

    public void inc(String key) {
        if (!map.containsKey(key)) {
            Node first = head.next;
            if (first == tail || first.count > 1) {
                Node newNode = new Node(1);
                insertAfter(head, newNode);
                first = newNode;
            }
            first.keys.add(key);
            map.put(key, first);
        } else {
            Node curr = map.get(key);
            Node nextNode = curr.next;
            if (nextNode == tail || nextNode.count > curr.count + 1) {
                Node newNode = new Node(curr.count + 1);
                insertAfter(curr, newNode);
                nextNode = newNode;
            }
            nextNode.keys.add(key);
            map.put(key, nextNode);

            curr.keys.remove(key);
            if (curr.keys.isEmpty()) {
                removeNode(curr);
            }
        }
    }

    public void dec(String key) {
        Node curr = map.get(key);
        curr.keys.remove(key);

        if (curr.count == 1) {
            map.remove(key);
        } else {
            Node prevNode = curr.prev;
            if (prevNode == head || prevNode.count < curr.count - 1) {
                Node newNode = new Node(curr.count - 1);
                insertAfter(prevNode, newNode);
                prevNode = newNode;
            }
            prevNode.keys.add(key);
            map.put(key, prevNode);
        }

        if (curr.keys.isEmpty()) {
            removeNode(curr);
        }
    }

    public String getMaxKey() {
        if (tail.prev == head) {
            return "";
        }
        return tail.prev.keys.iterator().next();
    }

    public String getMinKey() {
        if (head.next == tail) {
            return "";
        }
        return head.next.keys.iterator().next();
    }

    private void insertAfter(Node prevNode, Node newNode) {
        newNode.prev = prevNode;
        newNode.next = prevNode.next;
        prevNode.next.prev = newNode;
        prevNode.next = newNode;
    }

    private void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
}