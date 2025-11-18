package Heap;
import java.util.*;

public class Implementation_PriorityQueue_BinaryHeap {

    public static class PriorityQueue {
        private ArrayList<Integer> data;

        public PriorityQueue() {
            data = new ArrayList<>();
        }

        // Add element to the heap
        public void add(int val) {
            data.add(val);
            upheapify(data.size() - 1);
        }

        // Restore heap property from bottom to top
        private void upheapify(int i) {
            if (i == 0) return; // root, no parent
            int pi = (i - 1) / 2;
            if (data.get(i) < data.get(pi)) {
                swap(i, pi);
                upheapify(pi);
            }
        }

        // Swap two elements in the heap
        private void swap(int i, int j) {
            int temp = data.get(i);
            data.set(i, data.get(j));
            data.set(j, temp);
        }

        // Restore heap property from top to bottom
        private void downheapify(int i) {
            int mini = i;
            int li = 2 * i + 1;
            int ri = 2 * i + 2;

            if (li < data.size() && data.get(li) < data.get(mini)) {
                mini = li;
            }
            if (ri < data.size() && data.get(ri) < data.get(mini)) {
                mini = ri;
            }

            if (mini != i) {
                swap(i, mini);
                downheapify(mini);
            }
        }

        // Remove and return the minimum element
        public int remove() {
            if (this.size() == 0) {
                System.out.println("Underflow");
                return -1;
            }
            swap(0, data.size() - 1);
            int val = data.remove(data.size() - 1);
            if (!data.isEmpty()) {
                downheapify(0);
            }
            return val;
        }

        // Return the minimum element
        public int peek() {
            if (this.size() == 0) {
                System.out.println("Underflow");
                return -1;
            }
            return data.get(0);
        }

        // Return current heap size
        public int size() {
            return data.size();
        }
    }

    // Test the PriorityQueue
    public static void main(String[] args) {
        PriorityQueue pq = new PriorityQueue();
        pq.add(10);
        pq.add(5);
        pq.add(20);
        pq.add(2);

        System.out.println(pq.peek()); // 2
        System.out.println(pq.remove()); // 2
        System.out.println(pq.peek()); // 5
    }
}
