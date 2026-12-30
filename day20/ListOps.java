void main() {
    List<Double> temps = new ArrayList<>();
    temps.add(3.5);
    temps.add(5.5);
    temps.add(-1.0);
    IO.println(temps + " 크기 " + temps.size());

    temps.add(0, 9.9);
    IO.println(temps);

    IO.println("2번 값: " + temps.get(2));
    IO.println("5.0 이 있는가? " + temps.contains(5.0));

    temps.remove(0);
    IO.println(temps);
}