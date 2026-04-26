class DynamicStack {
    private int[] array;
    private int top;
    private int capacity;

    // 初始化 Stack，預設初始容量為 2
    public DynamicStack(int initialCapacity) {
        this.capacity = initialCapacity;
        this.array = new int[this.capacity];
        this.top = -1; // -1 代表 Stack 目前是空的
    }

    // Push 操作：將元素放進 Stack
    public void push(int x) {
        // 如果陣列滿了，執行 O(n) 的擴容操作 (Resize)
        if (top == capacity - 1) {
            resize();
        }
        array[++top] = x;
        System.out.println("Push: " + x + " | 目前容量: " + capacity);
    }

    // Pop 操作：取出最後放進去的元素 (LIFO)
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return -1;
        }
        int poppedValue = array[top--];
        System.out.println("Pop: " + poppedValue);
        return poppedValue;
    }

    // 檢查 Stack 是否為空
    public boolean isEmpty() {
        return top == -1;
    }

    // 內部擴容機制：容量變成原來的 2 倍
    private void resize() {
        System.out.println(">>> 觸發動態擴容 (Resize)! 建立更大的陣列並複製元素 O(n) <<<");
        capacity = capacity * 2;
        int[] newArray = new int[capacity];
        for (int i = 0; i <= top; i++) {
            newArray[i] = array[i];
        }
        array = newArray;
    }
}

public class Assignment1 {
    public static void main(String[] args) {
        System.out.println("=== Assignment 1: Stack Operations ===");
        
        // 建立初始容量僅為 2 的 Stack，以利觀察擴容過程
        DynamicStack stack = new DynamicStack(2);

        // 依序放入元素，測試觸發 Resize
        stack.push(1);
        stack.push(2);
        stack.push(3); // 這裡會觸發第一次擴容 (2 -> 4)
        stack.push(4);
        stack.push(5); // 這裡會觸發第二次擴容 (4 -> 8)

        System.out.println("\n--- 開始取出元素 (LIFO) ---");
        // 依序取出元素，驗證後進先出 (LIFO) 的特性
        while (!stack.isEmpty()) {
            stack.pop();
        }

        System.out.println("\n--- Time Complexity Analysis ---");
        System.out.println("1. Normal Push / Pop: O(1)");
        System.out.println("2. Push triggering Resize: O(n) copy operations");
        System.out.println("=> Amortized Cost for Push: O(1)");
        System.out.println("======================================");
    }
}