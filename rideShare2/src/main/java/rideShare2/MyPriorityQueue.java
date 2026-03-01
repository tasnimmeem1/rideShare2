/**
 MyPriorityQueue (Heap-based Priority Queue)
 ------------------------------------------
 his class implements a priority queue using a binary heap stored in an ArrayList.

 The comparator decides which element has higher priority.
 - If comparator.compare(a, b) < 0, then a has higher priority than b.

 Time Complexity:
 - offer (insert): O(log n)
 - poll (remove best): O(log n)
 - peek (view best): O(1)
 */
package rideShare2;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
public class MyPriorityQueue <T>{

    // The heap is stored as an array-based binary heap
    private ArrayList<T> heap = new ArrayList<>();

    // Comparator that defines priority order
    private Comparator<? super T> comparator;

    /**
     Constructor: creates a priority queue using the given comparator.
     comparator defines priority (which item is "smaller"/higher priority)
     */
    public MyPriorityQueue(Comparator<? super T> comparator) {
        this.comparator = comparator;
    }

    //return number of elements in the priority queue
    public int size() {
        return heap.size();
    }

    //return true if the queue is empty, false otherwise
    public boolean isEmpty() {
        return heap.isEmpty();
    }

    /**
     Peek returns the best (highest priority) element without removing it.
     return best element, or null if empty
     */
    public T peek() {
        if (heap.isEmpty()) return null;
        return heap.get(0); //root of heap is always best
    }

    /**
     Offer inserts a new element into the heap.
     Steps:
     1) Add element at the end
     2) Heapify up to restore heap property
      @param value element to insert
     */
    public void offer(T value) {
        heap.add(value);
        heapifyUp(heap.size() - 1);
    }

    /**
     Poll removes and returns the best (highest priority) element.
     Steps:
     1) Save the root
     2) Move last element to root
     3) Heapify down to restore heap property
     @return removed best element, or null if empty
     */
    public T poll() {
        if (heap.isEmpty()) return null;

        T root = heap.get(0);
        T last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            heapifyDown(0);
        }

        return root;
    }

    /**
     Heapify up fixes the heap after insertion.
     While the child has higher priority than the parent, swap them.
     */
    private void heapifyUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;

            if (comparator.compare(heap.get(index), heap.get(parent)) < 0) {
                swap(index, parent);
                index = parent;
            } else {
                break; // heap property restored
            }
        }
    }

    /**
     Heapify down fixes the heap after removal.
     While the parent has lower priority than one of its children, swap with the best child.
     */
    private void heapifyDown(int index) {
        int size = heap.size();

        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;

            // Check left child
            if (left < size &&
                    comparator.compare(heap.get(left), heap.get(smallest)) < 0) {
                smallest = left;
            }

            // Check right child
            if (right < size &&
                    comparator.compare(heap.get(right), heap.get(smallest)) < 0) {
                smallest = right;
            }

            if (smallest != index) {
                swap(index, smallest);
                index = smallest;
            } else {
                break; // heap property restored
            }
        }
    }

    //Swap two elements inside the heap array
    private void swap(int i, int j) {
        T temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
    /**
     Returns a copy of the heap in its current array order.
     Note: this is not sorted order, it is the internal heap structure.
     */
    public List<T> getAll() {
        return new ArrayList<>(heap);
    }

}
