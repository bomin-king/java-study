class MyList{
    private double[] items = new double[4];
    private int size = 0;
    long moves= 0;

    void add(double value) {
        if (size == items.length) {
            grow();
        }
        items[size] = value;
        size++;
    }
    void addFirst(double value) {
        if (size == items.length) {
            grow();
        }
        for (int i = size; i > 0; i--) {
            items[i] = items[i - 1];
            moves++;
        }
        items[0] = value;
        size++;
    }

    private void grow() {
        double[] bigger = new double[items.length * 2];
        for (int i = 0; i < size; i++) {
            bigger[i] = items[i];
            moves++;
        }
        items = bigger;
    }

    double get(int index) {
        return items[index];
    }

    int size() {
        return size;
    }

    int capacity() {
        return items.length;
    }
    double removeFist() {
        double fist = items[0];
        for (int i = 1; i < size; i++) {
            items[i - 1] = items[i];
            moves++;
        }
        size--;
        return fist;
    }
}

void main() {
    MyList temps = new MyList();
    int before = temps.capacity();
    for (int i = 1; i <= 20; i++) {
        temps.add(i * 1.5);
        if (temps.capacity() != before) {
            IO.println(i + "번째 값을 넣을 때 용량 " + before + " → " + temps.capacity());
            before = temps.capacity();
        }
    }
    IO.println("들어 있는 값 " + temps.size() + "개, 용량 " + temps.capacity() + "칸, 5번 값 " + temps.get(5));

    int n = 1000;
    MyList back = new MyList();
    MyList front = new MyList();
    for (int i = 0; i < n; i++) {
        back.add(i);
        front.addFirst(i);
    }
    IO.println("뒤에 " + n + "번 넣기: 옮겨 적기 " + back.moves + "번");
    IO.println("앞에 " + n + "번 넣기: 옮겨 적기 " + front.moves + "번");
}