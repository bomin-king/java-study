void main() {
    double[] temps = {3.5, 5.0, -1.2, 0.0, 7.4, 9.1, 4.3};
    String[] days = {"월", "화", "수", "목", "금", "토", "일"};

    IO.println("칸의 개수: " + temps.length);
    IO.println("첫 칸(0번): " + temps[0]);
    IO.println("마지막 칸(6번): " + temps[6]);

    double sum = 0;
    double max = temps[0];
    double min = temps[0];
    int hottest = 0;

    for (int i = 0; i < temps.length; i++) {
        sum += temps[i];
        if (temps[i] > max) {
            max = temps[i];
            hottest = i;
        }
        if (temps[i] < min) {
            min = temps[i];
        }
    }

    double average = sum / temps.length;
    IO.println("평균: %.1f도".formatted(average));
    IO.println("최고: " + max + "도 (" + days[hottest] + "요일)");
    IO.println("최저: " + min + "도");
}