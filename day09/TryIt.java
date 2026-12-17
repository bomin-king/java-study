void main() {
    double[] temps = {3.5, 5.0, -1.2, 0.0, 7.4, 9.1, 4.3};
    String[] days = {"월", "화", "수", "목", "금", "토", "일"};

    for (int i = 0; i < temps. length; i++) {
        if (temps[i] > 5.0) {
            IO.println("1. 기온이 5도 미만인 요일- " + days[i] + "요일: " + temps[i] + "도");

        }
    }

    int coldDay = 0;
    for (int i = 0; i < temps.length; i++) {
        if (temps[i] < temps[coldDay]) {
            coldDay = i;
        }
    }
    IO.println("2. 가장 추운 요일- " + days[coldDay] + "도");

    ArrayList<Double> spring = new ArrayList<>();
    for (double t : temps) {
        if (t >= 5) {
            spring.add(t);
        }
    }
    IO.println("3. 5도 이상- " + spring + spring.size() + "일");
}