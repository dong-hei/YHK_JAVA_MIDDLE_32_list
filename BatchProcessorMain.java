package collection.list;

public class BatchProcessorMain {

    public static void main(String[] args) {

        //배치 프로세서를 쓸때 퍼포먼스가 더 좋은 알고리즘을 선택한다.
        MyArrList<Integer> list = new MyArrList<>();
//        MyLinkedList<Integer> list = new MyLinkedList<>();

        BatchProcessor processor = new BatchProcessor(list);
        processor.logic(70_000);
    }
}
