void main() {
    int n = 100_000;

    List<Integer> back = new ArrayList<>();
    long start = System.nanoTime();
    for(int i = 0; i < n; i++) {
        back.add(i);
    }
    long backMs = (System.nanoTime() - start) / 1_000_000;

    List<Integer> front = new ArrayList<>();
    start = System.nanoTime();
    for (int i = 0; i < n; i++) {
        front.add(0, i);
    }
    long frontMs = (System.nanoTime() - start) / 1_000_000;

    IO.println("맨 뒤에 " + n + "번 넣기: " + backMs + "ms");
    IO.println("맨 앞에 " + n + "번 넣기: " + frontMs + "ms");

    start = System.nanoTime();
    long sum = 0;
    for (int i = 0; i < 1000; i++) {
        sum += back.get(n - 1);
    }
    long getMs = (System.nanoTime() - start) / 1_000_000;

    start = System.nanoTime();
    int found = 0;
    for (int i = 0; i < 1000; i++) {
        if (back.contains(n - 1)) {
            found++;
        }
    }
    long containsMs = (System.nanoTime() - start) / 1_000_000;
    IO.println("번호로 꺼내기 1000번: " + getMs + "ms (합계 " + sum + ")");
    IO.println("값으로 찾기 1000번: " + containsMs + "ms (찾은 횟수 " + found + ")");
}

