package collection.list;

public class BatchProcessor {

    private final MyList<Integer> list ;

    //의존관계 주입
    //MyList = MyArrList 가 들어올수도 MyList = MyLinkedList 가 들어올 수도 있다.
    public BatchProcessor(MyList<Integer> list) {
        this.list = list;
    }

    public void logic(int size) {
        long startTime = System.currentTimeMillis();
        for (int i = 0; i < size; i++) {
            list.add(0, i);
        }
        long endTime = System.currentTimeMillis();
        System.out.println("크기 : " + size + ", 계산 시간 : " + (endTime - startTime) + "ms");
    }
}
