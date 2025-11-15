package collection.list;

import java.util.Arrays;

public class MyArrList<E> implements MyList<E> {

    private static final int DEFAULT_CAPA = 5;

    private Object[] elementData;
    private int size = 0;

    public MyArrList() {
        this.elementData = new Object[DEFAULT_CAPA];
    }

    public MyArrList(int initialCapa) {
        elementData = new Object[initialCapa];
    }

    @Override
    public int size(){
        return size;
    }

    @Override
    public void add(E e) {
        //코드 추가
        if (size == elementData.length) {
            grow();
        }

        elementData[size] = e;
        size++;
    }

    @Override
    //코드 추가
    public void add(int index, E e) {
        if (size == elementData.length) {
            grow();
        }
        //데이터 이동
        shiftRightFrom(index);
        elementData[index] = e;
        size++;
    }

    //코드 추가, 요소의 마지막부터 index까지 오른쪽으로 밀기
    private void shiftRightFrom(int index) {
        for (int i = size; i > index ; i--) {
            elementData[i] = elementData[i -1];
        }
    }

    @Override
    //코드 추가
    public E remove(int index) {
        E oldVal = get(index);
        shiftLeftFrom(index);

        size--;
        elementData[size] = null;
        return oldVal;
    }

    //요소의 인덱스부터 마지막까지 왼쪽으로 밀기
    private void shiftLeftFrom(int index) {
        for (int i = index; i < size - 1 ; i++) {
            elementData[i] = elementData[i + 1];
        }
    }

    private void grow() {
        int oldCapa = elementData.length;
        int newCapa = oldCapa * 2;

        Object[] newArr = Arrays.copyOf(elementData, newCapa); //위에 코드를 축약
        elementData = newArr;
    }

    @Override
    public E get(int index) {
        return (E) elementData[index];
    }

    @Override
    public E set(int index, E element) {
        E oldVal = get(index);
        elementData[index] = element;
        return oldVal;
    }

    public int indexOf(E o) {
        for (int i = 0; i < size; i++) {
            if (o.equals(elementData[i])) {
                return i;
            }
        }
        return -1;
    }

    public String toString(){
        return Arrays.toString(Arrays.copyOf(elementData, size))
                + "size = " + size
                + ", capacity = " + elementData.length;
    }
}
