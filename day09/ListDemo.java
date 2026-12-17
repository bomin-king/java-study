void main() {
    ArrayList<Double> temps = new ArrayList<>();
    temps.add(3.5);
    temps.add(5.0);
    temps.add(-1.2);
    IO.println("개수: " + temps.size());
    IO.println("1번: " + temps.get(1));

    temps.add(7.4);
    IO.println("전체: " + temps);

    double sum = 0;
    for (double t : temps) {
        sum += t;
    }
    IO.println("평균: %1f도".formatted(sum / temps.size()));
}