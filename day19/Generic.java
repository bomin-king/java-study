class Box<T> {
    private final T value;

    Box(T value) {
        this.value = value;
    }

    T get() {
        return value;
    }
}

record Pair<A, B>(A first, B second) {
}

record Measured<T>(String label, T value, String unit) {
    String show() {
        return label + ": " + value + unit;
    }
}

<T> T firstOr(List<T> items, T fallback) {
    if (items.isEmpty()) {
        return fallback;
    }
    return items.get(0);
}

<T extends Comparable<T>> T max(List<T> items) {
    T best = items.get(0);
    for (T item : items) {
        if (item.compareTo(best) > 0) {
            best = item;
        }
    }
    return best;
}

void main() {
    Box<String> nameBox = new Box<>("서울");
    Box<Double> tempBox = new Box<>(3.5);
    String name = nameBox.get();
    double temp = tempBox.get();
    IO.println(name + " " + temp + "℃");

    Pair<String, Double> seoul = new Pair<>("서울", 3.5);
    Pair<Integer, Integer> grid = new Pair<>(60,127);
    IO.println(seoul.first() + " → " + seoul.second());
    IO.println(grid);

    List<Double> temps = List.of(3.5, 9.5, 12.1, -1.0);
    List<String> regions = List.of("서울", "부산", "제주");
    List<String> nothing = List.of();
    IO.println("가장 높은 기온: " + max(temps));
    IO.println("가나다순으로 맨 뒤: " + max(regions));
    IO.println("첫 지역: " + firstOr(regions, "없음"));
    IO.println("빈 목록의 첫 지역: " + firstOr(nothing, "없음"));

    Measured<Double> t = new Measured<>("기온", 3.5, "℃");
    Measured<Integer> h = new Measured<>("습도", 45, "%");
    Measured<String> p = new Measured<>("강수", "없음", "");
    IO.println(t.show());
    IO.println(h.show());
    IO.println(p.show());
}