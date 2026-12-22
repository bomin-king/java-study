void main() {
    long total = 0;
    List<double[]> keep = new ArrayList<>();
    for (int i = 1; i <= 1000; i++) {
        double[] big = new double[1_000_000];
        big[0] = i;
        keep.add(big);
        total += big.length * 8L;
    }

    long max = Runtime.getRuntime().maxMemory();
    IO.println("힙의 최대 크기: 약 " + max / (1024 * 1024) + "MB");
    IO.println("만든 배열을 모두 더하면: 약 " + total / (1024 * 1024) + "MB");
    IO.println("그래도 끝까지 실행됐습니다.");