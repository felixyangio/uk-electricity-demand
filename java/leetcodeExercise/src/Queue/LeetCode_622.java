package Queue;

public class LeetCode_622 {
    class MyCircularQueue {
        private int[] elems;
        private int front;
        private int rear;
        private int size;

        public MyCircularQueue(int k) {
            elems = new int[k];
            front = 0;
            rear = 0;
            size = 0;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public boolean isFull() {
            return size == elems.length;
        }

        public boolean enQuene(int value) {
            if (isFull()) {
                return false;
            }

            elems[rear] = value;
            rear = (rear + 1) % elems.length;
            size++;
            return true;
        }

        public boolean deQueue(int value) {
            if (isEmpty()) {
                return false;
            }

            front = (front + 1) % elems.length;
            size--;
            return true;
        }

        public int Front() {
            if (isEmpty()) {
                return -1;
            }
            return elems[front];
        }

        public int Rear() {
            if (isEmpty()) {
                return -1;
            }

            int laseIndex = (rear - 1 + elems.length) % elems.length;
            return elems[laseIndex];
        }
    }

}
