package Algs.Heap_Example;

public class Main {
    public static void main(String[] args) {
        Heap heap = new Heap(31);
        heap.insertNode(120);
        heap.insertNode(40);
        heap.insertNode(50);
        heap.insertNode(80);
        heap.insertNode(20);
        heap.insertNode(100);
        heap.insertNode(150);
        heap.insertNode(30);
        heap.insertNode(210);
        heap.insertNode(180);
        heap.insertNode(10);
        heap.insertNode(90);
        // выводим начальную пирамиду в консоль
        heap.printHeap();
    }
}
