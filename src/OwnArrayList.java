class ArrayList {  // User Defined Data Structure
    int[] arr;
    int idx = 0;

    int size = 0;

    ArrayList(int capacity) {
        arr = new int[capacity];
    }

    void add(int ele) {
        if (idx == arr.length) {  // array is full
            capacityIncrease();
        }
        arr[idx++] = ele;
        size++;
    }

    void removeFromEnd() {
        idx--;
        size--;
    }

    void capacityIncrease() {
        int[] arr2 = new int[arr.length * 2];
        for (int i = 0; i < arr.length; i++) {
            arr2[i] = arr[i]; // copy paste
        }
        arr = arr2;
    }

    int capacity() {
        return arr.length;
    }

    int get(int idx) {
        return arr[idx];
    }

    void set(int idx, int val) {
        arr[idx] = val;
    }

    // Insert
    void insert(int idx, int val) {
        if (this.idx == arr.length) {
            capacityIncrease();
        }
        for (int i = size; i > idx; i--) {
            arr[i] = arr[i - 1];
        }
        arr[idx] = val;
        size++;
        this.idx++;

    }

    // Remove
    void remove(int idx) {
        for (int i = 0; i < size; i++) {
            arr[i] = arr[i + 1];

        }
        size--;
        this.idx--;
    }

    void display() {
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}

public class OwnArrayList {
    public static void main(String[] args) {
        ArrayList arr = new ArrayList(3);
        arr.add(10);
        arr.add(20);
        arr.add(30);
        arr.add(40);
        arr.add(50);
        arr.add(60);

        System.out.println("Original :");
        arr.display();

        arr.insert(2, 25);
        System.out.println("After Insert :");
        arr.display();

        arr.remove(4);
        System.out.println("After Remove :");
        arr.display();

    }
}
