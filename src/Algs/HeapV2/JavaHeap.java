package Algs.HeapV2;

public class JavaHeap {
    private HeapUnit[] heapArray; //хранилище кучи
    private int maxSize; //макимальное количество узлов
    private int currSize; //текущее количество узлов

    public JavaHeap(int maxSize) { // иннициализация пустой кучи указанного размера
        this.maxSize = maxSize;
        this.currSize = 0;
        heapArray = new HeapUnit[maxSize];
    }

    public boolean insertValue(int value){
        if (currSize == maxSize){
            return false;
        }
        HeapUnit newUnit = new HeapUnit(value); //создаем новый узел с указанным значением
        heapArray[currSize] = newUnit; //ставим в самый низ
        pullUp(currSize++); //пробуем подымать
        return true; //возращаем что да, действительно добавили
    }

    public void pullUp(int index){ //метод поднятия значения
        int parent_Index = (index - 1) / 2; //берем родительский индекс
        HeapUnit bottom = heapArray[index]; //сохраняем наш нижний, новый ОБЪЕКТ

        while (index > 0 && heapArray[parent_Index].getMy_own_value() < bottom.getMy_own_value()){ //сравниваем
            heapArray[index] = heapArray[parent_Index]; 
            index = parent_Index; // индекс наследника теперь индекс родителя
            parent_Index = (parent_Index - 1) / 2;
        }
        heapArray[index] = bottom;
        // TODO разобраться с этого момента
    }
}
